/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SE.ELUMobSol;
import Castor.Calcul.Actions.SI.EtatLimiteSI;
import Castor.ES.FormatDonnee;
import java.util.TreeMap;

public class ELUFrottement
extends EtatLimiteSI {
    private ELUMobSol eluMobSol;
    private double exResCalcEluHumide = 0.0;
    private double exResCalcEluSature = 0.0;
    private double sigmaAmontEluHumide = 0.0;
    private double sigmaAvalEluHumide = 0.0;
    private double sigmaAmontEluSature = 0.0;
    private double sigmaAvalEluSature = 0.0;
    private double longueurSemelleCompEluHumide = 0.0;
    private double longueurSemelleCompEluSature = 0.0;
    private double tauCisailEluHumide = 0.0;
    private double tauCisailEluSature = 0.0;
    private double longTalELU = 0.0;
    private double bavolet = 0.0;
    private double longueurSemelle = 0.0;
    private double epaisSemelle = 0.0;
    private double sigmaContrainteHumide = 0.0;
    private double sigmaContrainteSature = 0.0;
    private double longSemCompHumide = 0.0;
    private double longSemCompSature = 0.0;

    public ELUFrottement() {
    }

    public ELUFrottement(ELUMobSol eluMobSol, double position, int codeSection) {
        super(eluMobSol.laCoupe, eluMobSol.leCDC, null, codeSection, position);
        eluMobSol.verifierEtatEquilibre();
        this.eluMobSol = eluMobSol;
        this.exResCalcEluHumide = eluMobSol.getExcentriciteResCalcHumide();
        this.exResCalcEluSature = eluMobSol.getExcentriciteResCalcSature();
        this.sigmaAmontEluHumide = eluMobSol.getSigmaAmontHumide();
        this.sigmaAvalEluHumide = eluMobSol.getSigmaAvalHumide();
        this.sigmaAmontEluSature = eluMobSol.getSigmaAmontSature();
        this.sigmaAvalEluSature = eluMobSol.getSigmaAvalSature();
        this.longueurSemelleCompEluHumide = eluMobSol.getLongSemelleCompHumide();
        this.longueurSemelleCompEluSature = eluMobSol.getLongSemelleCompSature();
        this.tauCisailEluHumide = eluMobSol.getTauFondationHumide();
        this.tauCisailEluSature = eluMobSol.getTauFondationSature();
        this.longTalELU = this.laCoupe.getLongTalon() - position;
        this.longueurSemelle = this.laCoupe.getLongBaseSemelle();
        this.epaisSemelle = this.laCoupe.getEpaisSemelle();
        this.bavolet = this.laCoupe.getLongBavolet();
        this.calculerForce();
    }

    public double calculerContrainteTalon(double exResCalcElu, double sigmaAmontElu, double sigmaAvalElu, double longueurSemelleCompElu) {
        double sigmaContrainte = 0.0;
        sigmaContrainte = Math.abs(exResCalcElu) <= this.longueurSemelle / 6.0 ? sigmaAmontElu + this.longTalELU * (sigmaAvalElu - sigmaAmontElu) / this.longueurSemelle : (exResCalcElu < 0.0 && this.longueurSemelle - this.longTalELU > longueurSemelleCompElu || exResCalcElu > 0.0 && this.longTalELU > longueurSemelleCompElu ? 0.0 : (exResCalcElu > 0.0 ? sigmaAmontElu * this.longTalELU / longueurSemelleCompElu : sigmaAvalElu * (longueurSemelleCompElu + this.longTalELU - this.longueurSemelle) / longueurSemelleCompElu));
        return sigmaContrainte;
    }

    public double calculerContrainteBavolet(double exResCalcElu, double sigmaAmontElu, double sigmaAvalElu, double longueurSemelleCompElu) {
        double sigmaContrainte = 0.0;
        sigmaContrainte = Math.abs(exResCalcElu) <= this.longueurSemelle / 6.0 ? sigmaAvalElu + this.bavolet * (sigmaAmontElu - sigmaAvalElu) / this.longueurSemelle : (exResCalcElu < 0.0 && longueurSemelleCompElu < this.bavolet || exResCalcElu > 0.0 && longueurSemelleCompElu < this.longueurSemelle - this.bavolet ? 0.0 : (exResCalcElu > 0.0 ? sigmaAmontElu * (longueurSemelleCompElu + this.bavolet - this.longueurSemelle) / longueurSemelleCompElu : sigmaAvalElu * this.bavolet / longueurSemelleCompElu));
        return sigmaContrainte;
    }

    public double calculerLongueurComprimeeTalon(double exResCalcElu, double sigmaContrainte, double sigmaAmontElu, double sigmaAvalElu, double longueurSemelleCompElu) {
        double longSemComp = 0.0;
        longSemComp = Math.abs(exResCalcElu) <= this.longueurSemelle / 6.0 ? this.longTalELU : (exResCalcElu > this.longueurSemelle / 6.0 ? (sigmaContrainte == 0.0 ? longueurSemelleCompElu : this.longTalELU) : (sigmaContrainte == 0.0 ? 0.0 : this.longTalELU - this.longueurSemelle + longueurSemelleCompElu));
        return longSemComp;
    }

    public double calculerLongueurComprimeeBavolet(double exResCalcElu, double sigmaContrainte, double sigmaAmontElu, double sigmaAvalElu, double longueurSemelleCompElu) {
        double longSemComp = 0.0;
        if (this.bavolet != 0.0) {
            longSemComp = Math.abs(exResCalcElu) <= this.longueurSemelle / 6.0 ? this.bavolet : (exResCalcElu > 0.0 ? (sigmaContrainte == 0.0 ? 0.0 : longueurSemelleCompElu + this.bavolet - this.longueurSemelle) : (sigmaContrainte == 0.0 ? longueurSemelleCompElu : this.bavolet));
        }
        return longSemComp;
    }

    public void calculerForce() {
        if (this.eluMobSol.isStableEluMobSol()) {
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
        this.sigmaContrainteHumide = this.calculerContrainteTalon(this.exResCalcEluHumide, this.sigmaAmontEluHumide, this.sigmaAvalEluHumide, this.longueurSemelleCompEluHumide);
        this.sigmaContrainteSature = this.calculerContrainteTalon(this.exResCalcEluSature, this.sigmaAmontEluSature, this.sigmaAvalEluSature, this.longueurSemelleCompEluSature);
        this.longSemCompHumide = this.calculerLongueurComprimeeTalon(this.exResCalcEluHumide, this.sigmaContrainteHumide, this.sigmaAmontEluHumide, this.sigmaAvalEluHumide, this.longueurSemelleCompEluHumide);
        this.longSemCompSature = this.calculerLongueurComprimeeTalon(this.exResCalcEluSature, this.sigmaContrainteSature, this.sigmaAmontEluSature, this.sigmaAvalEluSature, this.longueurSemelleCompEluSature);
        double frotFondEluHumide = this.tauCisailEluHumide * this.longSemCompHumide;
        double frotFondEluSature = this.tauCisailEluSature * this.longSemCompSature;
        double mFrotFondEluHumide = frotFondEluHumide * this.epaisSemelle / 2.0;
        double mFrotFondEluSature = frotFondEluSature * this.epaisSemelle / 2.0;
        double resultVertSolEluHumide = (this.sigmaContrainteHumide + this.sigmaAmontEluHumide) / 2.0 * this.longSemCompHumide;
        double resultVertSolEluSature = (this.sigmaContrainteSature + this.sigmaAmontEluSature) / 2.0 * this.longSemCompSature;
        double momentResultSolHumide = this.calculerMomentResultSol(this.sigmaContrainteHumide, this.sigmaAmontEluHumide, this.longSemCompHumide);
        double momentResultSolSature = this.calculerMomentResultSol(this.sigmaContrainteSature, this.sigmaAmontEluSature, this.longSemCompSature);
        this.setForceHumide(frotFondEluHumide);
        this.setMomentForceHumide(mFrotFondEluHumide);
        this.setResultanteHumide(resultVertSolEluHumide);
        this.setMomentResultanteHumide(momentResultSolHumide);
        this.setForceSature(frotFondEluSature);
        this.setMomentForceSature(mFrotFondEluSature);
        this.setResultanteSature(resultVertSolEluSature);
        this.setMomentResultanteSature(momentResultSolSature);
    }

    public void calculerForceBavolet() {
        this.sigmaContrainteHumide = this.calculerContrainteBavolet(this.exResCalcEluHumide, this.sigmaAmontEluHumide, this.sigmaAvalEluHumide, this.longueurSemelleCompEluHumide);
        this.sigmaContrainteSature = this.calculerContrainteBavolet(this.exResCalcEluSature, this.sigmaAmontEluSature, this.sigmaAvalEluSature, this.longueurSemelleCompEluSature);
        this.longSemCompHumide = this.calculerLongueurComprimeeBavolet(this.exResCalcEluHumide, this.sigmaContrainteHumide, this.sigmaAmontEluHumide, this.sigmaAvalEluHumide, this.longueurSemelleCompEluHumide);
        this.longSemCompSature = this.calculerLongueurComprimeeBavolet(this.exResCalcEluSature, this.sigmaContrainteSature, this.sigmaAmontEluSature, this.sigmaAvalEluSature, this.longueurSemelleCompEluSature);
        double frotFondBavEluHumide = this.tauCisailEluHumide * this.longSemCompHumide;
        double frotFondBavEluSature = this.tauCisailEluSature * this.longSemCompSature;
        double mFrotFondBavEluHumide = frotFondBavEluHumide * this.epaisSemelle / 2.0;
        double mFrotFondBavEluSature = frotFondBavEluSature * this.epaisSemelle / 2.0;
        double resultVertBavEluHumide = (this.sigmaContrainteHumide + this.sigmaAmontEluHumide) / 2.0 * this.longSemCompHumide;
        double resultVertBavEluSature = (this.sigmaContrainteSature + this.sigmaAmontEluSature) / 2.0 * this.longSemCompSature;
        double momentResultBavHumide = this.calculerMomentResultBav(this.sigmaContrainteHumide, this.sigmaAvalEluHumide, this.longSemCompHumide);
        double momentResultBavSature = this.calculerMomentResultBav(this.sigmaContrainteSature, this.sigmaAvalEluSature, this.longSemCompSature);
        this.setForceHumide(frotFondBavEluHumide);
        this.setMomentForceHumide(mFrotFondBavEluHumide);
        this.setResultanteHumide(resultVertBavEluHumide);
        this.setMomentResultanteHumide(momentResultBavHumide);
        this.setForceSature(frotFondBavEluSature);
        this.setMomentForceSature(mFrotFondBavEluSature);
        this.setResultanteSature(resultVertBavEluSature);
        this.setMomentResultanteSature(momentResultBavSature);
    }

    private double calculerMomentResultSol(double sigmaContrainte, double sigmaAmontEls, double longSemComp) {
        double momentResultSol = 0.0;
        momentResultSol = sigmaContrainte < sigmaAmontEls ? Math.pow(this.longTalELU, 2.0) * sigmaContrainte / 2.0 + (this.longTalELU - longSemComp / 3.0) * (sigmaAmontEls - sigmaContrainte) * longSemComp / 2.0 : Math.pow(longSemComp, 2.0) * (sigmaContrainte + 2.0 * sigmaAmontEls) / 6.0;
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

    public double getTauCisailEluHumide() {
        return this.tauCisailEluHumide;
    }

    public double getTauCisailEluSature() {
        return this.tauCisailEluSature;
    }

    public double getLongSemCompHumide() {
        return this.longSemCompHumide;
    }

    public double getLongSemCompSature() {
        return this.longSemCompSature;
    }
}

