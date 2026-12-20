/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.ActionSituation;
import Castor.Calcul.Actions.SE.EtatLimiteSE;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.Hashtable;
import java.util.TreeMap;

public class ELURenversement
extends EtatLimiteSE {
    private Hashtable listeH = new Hashtable();
    private double xresCalcH = 0.0;
    private double xresCalcSat = 0.0;
    private double excentriciteResCalcH = 0.0;
    private double excentriciteResCalcSat = 0.0;
    private double longueurSemelleCompHumide = 0.0;
    private double longueurSemelleCompSat = 0.0;
    private double ratioSolComprimeFondation = 0.0;
    private double ratioSolComprimeFondationHumide = 0.0;
    private double ratioSolComprimeFondationSature = 0.0;
    private double ratioRequisFasc62 = 10.0;

    public ELURenversement() {
    }

    public ELURenversement(PlanDeCoupe laCoupe, CasDeCharge leCDC, ActionSituation actionSituationEnHumide, ActionSituation actionSituationEnSature, OptionsDeCalcul options) {
        super(laCoupe, leCDC, actionSituationEnHumide, actionSituationEnSature, options);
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
        double momStabGPoi = actionSituation.getMomStabGPoi();
        double momRenvGPousTer = actionSituation.getMomRenvGPousTer();
        double momStabGPousTer = actionSituation.getMomStabGPousTer();
        double momRenvGPseudo = actionSituation.getMomRenvGPseudo();
        double momStabGPseudo = actionSituation.getMomStabGPseudo();
        double momRenvQFA = actionSituation.getMomRenvQFA();
        double momStabQFA = actionSituation.getMomStabQFA();
        double resCalcVer = 0.0;
        double resCalcHor = 0.0;
        double momStabCalc = 0.0;
        double momRenvCalc = 0.0;
        if (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) {
            resCalcHor = resHorGPousTer + resHorGPseudo + resHorQFA;
            resCalcVer = resVerGPoi + resVerGPousTer + resVerGPseudoDesc + resVerGPseudoAsc + resVerQFA;
            momRenvCalc = momRenvGPousTer + momRenvGPseudo + momRenvQFA;
            momStabCalc = momStabGPoi + momStabGPousTer + momStabGPseudo + momStabQFA;
        } else {
            resCalcHor = (1.2 * resHorGPousTer + 1.2 * resHorGPseudo + 1.3333333333333333 * resHorQFA) * 1.125;
            resCalcVer = (0.8888888888888888 * resVerGPoi + 1.2 * resVerGPousTer + 0.8888888888888888 * resVerGPseudoDesc + 1.2 * resVerGPseudoAsc + 1.3333333333333333 * resVerQFA) * 1.125;
            momRenvCalc = (1.2 * momRenvGPousTer + 1.2 * momRenvGPseudo + 1.3333333333333333 * momRenvQFA) * 1.125;
            momStabCalc = (0.8888888888888888 * momStabGPoi + 1.2 * momStabGPousTer + 0.8888888888888888 * momStabGPseudo + 1.3333333333333333 * momStabQFA) * 1.125;
        }
        h.put("resCalcHor", new Double(resCalcHor));
        h.put("resCalcVer", new Double(resCalcVer));
        h.put("momRenvCalc", new Double(momRenvCalc));
        h.put("momStabCalc", new Double(momStabCalc));
        return h;
    }

    private double calculAbcisseResCalc(Hashtable h) {
        double momStabCalc = new Double(h.get("momStabCalc").toString());
        double momRenvCalc = new Double(h.get("momRenvCalc").toString());
        double resCalcVer = new Double(h.get("resCalcVer").toString());
        if (resCalcVer == 0.0) {
            return 0.0;
        }
        return (momStabCalc - momRenvCalc) / resCalcVer;
    }

    private double calculExcenResult(double xResCalc) {
        return xResCalc - this.longBaseSemelle / 2.0;
    }

    private double calculerLongueurSemelleComp(double excentriciteResCalc, double xResCalc) {
        double longueurSemelleComp = 0.0;
        longueurSemelleComp = Math.abs(excentriciteResCalc) < this.longBaseSemelle / 6.0 ? this.longBaseSemelle : (excentriciteResCalc < 0.0 ? 3.0 * xResCalc : 3.0 * (this.longBaseSemelle - xResCalc));
        return longueurSemelleComp;
    }

    private double calculPourcentageSolComp(double excentriciteResCalc, double longSemelleComp) {
        if (Math.abs(excentriciteResCalc) < this.longBaseSemelle / 6.0) {
            return 100.0;
        }
        return longSemelleComp / this.longBaseSemelle * 100.0;
    }

    public void justifierEquilibre(double ratioSolComprimeFondation) {
        if (this.options.getTypeCalculSE() == 201 || this.options.getTypeCalculSE() == 200) {
            this.etatEquilibre = !(ratioSolComprimeFondation < this.ratioRequisFasc62);
        }
    }

    public void verifierEtatEquilibre() {
        this.listeH = this.calculerSollicitations(this.actionSituationEnHumide);
        if (this.options.getTypeCalculSE() == 202) {
            double momRenvCalc;
            double momStabCalc = new Double(this.listeH.get("momStabCalc").toString());
            this.etatEquilibre = momStabCalc > (momRenvCalc = new Double(this.listeH.get("momRenvCalc").toString()).doubleValue());
        } else {
            this.xresCalcH = this.calculAbcisseResCalc(this.listeH);
            Hashtable listeSat = this.calculerSollicitations(this.actionSituationEnSature);
            this.xresCalcSat = this.calculAbcisseResCalc(listeSat);
            if (this.xresCalcH <= 0.0 || this.xresCalcH > this.longBaseSemelle || this.xresCalcSat <= 0.0 || this.xresCalcSat > this.longBaseSemelle) {
                this.etatEquilibre = false;
            } else {
                this.excentriciteResCalcH = this.calculExcenResult(this.xresCalcH);
                this.longueurSemelleCompHumide = this.calculerLongueurSemelleComp(this.excentriciteResCalcH, this.xresCalcH);
                this.ratioSolComprimeFondationHumide = this.calculPourcentageSolComp(this.excentriciteResCalcH, this.longueurSemelleCompHumide);
                this.excentriciteResCalcSat = this.calculExcenResult(this.xresCalcSat);
                this.longueurSemelleCompSat = this.calculerLongueurSemelleComp(this.excentriciteResCalcSat, this.xresCalcSat);
                this.ratioSolComprimeFondationSature = this.calculPourcentageSolComp(this.excentriciteResCalcSat, this.longueurSemelleCompSat);
                if (this.ratioSolComprimeFondationHumide == 100.0 && this.ratioSolComprimeFondationSature == 100.0) {
                    this.ratioSolComprimeFondation = this.excentriciteResCalcSat > this.excentriciteResCalcH ? this.ratioSolComprimeFondationSature : this.ratioSolComprimeFondationHumide;
                }
                this.ratioSolComprimeFondation = Math.min(this.ratioSolComprimeFondationHumide, this.ratioSolComprimeFondationSature);
                this.justifierEquilibre(this.ratioSolComprimeFondation);
            }
            if (this.ratioSolComprimeFondation < 0.0) {
                this.ratioSolComprimeFondation = 0.0;
            }
        }
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        leResDetaille.put("Verification de l'etat d'equilibre", new Boolean(this.etatEquilibre));
        leResDetaille.put("Type de calcul Stabilite externe", new Integer(this.options.getTypeCalculSE()));
        if (this.options.getTypeCalculSE() == 202) {
            leResDetaille.put("Gamma utilise", "humide");
            leResDetaille.put("Moment de renversement", new Double(FormatDonnee.FormatDouble(new Double(this.listeH.get("momRenvCalc").toString()))));
            leResDetaille.put("Moment stabilisateur", new Double(FormatDonnee.FormatDouble(new Double(this.listeH.get("momStabCalc").toString()))));
        } else {
            leResDetaille.put("Pourcentage requis de sol comprime", new Double(FormatDonnee.FormatDouble(this.ratioRequisFasc62)));
            leResDetaille.put("Pourcentage de sol comprime en fondation", new Double(FormatDonnee.FormatDouble(this.ratioSolComprimeFondation)));
            if (this.ratioSolComprimeFondation == 100.0 && this.excentriciteResCalcSat > this.excentriciteResCalcH) {
                leResDetaille.put("Gamma utilise", "satur\u00e9");
                leResDetaille.put("Abcissse du point d'application de la resultante", new Double(FormatDonnee.FormatDouble(this.xresCalcSat)));
                leResDetaille.put("Excentricite resultante", new Double(FormatDonnee.FormatDouble(this.excentriciteResCalcSat)));
                leResDetaille.put("Longueur de semelle comprimee", new Double(FormatDonnee.FormatDouble(this.longueurSemelleCompSat)));
            } else if (this.ratioSolComprimeFondation == 100.0 && this.excentriciteResCalcSat <= this.excentriciteResCalcH) {
                leResDetaille.put("Gamma utilise", "humide");
                leResDetaille.put("Abcissse du point d'application de la resultante", new Double(FormatDonnee.FormatDouble(this.xresCalcH)));
                leResDetaille.put("Excentricite resultante", new Double(FormatDonnee.FormatDouble(this.excentriciteResCalcH)));
                leResDetaille.put("Longueur de semelle comprimee", new Double(FormatDonnee.FormatDouble(this.longueurSemelleCompHumide)));
            } else if (this.ratioSolComprimeFondation == this.ratioSolComprimeFondationHumide) {
                leResDetaille.put("Gamma utilise", "humide");
                leResDetaille.put("Abcissse du point d'application de la resultante", new Double(FormatDonnee.FormatDouble(this.xresCalcH)));
                leResDetaille.put("Excentricite resultante", new Double(FormatDonnee.FormatDouble(this.excentriciteResCalcH)));
                leResDetaille.put("Longueur de semelle comprimee", new Double(FormatDonnee.FormatDouble(this.longueurSemelleCompHumide)));
            } else {
                leResDetaille.put("Gamma utilise", "satur\u00e9");
                leResDetaille.put("Abcissse du point d'application de la resultante", new Double(FormatDonnee.FormatDouble(this.xresCalcSat)));
                leResDetaille.put("Excentricite resultante", new Double(FormatDonnee.FormatDouble(this.excentriciteResCalcSat)));
                leResDetaille.put("Longueur de semelle comprimee", new Double(FormatDonnee.FormatDouble(this.longueurSemelleCompSat)));
            }
        }
    }

    public double getExcentriciteResCalcH() {
        return this.excentriciteResCalcH;
    }

    public double getExcentriciteResCalcSat() {
        return this.excentriciteResCalcSat;
    }

    public double getLongueurSemelleCompSat() {
        return this.longueurSemelleCompSat;
    }

    public double getLongueurSemelleCompHumide() {
        return this.longueurSemelleCompHumide;
    }

    public double getRatioSolComprimeFondation() {
        return this.ratioSolComprimeFondation;
    }

    public double getRatioSolComprimeFondationHumide() {
        return this.ratioSolComprimeFondationHumide;
    }

    public double getRatioSolComprimeFondationSature() {
        return this.ratioSolComprimeFondationSature;
    }

    public double getXresCalcH() {
        return this.xresCalcH;
    }

    public double getXresCalcSat() {
        return this.xresCalcSat;
    }
}

