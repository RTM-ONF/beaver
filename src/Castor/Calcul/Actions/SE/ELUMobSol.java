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

public class ELUMobSol
extends EtatLimiteSE {
    public static double GAMMA_Q = 2.0;
    public static double GAMMA_Q_Acc = 1.5;
    private double ratioRequisSolComprimeFondation = 100.0;
    private double ratioSolComprimeFondation = 0.0;
    private double rapportMaxAdmissibleSigmaMaxMin = 0.0;
    private double sigmaEffectiveFondation = 0.0;
    private double coefMinorPortanceGeometrieSolInclinaison = 0.0;
    private double inclinResCalc = 0.0;
    private double inclinResCalcHumide = 0.0;
    private double inclinResCalcSature = 0.0;
    private double quRuptureSolFond = 0.0;
    private double sigmaQprimReference = 0.0;
    private double rapportSigmaMaxMin = 0.0;
    private double xresCalcMinAdmissible = 0.0;
    private double xresCalcMaxAdmissible = 0.0;
    private boolean etatRegleExcentricite = false;
    private boolean etatRegleRapportSigma = false;
    private boolean stableEluMobSol = false;
    private boolean etatVerificationSigma = false;
    private Hashtable listeH = new Hashtable();
    private Hashtable listeSat = new Hashtable();
    private double excentriciteResCalcHumide = 0.0;
    private double excentriciteResCalcSature = 0.0;
    private double sigmaAmontHumide = 0.0;
    private double sigmaAmontSature = 0.0;
    private double sigmaAvalHumide = 0.0;
    private double sigmaAvalSature = 0.0;
    private double longSemelleCompHumide = 0.0;
    private double longSemelleCompSature = 0.0;
    private double tauFondationHumide = 0.0;
    private double tauFondationSature = 0.0;
    private double xresCalcHumide = 0.0;
    private double xresCalcSature = 0.0;
    private double excentriciteResCalcMinAdmissible = 0.0;
    private double excentriciteResCalcMaxAdmissible = 0.0;

    public ELUMobSol() {
    }

    public ELUMobSol(PlanDeCoupe laCoupe, CasDeCharge leCDC, ActionSituation actionSituationEnHumide, ActionSituation actionSituationEnSature, OptionsDeCalcul options) {
        super(laCoupe, leCDC, actionSituationEnHumide, actionSituationEnSature, options);
        this.ratioRequisSolComprimeFondation = options.getRatioRequisSolComprimeFondation();
        this.rapportMaxAdmissibleSigmaMaxMin = options.getRapportMaxAdmissibleSigmaMaxMin();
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
        double pondMeth = this.getPondMeth();
        double pondGMax = this.getPondGMax();
        double pondGMin = this.getPondGMin();
        double pondGWMax = this.getPondGWMax();
        double pondGWMin = this.getPondGWMin();
        double pondF1Q1 = this.getPondF1Q1();
        double pondF2Q2 = this.getPondF2Q2();
        double pondF3Q3 = this.getPondF3Q3();
        double resCalcHor = 0.0;
        double resCalcVer = 0.0;
        double momRenvCalc = 0.0;
        double momStabCalc = 0.0;
        if (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) {
            resCalcHor = resHorGPousTer + resHorGPseudo + resHorQFA;
            resCalcVer = resVerGPoi + resVerGPousTer + resVerGPseudoAsc + resVerGPseudoDesc + resVerQFA;
            momRenvCalc = momRenvGPousTer + momRenvGPseudo + momRenvQFA;
            momStabCalc = momStabGPoi + momStabGPousTer + momStabGPseudo + momStabQFA;
        } else {
            resCalcHor = (pondGMax * resHorGPousTer + pondGMax * resHorGPseudo + pondF1Q1 * resHorQFA) * pondMeth;
            resCalcVer = (pondGMax * resVerGPoi + pondGMax * resVerGPousTer + pondGMax * resVerGPseudoDesc + pondGMin * resVerGPseudoAsc + pondF1Q1 * resVerQFA) * pondMeth;
            momRenvCalc = (pondGMax * momRenvGPousTer + pondGMax * momRenvGPseudo + pondF1Q1 * momRenvQFA) * pondMeth;
            momStabCalc = (pondGMax * momStabGPoi + pondGMax * momStabGPousTer + pondGMax * momStabGPseudo + pondF1Q1 * momStabQFA) * pondMeth;
        }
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
        this.quRuptureSolFond = this.options.getTypeCalculSE() != 202 ? this.leCDC.getLaFondation().getSigmaRupture() * this.coefMinorPortanceGeometrieSolInclinaison * 1000.0 / GAMMA_Q : (this.leCDC.getSituation() == 2 ? this.leCDC.getLaFondation().getSigmaRupture() * 1000.0 / GAMMA_Q_Acc : this.leCDC.getLaFondation().getSigmaRupture() * 1000.0 / GAMMA_Q);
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

    private double calculAngleResult(Hashtable h) {
        double inclinResCalc = 0.0;
        double resCalcHor = new Double(h.get("resCalcHor").toString());
        double resCalcVer = new Double(h.get("resCalcVer").toString());
        inclinResCalc = resCalcVer == 0.0 ? 0.0 : Math.atan(resCalcHor / resCalcVer) * 180.0 / Math.PI;
        return inclinResCalc;
    }

    private void calculerCoefMinorPortanceGeometrieSolInclinaison() {
        this.coefMinorPortanceGeometrieSolInclinaison = Math.pow(1.0 - this.inclinResCalc / 45.0, 2.0);
    }

    private double calculTauFondation(Hashtable h, double longueurSemelleComp) {
        double resCalcHor = new Double(h.get("resCalcHor").toString());
        return resCalcHor / longueurSemelleComp;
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
        } else {
            if (excentriciteResCalc < 0.0) {
                sigmaMaxFondation = 2.0 * resCalcVer / (3.0 * xResCalc);
                longueurSemelleComp = 3.0 * xResCalc;
            } else {
                sigmaMaxFondation = 2.0 * resCalcVer / (3.0 * (this.longBaseSemelle - xResCalc));
                longueurSemelleComp = 3.0 * (this.longBaseSemelle - xResCalc);
            }
            sigmaMinFondation = 0.0;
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
        return sigmas;
    }

    private void calculMinMaxPointAppli() {
        if (this.options.getTypeCalculSE() == 201 || this.options.getTypeCalculSE() == 202) {
            switch ((int)this.ratioRequisSolComprimeFondation) {
                case 100: {
                    this.xresCalcMinAdmissible = this.longBaseSemelle / 3.0;
                    this.xresCalcMaxAdmissible = 2.0 * this.longBaseSemelle / 3.0;
                    this.excentriciteResCalcMinAdmissible = -this.longBaseSemelle / 6.0;
                    this.excentriciteResCalcMaxAdmissible = this.longBaseSemelle / 6.0;
                    break;
                }
                case 80: {
                    this.xresCalcMinAdmissible = 4.0 * this.longBaseSemelle / 15.0;
                    this.xresCalcMaxAdmissible = 11.0 * this.longBaseSemelle / 15.0;
                    this.excentriciteResCalcMinAdmissible = -7.0 * this.longBaseSemelle / 30.0;
                    this.excentriciteResCalcMaxAdmissible = 7.0 * this.longBaseSemelle / 30.0;
                    break;
                }
                case 75: {
                    this.xresCalcMinAdmissible = this.longBaseSemelle / 4.0;
                    this.xresCalcMaxAdmissible = 3.0 * this.longBaseSemelle / 4.0;
                    this.excentriciteResCalcMinAdmissible = -this.longBaseSemelle / 4.0;
                    this.excentriciteResCalcMaxAdmissible = this.longBaseSemelle / 4.0;
                    break;
                }
                default: {
                    this.xresCalcMinAdmissible = this.longBaseSemelle / 3.0 * this.ratioRequisSolComprimeFondation / 100.0;
                    this.xresCalcMaxAdmissible = this.longBaseSemelle - this.xresCalcMinAdmissible;
                    this.excentriciteResCalcMinAdmissible = this.xresCalcMinAdmissible - this.longBaseSemelle / 2.0;
                    this.excentriciteResCalcMaxAdmissible = this.xresCalcMaxAdmissible - this.longBaseSemelle / 2.0;
                }
            }
        }
    }

    private void verifierEtatRegleExcentricite(double xResCalc) {
        this.etatRegleExcentricite = this.ratioSolComprimeFondation >= this.ratioRequisSolComprimeFondation && xResCalc <= this.xresCalcMaxAdmissible && xResCalc >= this.xresCalcMinAdmissible;
    }

    private void verifierRapportContraintes(double sigmaMinFondation) {
        this.etatRegleRapportSigma = this.ratioSolComprimeFondation == 100.0 && sigmaMinFondation > 0.0 && this.rapportSigmaMaxMin < this.rapportMaxAdmissibleSigmaMaxMin;
    }

    private void verifierNiveauContraintes() {
        this.etatVerificationSigma = this.sigmaQprimReference <= this.quRuptureSolFond;
    }

    private void faireBilanEquilibre() {
        if (this.stableEluMobSol) {
            switch (this.options.getTypeCalculSE()) {
                case 200: {
                    this.etatEquilibre = this.etatVerificationSigma;
                    break;
                }
                case 201: {
                    this.etatEquilibre = this.etatVerificationSigma && this.etatRegleExcentricite;
                    break;
                }
                case 202: {
                    this.etatEquilibre = this.etatVerificationSigma && this.etatRegleExcentricite;
                }
            }
        } else {
            this.etatEquilibre = false;
        }
    }

    public void verifierEtatEquilibre() {
        this.listeH = this.calculerSollicitations(this.actionSituationEnHumide);
        this.listeSat = this.calculerSollicitations(this.actionSituationEnSature);
        this.inclinResCalcHumide = this.calculAngleResult(this.listeH);
        this.inclinResCalcSature = this.calculAngleResult(this.listeSat);
        this.inclinResCalc = this.options.getTypeCalculSE() == 202 ? this.inclinResCalcHumide : this.inclinResCalcSature;
        this.calculerCoefMinorPortanceGeometrieSolInclinaison();
        this.calculerQuRuptureSolFond();
        this.calculerSigmaEffectiveFondation();
        this.xresCalcHumide = this.calculAbcisseResCalc(this.listeH);
        this.xresCalcSature = this.calculAbcisseResCalc(this.listeSat);
        this.stableEluMobSol = !(this.xresCalcHumide < 0.0 || this.xresCalcHumide > this.longBaseSemelle || this.xresCalcSature < 0.0 || this.xresCalcSature > this.longBaseSemelle);
        this.excentriciteResCalcHumide = this.xresCalcHumide - this.longBaseSemelle / 2.0;
        this.excentriciteResCalcSature = this.xresCalcSature - this.longBaseSemelle / 2.0;
        Hashtable sigmasHumide = this.calculerSigmaAvalEtAmont(this.listeH, this.xresCalcHumide, this.excentriciteResCalcHumide);
        Hashtable sigmasSature = this.calculerSigmaAvalEtAmont(this.listeSat, this.xresCalcSature, this.excentriciteResCalcSature);
        this.sigmaAmontHumide = new Double(sigmasHumide.get("sigmaAmontFondation").toString());
        this.sigmaAmontSature = new Double(sigmasSature.get("sigmaAmontFondation").toString());
        this.sigmaAvalHumide = new Double(sigmasHumide.get("sigmaAvalFondation").toString());
        this.sigmaAvalSature = new Double(sigmasSature.get("sigmaAvalFondation").toString());
        double sigmamaxEluHum = new Double(sigmasHumide.get("sigmaMaxFondation").toString());
        double sigmaminEluHum = new Double(sigmasHumide.get("sigmaMinFondation").toString());
        double sigmamaxEluSat = new Double(sigmasSature.get("sigmaMaxFondation").toString());
        double sigmaminEluSat = new Double(sigmasSature.get("sigmaMinFondation").toString());
        this.longSemelleCompHumide = new Double(sigmasHumide.get("longueurSemelleComp").toString());
        this.longSemelleCompSature = new Double(sigmasSature.get("longueurSemelleComp").toString());
        this.sigmaQprimReference = this.options.getTypeCalculSE() == 202 ? (3.0 * sigmamaxEluHum + sigmaminEluHum) / 4.0 : (3.0 * sigmamaxEluSat + sigmaminEluSat) / 4.0;
        this.calculMinMaxPointAppli();
        this.ratioSolComprimeFondation = this.options.getTypeCalculSE() == 202 ? (Math.abs(this.excentriciteResCalcHumide) < this.longBaseSemelle / 6.0 ? 100.0 : this.longSemelleCompHumide / this.longBaseSemelle * 100.0) : (Math.abs(this.excentriciteResCalcSature) < this.longBaseSemelle / 6.0 ? 100.0 : this.longSemelleCompSature / this.longBaseSemelle * 100.0);
        this.tauFondationHumide = new Double(this.listeH.get("resCalcHor").toString()) / new Double(sigmasHumide.get("longueurSemelleComp").toString());
        this.tauFondationSature = new Double(this.listeSat.get("resCalcHor").toString()) / new Double(sigmasSature.get("longueurSemelleComp").toString());
        if (this.options.getTypeCalculSE() != 200) {
            this.xresCalcMinAdmissible = this.longBaseSemelle / 3.0 * this.ratioRequisSolComprimeFondation / 100.0;
            this.xresCalcMaxAdmissible = this.longBaseSemelle - this.xresCalcMinAdmissible;
        }
        if (this.options.getTypeCalculSE() == 202) {
            this.verifierEtatRegleExcentricite(this.xresCalcHumide);
        } else {
            this.verifierEtatRegleExcentricite(this.xresCalcSature);
        }
        if (this.options.getTypeCalculSE() == 201 && this.ratioRequisSolComprimeFondation == 100.0) {
            double sigmaMinFondation = new Double(sigmasSature.get("sigmaMinFondation").toString());
            if (sigmaMinFondation != 0.0) {
                this.rapportSigmaMaxMin = new Double(sigmasSature.get("sigmaMaxFondation").toString()) / sigmaMinFondation;
            }
            this.verifierRapportContraintes(sigmaMinFondation);
        }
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

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        leResDetaille.put("RapportMaxAdmissibleSigmaMaxMin", new Double(FormatDonnee.FormatDouble(this.options.getRapportMaxAdmissibleSigmaMaxMin())));
        leResDetaille.put("Verification de l'etat d'equilibre", new Boolean(this.etatEquilibre));
        leResDetaille.put("Type de calcul Stabilite externe", new Integer(this.options.getTypeCalculSE()));
        leResDetaille.put("Verification de l'etat de verification de sigma", new Boolean(this.etatVerificationSigma));
        leResDetaille.put("Contrainte (verticale) de r\u00e9f\u00e9rence", new Double(FormatDonnee.FormatDouble(this.sigmaQprimReference)));
        leResDetaille.put("Contrainte admissible en fondation", new Double(FormatDonnee.FormatDouble(this.quRuptureSolFond)));
        leResDetaille.put("Contrainte tangentielle solfondation", new Double(FormatDonnee.FormatDouble(this.options.getTypeCalculSE() == 202 ? this.tauFondationHumide : this.tauFondationSature)));
        leResDetaille.put("Inclinaison Resultante Calc", new Double(FormatDonnee.FormatDouble(this.getInclinResCalc())));
        if (this.options.getTypeCalculSE() == 201 || this.options.getTypeCalculSE() == 202) {
            if (this.options.getTypeCalculSE() == 202) {
                leResDetaille.put("Contrainte amont", new Double(FormatDonnee.FormatDouble(this.sigmaAmontHumide)));
                leResDetaille.put("Contrainte aval", new Double(FormatDonnee.FormatDouble(this.sigmaAvalHumide)));
                leResDetaille.put("Excentricite", new Double(FormatDonnee.FormatDouble(this.excentriciteResCalcHumide)));
                leResDetaille.put("sigma min", new Double(FormatDonnee.FormatDouble(this.sigmaAmontHumide < this.sigmaAvalHumide ? this.sigmaAmontHumide : this.sigmaAvalHumide)));
                leResDetaille.put("sigma max", new Double(FormatDonnee.FormatDouble(this.sigmaAmontHumide < this.sigmaAvalHumide ? this.sigmaAvalHumide : this.sigmaAmontHumide)));
            } else {
                leResDetaille.put("Contrainte amont", new Double(FormatDonnee.FormatDouble(this.sigmaAmontSature)));
                leResDetaille.put("Contrainte aval", new Double(FormatDonnee.FormatDouble(this.sigmaAvalSature)));
                leResDetaille.put("Excentricite", new Double(FormatDonnee.FormatDouble(this.excentriciteResCalcSature)));
                leResDetaille.put("sigma min", new Double(FormatDonnee.FormatDouble(this.sigmaAmontSature < this.sigmaAvalSature ? this.sigmaAmontSature : this.sigmaAvalSature)));
                leResDetaille.put("sigma max", new Double(FormatDonnee.FormatDouble(this.sigmaAmontSature < this.sigmaAvalSature ? this.sigmaAvalSature : this.sigmaAmontSature)));
            }
            leResDetaille.put("Verification de l'etat de la regle d'excentricite", new Boolean(this.etatRegleExcentricite));
            leResDetaille.put("Pourcentage de sol comprime en fondation", new Double(FormatDonnee.FormatDouble(this.ratioSolComprimeFondation)));
            leResDetaille.put("Pourcentage requis de sol comprim\u00e9", new Double(FormatDonnee.FormatDouble(this.ratioRequisSolComprimeFondation)));
            leResDetaille.put("Abscisse du point d'application de la r\u00e9sultante", new Double(FormatDonnee.FormatDouble(this.options.getTypeCalculSE() == 202 ? this.xresCalcHumide : this.xresCalcSature)));
            leResDetaille.put("Valeur minimale de l'abscisse du point d'application de la r\u00e9sultante", new Double(FormatDonnee.FormatDouble(this.xresCalcMinAdmissible)));
            leResDetaille.put("Valeur maximale de l'abscisse du point d'application de la r\u00e9sultante", new Double(FormatDonnee.FormatDouble(this.xresCalcMaxAdmissible)));
            leResDetaille.put("Verification de l'etat de la regle de rapport Sigma", new Boolean(this.etatRegleRapportSigma));
            leResDetaille.put("Inclinaison de la r\u00e9sultante de calcul", new Double(FormatDonnee.FormatDouble(this.inclinResCalc)));
            leResDetaille.put("Contrainte de rupture du sol en fondation", new Double(FormatDonnee.FormatDouble(this.quRuptureSolFond)));
            leResDetaille.put("Rapport contrainte maxi/contrainte mini", new Double(FormatDonnee.FormatDouble(this.rapportSigmaMaxMin)));
        }
    }

    public double getCoefMinorPortanceGeometrieSolInclinaison() {
        return this.coefMinorPortanceGeometrieSolInclinaison;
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

    public double getInclinResCalc() {
        return this.inclinResCalc;
    }

    public double getQuRuptureSolFond() {
        return this.quRuptureSolFond;
    }

    public double getRapportMaxAdmissibleSigmaMaxMin() {
        return this.rapportMaxAdmissibleSigmaMaxMin;
    }

    public double getRapportSigmaMaxMin() {
        return this.rapportSigmaMaxMin;
    }

    public double getRatioRequisSolComprimeFondation() {
        return this.ratioRequisSolComprimeFondation;
    }

    public double getRatioSolComprimeFondation() {
        return this.ratioSolComprimeFondation;
    }

    public double getSigmaEffectiveFondation() {
        return this.sigmaEffectiveFondation;
    }

    public double getSigmaQprimReference() {
        return this.sigmaQprimReference;
    }

    public double getExcentriciteResCalcHumide() {
        return this.excentriciteResCalcHumide;
    }

    public double getExcentriciteResCalcSature() {
        return this.excentriciteResCalcSature;
    }

    public double getLongSemelleCompHumide() {
        return this.longSemelleCompHumide;
    }

    public double getLongSemelleCompSature() {
        return this.longSemelleCompSature;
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

    public double getTauFondationHumide() {
        return this.tauFondationHumide;
    }

    public double getTauFondationSature() {
        return this.tauFondationSature;
    }

    public double getXresCalcHumide() {
        return this.xresCalcHumide;
    }

    public double getXresCalcMaxAdmissible() {
        return this.xresCalcMaxAdmissible;
    }

    public double getXresCalcMinAdmissible() {
        return this.xresCalcMinAdmissible;
    }

    public double getXresCalcSature() {
        return this.xresCalcSature;
    }

    public Hashtable getListeSat() {
        return this.listeSat;
    }

    public Hashtable getListeH() {
        return this.listeH;
    }

    public boolean isStableEluMobSol() {
        return this.stableEluMobSol;
    }
}

