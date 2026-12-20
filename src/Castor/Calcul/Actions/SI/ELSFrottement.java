/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SE.ELSMobSol;
import Castor.Calcul.Actions.SI.EtatLimiteSI;
import Castor.ES.FormatDonnee;
import java.util.TreeMap;

public class ELSFrottement
extends EtatLimiteSI {
    protected ELSMobSol elsMobSol;
    private double exResCalcElsHumide = 0.0;
    private double exResCalcElsSature = 0.0;
    private double sigmaAmontElsHumide = 0.0;
    private double sigmaAvalElsHumide = 0.0;
    private double sigmaAmontElsSature = 0.0;
    private double sigmaAvalElsSature = 0.0;
    private double longueurSemelleCompElsHumide = 0.0;
    private double longueurSemelleCompElsSature = 0.0;
    private double tauCisailElsHumide = 0.0;
    private double tauCisailElsSature = 0.0;
    private double longTal = 0.0;
    private double bavolet = 0.0;
    private double longueurSemelle = 0.0;
    private double epaisSemelle = 0.0;
    private double sigmaContrainteHumide = 0.0;
    private double sigmaContrainteSature = 0.0;
    private double longSemCompHumide = 0.0;
    private double longSemCompSature = 0.0;
    private boolean cas = false;

    public ELSFrottement() {
    }

    public ELSFrottement(ELSMobSol elsMobSol, double position, int codeSection) {
        super(elsMobSol.laCoupe, elsMobSol.leCDC, null, codeSection, position);
        this.elsMobSol = elsMobSol;
        this.exResCalcElsHumide = elsMobSol.getExcentriciteResCalcHumide();
        this.exResCalcElsSature = elsMobSol.getExcentriciteResCalcSature();
        this.sigmaAmontElsHumide = elsMobSol.getSigmaAmontHumide();
        this.sigmaAvalElsHumide = elsMobSol.getSigmaAvalHumide();
        this.sigmaAmontElsSature = elsMobSol.getSigmaAmontSature();
        this.sigmaAvalElsSature = elsMobSol.getSigmaAvalSature();
        this.longueurSemelleCompElsHumide = elsMobSol.getLongSemelleCompHumide();
        this.longueurSemelleCompElsSature = elsMobSol.getLongSemelleCompSature();
        this.tauCisailElsHumide = elsMobSol.getTauFondationHumide();
        this.tauCisailElsSature = elsMobSol.getTauFondationSature();
        this.longTal = this.laCoupe.getLongTalon() - position;
        this.longueurSemelle = this.laCoupe.getLongBaseSemelle();
        this.epaisSemelle = this.laCoupe.getEpaisSemelle();
        this.bavolet = this.laCoupe.getLongBavolet();
        this.calculerForce();
    }

    public double calculerContrainteTalon(double exResCalcEls, double sigmaAmontEls, double sigmaAvalEls, double longueurSemelleCompEls) {
        double sigmaContrainte = 0.0;
        sigmaContrainte = Math.abs(exResCalcEls) <= this.longueurSemelle / 6.0 ? sigmaAmontEls + this.longTal * (sigmaAvalEls - sigmaAmontEls) / this.longueurSemelle : (exResCalcEls < 0.0 && this.longueurSemelle - this.longTal > longueurSemelleCompEls || exResCalcEls > 0.0 && this.longTal > longueurSemelleCompEls ? 0.0 : (exResCalcEls > 0.0 ? sigmaAmontEls * this.longTal / longueurSemelleCompEls : sigmaAvalEls * (longueurSemelleCompEls + this.longTal - this.longueurSemelle) / longueurSemelleCompEls));
        return sigmaContrainte;
    }

    public double calculerContrainteBavolet(double exResCalcEls, double sigmaAmontEls, double sigmaAvalEls, double longueurSemelleCompEls) {
        double sigmaContrainte = 0.0;
        sigmaContrainte = Math.abs(exResCalcEls) <= this.longueurSemelle / 6.0 ? sigmaAvalEls + this.bavolet * (sigmaAmontEls - sigmaAvalEls) / this.longueurSemelle : (exResCalcEls < 0.0 && longueurSemelleCompEls < this.bavolet || exResCalcEls > 0.0 && longueurSemelleCompEls < this.longueurSemelle - this.bavolet ? 0.0 : (exResCalcEls > 0.0 ? sigmaAmontEls * (longueurSemelleCompEls + this.bavolet - this.longueurSemelle) / longueurSemelleCompEls : sigmaAvalEls * this.bavolet / longueurSemelleCompEls));
        return sigmaContrainte;
    }

    public double calculerLongueurComprimeeTalon(double exResCalcEls, double sigmaContrainte, double sigmaAmontEls, double sigmaAvalEls, double longueurSemelleCompEls) {
        double longSemComp = 0.0;
        longSemComp = Math.abs(exResCalcEls) <= this.longueurSemelle / 6.0 ? this.longTal : (exResCalcEls > this.longueurSemelle / 6.0 ? (sigmaContrainte == 0.0 ? longueurSemelleCompEls : this.longTal) : (sigmaContrainte == 0.0 ? 0.0 : this.longTal - this.longueurSemelle + longueurSemelleCompEls));
        return longSemComp;
    }

    public double calculerLongueurComprimeeBavolet(double exResCalcEls, double sigmaContrainte, double sigmaAmontEls, double sigmaAvalEls, double longueurSemelleCompEls) {
        double longSemComp = 0.0;
        if (this.bavolet != 0.0) {
            longSemComp = Math.abs(exResCalcEls) <= this.longueurSemelle / 6.0 ? this.bavolet : (exResCalcEls > 0.0 ? (sigmaContrainte == 0.0 ? 0.0 : longueurSemelleCompEls + this.bavolet - this.longueurSemelle) : (sigmaContrainte == 0.0 ? longueurSemelleCompEls : this.bavolet));
        }
        return longSemComp;
    }

    public void calculerForce() {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            switch (this.codeSection) {
                case 1: {
                    this.calculerForceTalon();
                    break;
                }
                case 2: {
                    this.calculerForceBavolet();
                    break;
                }
                case 0: {
                    break;
                }
            }
        }
    }

    public void calculerForceTalon() {
        this.sigmaContrainteHumide = this.calculerContrainteTalon(this.exResCalcElsHumide, this.sigmaAmontElsHumide, this.sigmaAvalElsHumide, this.longueurSemelleCompElsHumide);
        this.sigmaContrainteSature = this.calculerContrainteTalon(this.exResCalcElsSature, this.sigmaAmontElsSature, this.sigmaAvalElsSature, this.longueurSemelleCompElsSature);
        this.longSemCompHumide = this.calculerLongueurComprimeeTalon(this.exResCalcElsHumide, this.sigmaContrainteHumide, this.sigmaAmontElsHumide, this.sigmaAvalElsHumide, this.longueurSemelleCompElsHumide);
        this.longSemCompSature = this.calculerLongueurComprimeeTalon(this.exResCalcElsSature, this.sigmaContrainteSature, this.sigmaAmontElsSature, this.sigmaAvalElsSature, this.longueurSemelleCompElsSature);
        double frotFondElsHumide = this.tauCisailElsHumide * this.longSemCompHumide;
        double frotFondElsSature = this.tauCisailElsSature * this.longSemCompSature;
        double mFrotFondElsHumide = frotFondElsHumide * this.epaisSemelle / 2.0;
        double mFrotFondElsSature = frotFondElsSature * this.epaisSemelle / 2.0;
        double resultVertSolElsHumide = (this.sigmaContrainteHumide + this.sigmaAmontElsHumide) / 2.0 * this.longSemCompHumide;
        double resultVertSolElsSature = (this.sigmaContrainteSature + this.sigmaAmontElsSature) / 2.0 * this.longSemCompSature;
        double momentResultSolHumide = this.calculerMomentResultSol(this.sigmaContrainteHumide, this.sigmaAmontElsHumide, this.longSemCompHumide);
        double momentResultSolSature = this.calculerMomentResultSol(this.sigmaContrainteSature, this.sigmaAmontElsSature, this.longSemCompSature);
        this.setForceHumide(frotFondElsHumide);
        this.setMomentForceHumide(mFrotFondElsHumide);
        this.setResultanteHumide(resultVertSolElsHumide);
        this.setMomentResultanteHumide(momentResultSolHumide);
        this.setForceSature(frotFondElsSature);
        this.setMomentForceSature(mFrotFondElsSature);
        this.setResultanteSature(resultVertSolElsSature);
        this.setMomentResultanteSature(momentResultSolSature);
    }

    public void calculerForceBavolet() {
        this.sigmaContrainteHumide = this.calculerContrainteBavolet(this.exResCalcElsHumide, this.sigmaAmontElsHumide, this.sigmaAvalElsHumide, this.longueurSemelleCompElsHumide);
        this.sigmaContrainteSature = this.calculerContrainteBavolet(this.exResCalcElsSature, this.sigmaAmontElsSature, this.sigmaAvalElsSature, this.longueurSemelleCompElsSature);
        this.longSemCompHumide = this.calculerLongueurComprimeeBavolet(this.exResCalcElsHumide, this.sigmaContrainteHumide, this.sigmaAmontElsHumide, this.sigmaAvalElsHumide, this.longueurSemelleCompElsHumide);
        this.longSemCompSature = this.calculerLongueurComprimeeBavolet(this.exResCalcElsSature, this.sigmaContrainteSature, this.sigmaAmontElsSature, this.sigmaAvalElsSature, this.longueurSemelleCompElsSature);
        double frotFondBavElsHumide = this.tauCisailElsHumide * this.longSemCompHumide;
        double frotFondBavElsSature = this.tauCisailElsSature * this.longSemCompSature;
        double mFrotFondBavElsHumide = frotFondBavElsHumide * this.epaisSemelle / 2.0;
        double mFrotFondBavElsSature = frotFondBavElsSature * this.epaisSemelle / 2.0;
        double resultVertBavElsHumide = (this.sigmaContrainteHumide + this.sigmaAmontElsHumide) / 2.0 * this.longSemCompHumide;
        double resultVertBavElsSature = (this.sigmaContrainteSature + this.sigmaAmontElsSature) / 2.0 * this.longSemCompSature;
        double momentResultBavHumide = this.calculerMomentResultBav(this.sigmaContrainteHumide, this.sigmaAvalElsHumide, this.longSemCompHumide);
        double momentResultBavSature = this.calculerMomentResultBav(this.sigmaContrainteSature, this.sigmaAvalElsSature, this.longSemCompSature);
        this.setForceHumide(frotFondBavElsHumide);
        this.setMomentForceHumide(mFrotFondBavElsHumide);
        this.setResultanteHumide(resultVertBavElsHumide);
        this.setMomentResultanteHumide(momentResultBavHumide);
        this.setForceSature(frotFondBavElsSature);
        this.setMomentForceSature(mFrotFondBavElsSature);
        this.setResultanteSature(resultVertBavElsSature);
        this.setMomentResultanteSature(momentResultBavSature);
    }

    private double calculerMomentResultSol(double sigmaContrainte, double sigmaAmontEls, double longSemComp) {
        double momentResultSol = 0.0;
        momentResultSol = sigmaContrainte < sigmaAmontEls ? Math.pow(this.longTal, 2.0) * sigmaContrainte / 2.0 + (this.longTal - longSemComp / 3.0) * (sigmaAmontEls - sigmaContrainte) * longSemComp / 2.0 : Math.pow(longSemComp, 2.0) * (sigmaContrainte + 2.0 * sigmaAmontEls) / 6.0;
        return momentResultSol;
    }

    private double calculerMomentResultBav(double sigmaContrainte, double sigmaAvalEls, double longSemComp) {
        double momentResultBav = 0.0;
        momentResultBav = sigmaContrainte < sigmaAvalEls ? Math.pow(this.bavolet, 2.0) * sigmaContrainte / 2.0 + (this.bavolet - longSemComp / 3.0) * (sigmaAvalEls - sigmaContrainte) * longSemComp / 2.0 : Math.pow(longSemComp, 2.0) * (sigmaContrainte + 2.0 * sigmaAvalEls) / 6.0;
        return momentResultBav;
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        super.miseAJourResDetaille(leResDetaille);
        leResDetaille.put("Sigma contrainte en humide", new Double(FormatDonnee.FormatDouble(this.sigmaContrainteHumide)));
        leResDetaille.put("Longueur section soumise \u00e0 compression en humide", new Double(FormatDonnee.FormatDouble(this.longSemCompHumide)));
        leResDetaille.put("Sigma contrainte en sature", new Double(FormatDonnee.FormatDouble(this.sigmaContrainteSature)));
        leResDetaille.put("Longueur section soumise \u00e0 compression en sature", new Double(FormatDonnee.FormatDouble(this.longSemCompSature)));
    }

    public int getCodeSection() {
        return this.codeSection;
    }

    public double getPosition() {
        return this.position;
    }

    public double getSigmaContrainteSature() {
        return this.sigmaContrainteSature;
    }

    public double getSigmaContrainteHumide() {
        return this.sigmaContrainteHumide;
    }

    public double getTauCisailElsHumide() {
        return this.tauCisailElsHumide;
    }

    public double getTauCisailElsSature() {
        return this.tauCisailElsSature;
    }

    public double getSigmaAvalElsSature() {
        return this.sigmaAvalElsSature;
    }

    public double getSigmaAvalElsHumide() {
        return this.sigmaAvalElsHumide;
    }

    public double getSigmaAmontElsSature() {
        return this.sigmaAmontElsSature;
    }

    public double getSigmaAmontElsHumide() {
        return this.sigmaAmontElsHumide;
    }

    public double getLongSemCompSature() {
        return this.longSemCompSature;
    }

    public double getLongSemCompHumide() {
        return this.longSemCompHumide;
    }

    public double getLongTal() {
        return this.longTal;
    }
}

