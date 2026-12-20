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

public class ELSMobSol
extends EtatLimiteSE {
    public static double GAMMA_Q = 3.0;
    private double ratioRequisSolComprimeFondation = 0.0;
    private double ratioRequisFasc62 = 0.0;
    private double ratioSolComprimeFondation = 0.0;
    private double sigmaEffectiveFondation = 0.0;
    private double coefMinorPortanceGeometrieSolInclinaison = 0.0;
    private double quRuptureSolFond = 0.0;
    private double sigmaQprimReference = 0.0;
    private double rapportSigmaMaxMin = 0.0;
    private double xresCalcMinAdmissible = 0.0;
    private double xresCalcMaxAdmissible = 0.0;
    private boolean etatRegleSolComp = false;
    private boolean etatRegleExcentricite = false;
    private boolean etatRegleRapportSigma = false;
    private boolean etatVerificationSigma = false;
    private Hashtable listeH = new Hashtable();
    private Hashtable listeSat = new Hashtable();
    private double xresCalcHumide = 0.0;
    private double xresCalcSature = 0.0;
    private double excentriciteResCalcHumide = 0.0;
    private double excentriciteResCalcSature = 0.0;
    private double inclinResCalcHumide = 0.0;
    private double inclinResCalcSature = 0.0;
    private double sigmaAmontHumide = 0.0;
    private double sigmaAmontSature = 0.0;
    private double sigmaAvalHumide = 0.0;
    private double sigmaAvalSature = 0.0;
    private double sigmamaxElsHum = 0.0;
    private double sigmaminElsHum = 0.0;
    private double sigmamaxElsSat = 0.0;
    private double sigmaminElsSat = 0.0;
    private double longSemelleCompHumide = 0.0;
    private double longSemelleCompSature = 0.0;
    private double tauFondationHumide = 0.0;
    private double tauFondationSature = 0.0;
    private boolean stableElsMobSol = false;
    private boolean gammaUtiliseHumide = true;

    public ELSMobSol() {
    }

    public ELSMobSol(PlanDeCoupe laCoupe, CasDeCharge leCDC, ActionSituation actionSituationEnHumide, ActionSituation actionSituationEnSature, OptionsDeCalcul options) {
        super(laCoupe, leCDC, actionSituationEnHumide, actionSituationEnSature, options);
        this.ratioRequisSolComprimeFondation = options.getRatioRequisSolComprimeFondation();
        this.ratioRequisFasc62 = leCDC.getSituation() == 0 ? 100.0 : 75.0;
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
        this.traiterChoixTypePonderationSE();
        double resCalcHor = resHorGPousTer + resHorGPseudo + resHorQFA;
        double resCalcVer = resVerGPoi + resVerGPousTer + resVerGPseudoDesc + resVerGPseudoAsc + resVerQFA;
        double momRenvCalc = momRenvGPousTer + momRenvGPseudo + momRenvQFA;
        double momStabCalc = momStabGPoi + momStabGPousTer + momStabGPseudo + momStabQFA;
        h.put("resCalcHor", new Double(resCalcHor));
        h.put("resCalcVer", new Double(resCalcVer));
        h.put("momRenvCalc", new Double(momRenvCalc));
        h.put("momStabCalc", new Double(momStabCalc));
        return h;
    }

    private void calculerSigmaEffectiveFondation() {
        switch (this.options.getTypeCalculSE()) {
            case 200: {
                this.sigmaEffectiveFondation = 0.0;
                break;
            }
            case 201: {
                this.sigmaEffectiveFondation = 0.0;
                break;
            }
            case 202: {
                this.sigmaEffectiveFondation = 0.0;
                break;
            }
        }
    }

    private void calculerQuRuptureSolFond() {
        this.quRuptureSolFond = this.options.getTypeCalculSE() == 202 ? this.leCDC.getLaFondation().getSigmaRupture() * 1000.0 / GAMMA_Q : this.leCDC.getLaFondation().getSigmaRupture() * this.coefMinorPortanceGeometrieSolInclinaison * 1000.0 / GAMMA_Q;
    }

    private double calculAbcisseResCalc(Hashtable h) {
        double momStabCalc = new Double(h.get("momStabCalc").toString());
        double momRenvCalc = new Double(h.get("momRenvCalc").toString());
        double resCalcVer = new Double(h.get("resCalcVer").toString());
        return (momStabCalc - momRenvCalc) / resCalcVer;
    }

    private Hashtable calculerSigmaAvalEtAmont(Hashtable h, double xResCalc, double excentriciteResCalc) {
        Hashtable<String, Double> sigmas = new Hashtable<String, Double>();
        double momStabCalc = new Double(h.get("momStabCalc").toString());
        double momRenvCalc = new Double(h.get("momRenvCalc").toString());
        double resCalcVer = new Double(h.get("resCalcVer").toString());
        double resCalcHor = new Double(h.get("resCalcHor").toString());
        double sigmaAmontFondation = 0.0;
        double sigmaAvalFondation = 0.0;
        double sigmaMaxFondation = 0.0;
        double sigmaMinFondation = 0.0;
        double longueurSemelleComp = 0.0;
        double ratioSolComprimeFondation = 0.0;
        if (Math.abs(excentriciteResCalc) < this.longBaseSemelle / 6.0) {
            sigmaMaxFondation = resCalcVer / this.longBaseSemelle * (1.0 + 6.0 * Math.abs(excentriciteResCalc) / this.longBaseSemelle);
            sigmaMinFondation = resCalcVer / this.longBaseSemelle * (1.0 - 6.0 * Math.abs(excentriciteResCalc) / this.longBaseSemelle);
            longueurSemelleComp = this.longBaseSemelle;
            ratioSolComprimeFondation = 100.0;
        } else {
            if (excentriciteResCalc < 0.0) {
                sigmaMaxFondation = 2.0 * resCalcVer / (3.0 * xResCalc);
                longueurSemelleComp = 3.0 * xResCalc;
            } else {
                sigmaMaxFondation = 2.0 * resCalcVer / (3.0 * (this.longBaseSemelle - xResCalc));
                longueurSemelleComp = 3.0 * (this.longBaseSemelle - xResCalc);
            }
            sigmaMinFondation = 0.0;
            ratioSolComprimeFondation = longueurSemelleComp / this.longBaseSemelle * 100.0;
        }
        if (excentriciteResCalc > 0.0) {
            sigmaAvalFondation = sigmaMinFondation;
            sigmaAmontFondation = sigmaMaxFondation;
        } else {
            sigmaAvalFondation = sigmaMaxFondation;
            sigmaAmontFondation = sigmaMinFondation;
        }
        sigmas.put("sigmaAvalFondation", new Double(sigmaAvalFondation));
        sigmas.put("sigmaAmontFondation", new Double(sigmaAmontFondation));
        sigmas.put("sigmaMaxFondation", new Double(sigmaMaxFondation));
        sigmas.put("sigmaMinFondation", new Double(sigmaMinFondation));
        sigmas.put("longueurSemelleComp", new Double(longueurSemelleComp));
        sigmas.put("ratioSolComprimeFondation", new Double(ratioSolComprimeFondation));
        return sigmas;
    }

    private void verifierEtatRegleSolComp() {
        this.etatRegleSolComp = this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement() ? false : this.leCDC.getSituation() == 0 && this.ratioSolComprimeFondation == this.ratioRequisFasc62 || this.leCDC.getSituation() == 1 && this.ratioSolComprimeFondation >= this.ratioRequisFasc62 || this.leCDC.getSituation() == 3 && this.leCDC.isTypeEcoulement() && this.ratioSolComprimeFondation >= this.ratioRequisFasc62;
    }

    private void verifierReglesExcentricite(double xResCalcHumide, double xResCalcSature) {
        this.etatRegleExcentricite = this.options.getTypeCalculSE() == 200 || this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement() ? false : (this.options.getTypeCalculSE() == 201 ? this.ratioSolComprimeFondation >= this.ratioRequisSolComprimeFondation && xResCalcSature <= this.xresCalcMaxAdmissible && xResCalcSature >= this.xresCalcMinAdmissible : this.ratioSolComprimeFondation >= this.ratioRequisSolComprimeFondation && xResCalcHumide <= this.xresCalcMaxAdmissible && xResCalcHumide >= this.xresCalcMinAdmissible);
    }

    private void verifierRapportContraintes(double ratioSolComprimeFondation) {
        this.etatRegleRapportSigma = this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement() || this.options.getTypeCalculSE() != 201 || ratioSolComprimeFondation != 100.0 ? false : this.rapportSigmaMaxMin < this.options.getRapportMaxAdmissibleSigmaMaxMin();
    }

    private void verifierNiveauContraintes() {
        this.etatVerificationSigma = this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement() ? false : this.sigmaQprimReference <= this.quRuptureSolFond;
    }

    private void faireBilanEquilibre() {
        this.etatEquilibre = this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement() || !this.stableElsMobSol ? false : this.etatVerificationSigma;
    }

    private double calculAngleResult(Hashtable h) {
        double resCalcHor = new Double(h.get("resCalcHor").toString());
        double resCalcVer = new Double(h.get("resCalcVer").toString());
        return Math.atan(resCalcHor / resCalcVer) * 180.0 / Math.PI;
    }

    private void calculerCoefMinorPortanceGeometrieSolInclinaison(double inclinResCalc) {
        this.coefMinorPortanceGeometrieSolInclinaison = Math.pow(1.0 - inclinResCalc / 45.0, 2.0);
    }

    private void calculerRapportSigmaMaxMin() {
        if (this.options.getTypeCalculSE() == 202 && this.ratioRequisSolComprimeFondation == 100.0) {
            if (this.sigmaminElsHum != 0.0) {
                this.rapportSigmaMaxMin = this.sigmamaxElsHum / this.sigmaminElsHum;
            }
        } else if (this.options.getTypeCalculSE() != 200 && this.ratioRequisSolComprimeFondation == 100.0 && this.sigmaminElsSat != 0.0) {
            this.rapportSigmaMaxMin = this.sigmamaxElsSat / this.sigmaminElsSat;
        }
    }

    public void verifierEtatEquilibre() {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            this.listeH = this.calculerSollicitations(this.actionSituationEnHumide);
            this.listeSat = this.calculerSollicitations(this.actionSituationEnSature);
            this.inclinResCalcHumide = this.calculAngleResult(this.listeH);
            this.inclinResCalcSature = this.calculAngleResult(this.listeSat);
            if (this.options.getTypeCalculSE() == 202) {
                this.calculerCoefMinorPortanceGeometrieSolInclinaison(this.inclinResCalcHumide);
            } else {
                this.calculerCoefMinorPortanceGeometrieSolInclinaison(this.inclinResCalcSature);
            }
            this.calculerQuRuptureSolFond();
            this.calculerSigmaEffectiveFondation();
            this.xresCalcHumide = this.calculAbcisseResCalc(this.listeH);
            this.xresCalcSature = this.calculAbcisseResCalc(this.listeSat);
            this.stableElsMobSol = !(this.xresCalcHumide < 0.0 || this.xresCalcHumide > this.longBaseSemelle || this.xresCalcSature < 0.0 || this.xresCalcSature > this.longBaseSemelle);
            this.excentriciteResCalcHumide = this.xresCalcHumide - this.longBaseSemelle / 2.0;
            this.excentriciteResCalcSature = this.xresCalcSature - this.longBaseSemelle / 2.0;
            Hashtable sigmasHumide = this.calculerSigmaAvalEtAmont(this.listeH, this.xresCalcHumide, this.excentriciteResCalcHumide);
            Hashtable sigmasSature = this.calculerSigmaAvalEtAmont(this.listeSat, this.xresCalcSature, this.excentriciteResCalcSature);
            this.sigmaAmontHumide = new Double(sigmasHumide.get("sigmaAmontFondation").toString());
            this.sigmaAmontSature = new Double(sigmasSature.get("sigmaAmontFondation").toString());
            this.sigmaAvalHumide = new Double(sigmasHumide.get("sigmaAvalFondation").toString());
            this.sigmaAvalSature = new Double(sigmasSature.get("sigmaAvalFondation").toString());
            this.sigmamaxElsHum = new Double(sigmasHumide.get("sigmaMaxFondation").toString());
            this.sigmaminElsHum = new Double(sigmasHumide.get("sigmaMinFondation").toString());
            this.sigmamaxElsSat = new Double(sigmasSature.get("sigmaMaxFondation").toString());
            this.sigmaminElsSat = new Double(sigmasSature.get("sigmaMinFondation").toString());
            this.longSemelleCompHumide = new Double(sigmasHumide.get("longueurSemelleComp").toString());
            this.longSemelleCompSature = new Double(sigmasSature.get("longueurSemelleComp").toString());
            this.sigmaQprimReference = this.options.getTypeCalculSE() == 202 ? (3.0 * this.sigmamaxElsHum + this.sigmaminElsHum) / 4.0 : (3.0 * this.sigmamaxElsSat + this.sigmaminElsSat) / 4.0;
            this.calculerRapportSigmaMaxMin();
            this.ratioSolComprimeFondation = this.excentriciteResCalcHumide > this.excentriciteResCalcSature ? new Double(sigmasHumide.get("ratioSolComprimeFondation").toString()).doubleValue() : new Double(sigmasSature.get("ratioSolComprimeFondation").toString()).doubleValue();
            this.gammaUtiliseHumide = this.excentriciteResCalcHumide > this.excentriciteResCalcSature || this.options.getTypeCalculSE() == 202;
            this.tauFondationHumide = new Double(this.listeH.get("resCalcHor").toString()) / new Double(sigmasHumide.get("longueurSemelleComp").toString());
            this.tauFondationSature = new Double(this.listeSat.get("resCalcHor").toString()) / new Double(sigmasSature.get("longueurSemelleComp").toString());
            if (this.options.getTypeCalculSE() != 200) {
                this.xresCalcMinAdmissible = this.longBaseSemelle / 3.0 * this.ratioRequisSolComprimeFondation / 100.0;
                this.xresCalcMaxAdmissible = this.longBaseSemelle - this.xresCalcMinAdmissible;
            }
            this.verifierEtatRegleSolComp();
            this.verifierReglesExcentricite(this.xresCalcHumide, this.xresCalcSature);
            this.verifierRapportContraintes(this.ratioSolComprimeFondation);
            this.verifierNiveauContraintes();
            this.faireBilanEquilibre();
            if (this.quRuptureSolFond < 0.0) {
                this.quRuptureSolFond = 0.0;
            }
            if (this.sigmaQprimReference < 0.0) {
                this.sigmaQprimReference = 0.0;
            }
            if (this.ratioSolComprimeFondation < 0.0) {
                this.ratioSolComprimeFondation = 0.0;
            }
            if (this.sigmaEffectiveFondation < 0.0) {
                this.sigmaEffectiveFondation = 0.0;
            }
            if (this.tauFondationSature < 0.0) {
                this.tauFondationSature = 0.0;
            }
            if (this.tauFondationHumide < 0.0) {
                this.tauFondationHumide = 0.0;
            }
        }
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        leResDetaille.put("Verification de l'etat d'equilibre", new Boolean(this.etatEquilibre));
        leResDetaille.put("Type de calcul Stabilite externe", new Integer(this.options.getTypeCalculSE()));
        leResDetaille.put("RapportMaxAdmissibleSigmaMaxMin", new Double(this.options.getRapportMaxAdmissibleSigmaMaxMin()));
        leResDetaille.put("Verification de l'etat de verification de sigma", new Boolean(this.etatVerificationSigma));
        leResDetaille.put("Contrainte (verticale) de r\u00e9f\u00e9rence", new Double(FormatDonnee.FormatDouble(this.sigmaQprimReference)));
        leResDetaille.put("Contrainte de rupture du sol en fondation", new Double(FormatDonnee.FormatDouble(this.quRuptureSolFond)));
        if (this.gammaUtiliseHumide) {
            leResDetaille.put("Gamma utilise", "humide");
            leResDetaille.put("Inclinaison Resultante Calc", new Double(FormatDonnee.FormatDouble(this.getInclinResCalcHumide())));
            leResDetaille.put("Contrainte tangentielle solfondation", new Double(FormatDonnee.FormatDouble(this.tauFondationHumide)));
            leResDetaille.put("Abscisse du point d'application de la r\u00e9sultante", new Double(FormatDonnee.FormatDouble(this.xresCalcHumide)));
            leResDetaille.put("sigma min", new Double(FormatDonnee.FormatDouble(this.sigmaminElsHum)));
            leResDetaille.put("sigma max", new Double(FormatDonnee.FormatDouble(this.sigmamaxElsHum)));
        } else {
            leResDetaille.put("Gamma utilise", "satur\u00e9");
            leResDetaille.put("Inclinaison Resultante Calc", new Double(FormatDonnee.FormatDouble(this.getInclinResCalcSature())));
            leResDetaille.put("Contrainte tangentielle solfondation", new Double(FormatDonnee.FormatDouble(this.tauFondationSature)));
            leResDetaille.put("Abscisse du point d'application de la r\u00e9sultante", new Double(FormatDonnee.FormatDouble(this.xresCalcSature)));
            leResDetaille.put("sigma min", new Double(FormatDonnee.FormatDouble(this.sigmaminElsSat)));
            leResDetaille.put("sigma max", new Double(FormatDonnee.FormatDouble(this.sigmamaxElsSat)));
        }
        if (this.options.getTypeCalculSE() != 200) {
            leResDetaille.put("Verification de l'etat de la regle d'excentricite", new Boolean(this.etatRegleExcentricite));
            leResDetaille.put("Pourcentage de sol comprime en fondation", new Double(FormatDonnee.FormatDouble(this.ratioSolComprimeFondation)));
            leResDetaille.put("Pourcentage requis de sol comprim\u00e9", new Double(FormatDonnee.FormatDouble(this.ratioRequisSolComprimeFondation)));
            leResDetaille.put("Valeur minimale de l'abscisse du point d'application de la r\u00e9sultante", new Double(FormatDonnee.FormatDouble(this.xresCalcMinAdmissible)));
            leResDetaille.put("Valeur maximale de l'abscisse du point d'application de la r\u00e9sultante", new Double(FormatDonnee.FormatDouble(this.xresCalcMaxAdmissible)));
            leResDetaille.put("Rapport Sigma Max/Min", new Double(FormatDonnee.FormatDouble(this.rapportSigmaMaxMin)));
            leResDetaille.put("Rapport Sigma Max Admissible", new Double(FormatDonnee.FormatDouble(this.options.getRapportMaxAdmissibleSigmaMaxMin())));
            leResDetaille.put("Verification de l'etat de la regle du rapport des contraintes", new Boolean(this.etatRegleRapportSigma));
        }
    }

    public double getSigmaEffectiveFondation() {
        return this.sigmaEffectiveFondation;
    }

    public double getCoefMinorPortanceGeometrieSolInclinaison() {
        return this.coefMinorPortanceGeometrieSolInclinaison;
    }

    public double getSigmaQprimReference() {
        return this.sigmaQprimReference;
    }

    public double getRapportSigmaMaxMin() {
        return this.rapportSigmaMaxMin;
    }

    public double getQuRuptureSolFond() {
        return this.quRuptureSolFond;
    }

    public double getRatioRequisSolComprimeFondation() {
        return this.ratioRequisSolComprimeFondation;
    }

    public boolean isEtatRegleExcentricite() {
        return this.etatRegleExcentricite;
    }

    public boolean isEtatRegleRapportSigma() {
        return this.etatRegleRapportSigma;
    }

    public boolean isEtatVerificationSigma() {
        return this.etatVerificationSigma;
    }

    public boolean isEtatRegleSolComp() {
        return this.etatRegleSolComp;
    }

    public double getXresCalcMaxAdmissible() {
        return this.xresCalcMaxAdmissible;
    }

    public double getXresCalcMinAdmissible() {
        return this.xresCalcMinAdmissible;
    }

    public double getRatioSolComprimeFondation() {
        return this.ratioSolComprimeFondation;
    }

    public double getExcentriciteResCalcSature() {
        return this.excentriciteResCalcSature;
    }

    public double getExcentriciteResCalcHumide() {
        return this.excentriciteResCalcHumide;
    }

    public double getSigmaAmontHumide() {
        return this.sigmaAmontHumide;
    }

    public double getSigmaAmontSature() {
        return this.sigmaAmontSature;
    }

    public double getSigmaAvalHumide() {
        return this.sigmaAvalHumide;
    }

    public double getSigmaAvalSature() {
        return this.sigmaAvalSature;
    }

    public double getLongSemelleCompSature() {
        return this.longSemelleCompSature;
    }

    public double getLongSemelleCompHumide() {
        return this.longSemelleCompHumide;
    }

    public double getTauFondationHumide() {
        return this.tauFondationHumide;
    }

    public double getTauFondationSature() {
        return this.tauFondationSature;
    }

    public double getInclinResCalcSature() {
        return this.inclinResCalcSature;
    }

    public double getInclinResCalcHumide() {
        return this.inclinResCalcHumide;
    }

    public Hashtable getListeSat() {
        return this.listeSat;
    }

    public Hashtable getListeH() {
        return this.listeH;
    }

    public double getSigmamaxElsHum() {
        return this.sigmamaxElsHum;
    }

    public double getSigmamaxElsSat() {
        return this.sigmamaxElsSat;
    }

    public double getSigmaminElsHum() {
        return this.sigmaminElsHum;
    }

    public double getSigmaminElsSat() {
        return this.sigmaminElsSat;
    }

    public double getXresCalcHumide() {
        return this.xresCalcHumide;
    }

    public double getXresCalcSature() {
        return this.xresCalcSature;
    }

    public boolean isGammaUtiliseHumide() {
        return this.gammaUtiliseHumide;
    }

    public double getRatioRequisFasc62() {
        return this.ratioRequisFasc62;
    }
}

