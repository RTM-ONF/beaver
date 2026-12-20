/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.ActionSituation;
import Castor.Calcul.Actions.SE.ELUMobSol;
import Castor.Calcul.Actions.SE.EtatLimiteSE;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.Hashtable;
import java.util.TreeMap;

public class ELUGlissement
extends EtatLimiteSE {
    protected ELUMobSol eluMobSol;
    protected double epaisBeche = 0.0;
    private double inclinResAdmissible = 0.0;
    private double inclinResCalcHumide = 0.0;
    private double inclinResCalcRetenu = 0.0;
    private double inclinResCalcSature = 0.0;
    private double resCalcHorAdmissibleHumide = 0.0;
    private double resCalcHorAdmissibleSat = 0.0;
    private static double GAMMA_G1 = 1.2;
    private static double GAMMA_G2 = 1.5;
    private double longueurSemelleComp = 0.0;

    public ELUGlissement() {
    }

    public ELUGlissement(PlanDeCoupe laCoupe, CasDeCharge leCDC, ActionSituation actionSituationEnHumide, ActionSituation actionSituationEnSature, OptionsDeCalcul options, ELUMobSol eluMobSol) {
        super(laCoupe, leCDC, actionSituationEnHumide, actionSituationEnSature, options);
        this.eluMobSol = eluMobSol;
        if (laCoupe instanceof CoupeAutostablePoids) {
            this.epaisBeche = ((CoupeAutostablePoids)laCoupe).getEpaisBeche();
        }
    }

    public Hashtable calculerSollicitations(ActionSituation actionSituation) {
        Hashtable<String, Double> h = new Hashtable<String, Double>();
        double resVerGPoi = actionSituation.getResVerGPoi();
        double resHorGPousTer = actionSituation.getResHorGPousTer();
        double resVerGPousTer = actionSituation.getResVerGPousTer();
        double resHorGPseudo = actionSituation.getResHorGPseudo();
        double resVerGPseudoAsc = actionSituation.getResVerGPseudoAsc();
        double resVerGPseudoDesc = actionSituation.getResVerGPseudoDesc();
        double resHorQFA = actionSituation.getResHorQFA();
        double resVerQFA = actionSituation.getResVerQFA();
        double resCalcHor = 0.0;
        double resCalcVer = 0.0;
        if (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) {
            resCalcHor = resHorGPousTer + resHorGPseudo + resHorQFA;
            resCalcVer = resVerGPoi + resVerGPousTer + resVerGPseudoDesc + resVerGPseudoAsc + resVerQFA;
        } else {
            resCalcHor = (1.2 * resHorGPousTer + 1.2 * resHorGPseudo + 1.3333333333333333 * resHorQFA) * 1.125;
            resCalcVer = (0.8888888888888888 * resVerGPoi + 1.2 * resVerGPousTer + 0.8888888888888888 * resVerGPseudoDesc + 1.2 * resVerGPseudoAsc + 1.3333333333333333 * resVerQFA) * 1.125;
        }
        h.put("resCalcHor", new Double(resCalcHor));
        h.put("resCalcVer", new Double(resCalcVer));
        return h;
    }

    private double calculEffortHorMaxAdm(Hashtable h) {
        double resCalcVer = new Double(h.get("resCalcVer").toString());
        return resCalcVer * Math.tan(this.leCDC.getLaFondation().getAngleFrot() / 180.0 * Math.PI) / GAMMA_G1;
    }

    private double calculAngleResultVer(Hashtable h) {
        double resCalcHor = new Double(h.get("resCalcHor").toString());
        double resCalcVer = new Double(h.get("resCalcVer").toString());
        if (resCalcVer == 0.0) {
            return 0.0;
        }
        return Math.atan(resCalcHor / resCalcVer) * 180.0 / Math.PI;
    }

    public void verifierEtatEquilibre() {
        this.inclinResAdmissible = Math.atan(Math.tan(this.leCDC.getLaFondation().getAngleFrot() / 180.0 * Math.PI) / GAMMA_G1) * 180.0 / Math.PI;
        if (this.options.getTypeCalculSE() == 202) {
            Hashtable listeH = this.calculerSollicitations(this.actionSituationEnHumide);
            this.resCalcHorAdmissibleHumide = this.calculEffortHorMaxAdm(listeH);
            this.inclinResCalcHumide = this.calculAngleResultVer(listeH);
            this.etatEquilibre = this.inclinResCalcHumide <= this.inclinResAdmissible;
        } else {
            Hashtable listeH = this.calculerSollicitations(this.actionSituationEnHumide);
            this.resCalcHorAdmissibleHumide = this.calculEffortHorMaxAdm(listeH);
            this.inclinResCalcHumide = this.calculAngleResultVer(listeH);
            Hashtable listeSat = this.calculerSollicitations(this.actionSituationEnSature);
            this.resCalcHorAdmissibleSat = this.calculEffortHorMaxAdm(listeSat);
            this.inclinResCalcSature = this.calculAngleResultVer(listeSat);
            this.inclinResCalcRetenu = Math.max(this.inclinResCalcHumide, this.inclinResCalcSature);
            this.etatEquilibre = this.inclinResCalcRetenu <= this.inclinResAdmissible;
        }
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        leResDetaille.put("Verification de l'etat d'equilibre", new Boolean(this.etatEquilibre));
        leResDetaille.put("ELUMobSol verifie", new Boolean(this.eluMobSol.isEtatEquilibre()));
        leResDetaille.put("Inclinaison de la r\u00e9sultante admissible", new Double(FormatDonnee.FormatDouble(this.inclinResAdmissible)));
        if (this.options.getTypeCalculSE() == 202) {
            leResDetaille.put("Gamma utilise", "humide");
            leResDetaille.put("Effort horizontal maximal admissible", new Double(FormatDonnee.FormatDouble(this.resCalcHorAdmissibleHumide)));
            leResDetaille.put("Inclinaison de la r\u00e9sultante de calcul", new Double(FormatDonnee.FormatDouble(this.inclinResCalcHumide)));
        } else {
            leResDetaille.put("Inclinaison de la r\u00e9sultante de calcul", new Double(FormatDonnee.FormatDouble(this.inclinResCalcRetenu)));
            if (this.inclinResCalcRetenu == this.inclinResCalcHumide) {
                leResDetaille.put("Gamma utilise", "humide");
                leResDetaille.put("Effort horizontal maximal admissible", new Double(FormatDonnee.FormatDouble(this.resCalcHorAdmissibleHumide)));
            } else {
                leResDetaille.put("Gamma utilise", "satur\u00e9");
                leResDetaille.put("Effort horizontal maximal admissible", new Double(FormatDonnee.FormatDouble(this.resCalcHorAdmissibleSat)));
            }
        }
    }

    public double getEpaisBeche() {
        return this.epaisBeche;
    }

    public double getLongueurSemelleComp() {
        return this.longueurSemelleComp;
    }

    public double getInclinResCalcRetenu() {
        return this.inclinResCalcRetenu;
    }

    public double getInclinResCalcSature() {
        return this.inclinResCalcSature;
    }

    public double getInclinResCalcHumide() {
        return this.inclinResCalcHumide;
    }

    public double getResCalcHorAdmissibleHumide() {
        return this.resCalcHorAdmissibleHumide;
    }

    public double getResCalcHorAdmissibleSat() {
        return this.resCalcHorAdmissibleSat;
    }

    public double getInclinResAdmissible() {
        return this.inclinResAdmissible;
    }
}

