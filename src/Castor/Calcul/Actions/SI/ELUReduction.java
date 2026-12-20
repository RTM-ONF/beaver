/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SI.ELUFrottement;
import Castor.Calcul.Actions.SI.EtatLimiteSI;
import Castor.Calcul.Actions.SI.F_SI_PousTerres;
import Castor.Calcul.Actions.SI.G1_SI_PoidPropre;
import Castor.Calcul.Actions.SI.G21_G31_SI_PoidAtter;
import Castor.Calcul.Actions.SI.G22_G32_SI_PousAtter;
import Castor.Calcul.Actions.SI.G33_SI_SousPressions;
import Castor.Calcul.Actions.SI.Q11_SI_PousSurchgLiq;
import Castor.Calcul.Actions.SI.Q12_SI_PoidSurchgLiq;
import Castor.Calcul.Actions.SI.Q13_FA13_SI_PousHydroOuDyn;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import java.util.TreeMap;

public class ELUReduction
extends EtatLimiteSI {
    private ELUFrottement eluFrot;
    private double penteAtt = 0.0;
    private double contrainteAval = 0.0;
    private double contrainteAmont = 0.0;
    private double pondMeth = this.getPondMeth();
    private double pondF1Q1 = this.getPondF1Q1();
    private double pondGMax = this.getPondGMax();
    private F_SI_PousTerres actionF = new F_SI_PousTerres();
    private G1_SI_PoidPropre actionG1 = new G1_SI_PoidPropre();
    private G21_G31_SI_PoidAtter actionG21G31 = new G21_G31_SI_PoidAtter();
    private G22_G32_SI_PousAtter actionG22G32 = new G22_G32_SI_PousAtter();
    private G33_SI_SousPressions actionG33 = new G33_SI_SousPressions();
    private Q11_SI_PousSurchgLiq actionQ11 = new Q11_SI_PousSurchgLiq();
    private Q12_SI_PoidSurchgLiq actionQ12 = new Q12_SI_PoidSurchgLiq();
    private Q13_FA13_SI_PousHydroOuDyn actionQ13 = new Q13_FA13_SI_PousHydroOuDyn();

    public ELUReduction() {
    }

    public ELUReduction(ELUFrottement eluFrot, OptionsDeCalcul options) {
        super(eluFrot.laCoupe, eluFrot.leCDC, options, eluFrot.codeSection, eluFrot.position);
        this.eluFrot = eluFrot;
        this.calculerForce();
    }

    public void calculerForce() {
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
                this.calculerForceVoile();
                break;
            }
        }
    }

    public void calculerForceTalon() {
        this.actionF = new F_SI_PousTerres(this.laCoupe, this.leCDC, this.position);
        this.actionG1 = new G1_SI_PoidPropre(this.laCoupe, this.leCDC, this.position, 1);
        this.actionG21G31 = new G21_G31_SI_PoidAtter(this.laCoupe, this.leCDC, this.position);
        this.actionG22G32 = new G22_G32_SI_PousAtter(this.laCoupe, this.leCDC, this.position, 1);
        this.actionG33 = new G33_SI_SousPressions(this.laCoupe, this.leCDC, this.position, 1);
        this.actionQ11 = new Q11_SI_PousSurchgLiq(this.laCoupe, this.leCDC, this.position, 1);
        this.actionQ12 = new Q12_SI_PoidSurchgLiq(this.laCoupe, this.leCDC, this.position, 1);
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            this.effortNormalHumide = this.pondMeth * (this.pondGMax * this.actionG22G32.getIntensiteVHumide() + this.pondF1Q1 * this.actionQ11.getIntensiteV()) - this.eluFrot.getForceHumide();
            this.effortTranchantHumide = this.pondMeth * (this.pondGMax * this.actionG1.getIntensiteV() + this.pondGMax * this.actionG21G31.getIntensiteVHumide() + this.pondGMax * this.actionF.getG22TalV() + this.pondF1Q1 * this.actionQ12.getIntensiteV() + this.pondF1Q1 * this.actionF.getQFA11TalV()) - this.eluFrot.getResultanteHumide() - this.pondMeth * this.pondGMax * this.actionG33.getIntensiteV();
            this.momentEffortHumide = -this.pondMeth * (this.pondGMax * this.actionG1.getMomentV() + this.pondGMax * this.actionG21G31.getMomentVHumide() + this.pondGMax * this.actionF.getMG22TalV() + this.pondF1Q1 * this.actionF.getMQFA11TalV() + this.pondF1Q1 * this.actionQ12.getMomentV()) + this.pondMeth * this.pondGMax * (this.actionG22G32.getMomentVHumide() + this.actionG33.getMomentV()) + this.eluFrot.getMomentResultanteHumide() + this.eluFrot.getMomentForceHumide();
            if (this.options.getTypeCalculSE() != 202) {
                this.effortNormalSature = this.pondMeth * (this.pondGMax * this.actionG22G32.getIntensiteVSature() + this.pondF1Q1 * this.actionQ11.getIntensiteV()) - this.eluFrot.getForceSature();
                this.effortTranchantSature = this.pondMeth * (this.pondGMax * this.actionG1.getIntensiteV() + this.pondGMax * this.actionG21G31.getIntensiteVSature() + this.pondGMax * this.actionF.getG22TalV() + this.pondF1Q1 * this.actionQ12.getIntensiteV() + this.pondF1Q1 * this.actionF.getQFA11TalV()) - this.eluFrot.getResultanteSature() - this.pondMeth * this.pondGMax * this.actionG33.getIntensiteV();
                this.momentEffortSature = -this.pondMeth * (this.pondGMax * this.actionG1.getMomentV() + this.pondGMax * this.actionG21G31.getMomentVSature() + this.pondGMax * this.actionF.getMG22TalV() + this.pondF1Q1 * this.actionF.getMQFA11TalV() + this.pondF1Q1 * this.actionQ12.getMomentV()) + this.pondMeth * this.pondGMax * (this.actionG22G32.getMomentVSature() + this.actionG33.getMomentV()) + this.eluFrot.getMomentResultanteSature() + this.eluFrot.getMomentForceSature();
            }
        } else {
            this.effortNormalHumide = this.actionG22G32.getIntensiteVHumide() + this.actionQ11.getIntensiteV() - this.eluFrot.getForceHumide();
            this.effortTranchantHumide = this.actionG1.getIntensiteV() + this.actionG21G31.getIntensiteVHumide() + this.actionF.getIntensiteV() + this.actionQ12.getIntensiteV() - this.eluFrot.getResultanteHumide() - this.actionG33.getIntensiteV();
            this.momentEffortHumide = -(this.actionG1.getMomentV() + this.actionG21G31.getMomentVHumide() + this.actionF.getMomentV() + this.actionQ12.getMomentV()) + this.actionG22G32.getMomentVHumide() + this.actionG33.getMomentV() + this.eluFrot.getMomentResultanteHumide() + this.eluFrot.getMomentForceHumide();
            if (this.options.getTypeCalculSE() != 202) {
                this.effortNormalSature = this.actionG22G32.getIntensiteVSature() + this.actionQ11.getIntensiteV() - this.eluFrot.getForceSature();
                this.effortTranchantSature = this.actionG1.getIntensiteV() + this.actionG21G31.getIntensiteVSature() + this.actionF.getIntensiteV() + this.actionQ12.getIntensiteV() - this.eluFrot.getResultanteSature() - this.actionG33.getIntensiteV();
                this.momentEffortSature = -(this.actionG1.getMomentV() + this.actionG21G31.getMomentVSature() + this.actionF.getMomentV() + this.actionQ12.getMomentV()) + this.actionG22G32.getMomentVSature() + this.actionG33.getMomentV() + this.eluFrot.getMomentResultanteSature() + this.eluFrot.getMomentForceSature();
            }
        }
        this.setEffortNormalHumide(this.effortNormalHumide);
        this.setExcentriciteHumide(this.excentriciteHumide);
        this.setEffortTranchantHumide(this.effortTranchantHumide);
        this.setMomentEffortHumide(this.momentEffortHumide);
        if (this.options.getTypeCalculSE() != 202) {
            this.setEffortNormalSature(this.effortNormalSature);
            this.setExcentriciteSature(this.excentriciteSature);
            this.setEffortTranchantSature(this.effortTranchantSature);
            this.setMomentEffortSature(this.momentEffortSature);
        }
        this.setActionF(this.actionF);
        this.setActionG1(this.actionG1);
        this.setActionG21G31(this.actionG21G31);
        this.setActionG22G32(this.actionG22G32);
        this.setActionG33(this.actionG33);
        this.setActionQ11(this.actionQ11);
        this.setActionQ12(this.actionQ12);
    }

    public void calculerForceBavolet() {
        this.actionG1 = new G1_SI_PoidPropre(this.laCoupe, this.leCDC, this.position, 2);
        this.actionG33 = new G33_SI_SousPressions(this.laCoupe, this.leCDC, this.position, 2);
        this.effortNormalHumide = this.eluFrot.getForceHumide();
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            this.effortTranchantHumide = -this.pondMeth * this.pondGMax * this.actionG1.getIntensiteV() + this.eluFrot.getResultanteHumide() + this.pondMeth * this.pondGMax * this.actionG33.getIntensiteV();
            this.momentEffortHumide = this.pondMeth * this.pondGMax * this.actionG1.getMomentV() - this.eluFrot.getMomentResultanteHumide() - this.pondMeth * this.pondGMax * this.actionG33.getMomentV() + this.eluFrot.getMomentForceHumide();
        } else {
            this.effortTranchantHumide = -this.actionG1.getIntensiteV() + this.eluFrot.getResultanteHumide() + this.actionG33.getIntensiteV();
            this.momentEffortHumide = this.actionG1.getMomentV() - this.eluFrot.getMomentResultanteHumide() - this.actionG33.getMomentV() + this.eluFrot.getMomentForceHumide();
        }
        if (this.options.getTypeCalculSE() != 202) {
            this.effortNormalSature = this.eluFrot.getForceSature();
            if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
                this.effortTranchantSature = -this.pondMeth * this.pondGMax * this.actionG1.getIntensiteV() + this.eluFrot.getResultanteSature() + this.pondMeth * this.pondGMax * this.actionG33.getIntensiteV();
                this.momentEffortSature = this.pondMeth * this.pondGMax * this.actionG1.getMomentV() - this.eluFrot.getMomentResultanteSature() - this.pondMeth * this.pondGMax * this.actionG33.getMomentV() + this.eluFrot.getMomentForceSature();
            } else {
                this.effortTranchantSature = -this.actionG1.getIntensiteV() + this.eluFrot.getResultanteSature() + this.actionG33.getIntensiteV();
                this.momentEffortSature = this.actionG1.getMomentV() - this.eluFrot.getMomentResultanteSature() - this.actionG33.getMomentV() + this.eluFrot.getMomentForceSature();
            }
        }
        this.setEffortNormalHumide(this.effortNormalHumide);
        this.setExcentriciteHumide(this.excentricite);
        this.setEffortTranchantHumide(this.effortTranchantHumide);
        this.setMomentEffortHumide(this.momentEffortHumide);
        if (this.options.getTypeCalculSE() != 202) {
            this.setEffortNormalSature(this.effortNormalSature);
            this.setExcentriciteSature(this.excentricite);
            this.setEffortTranchantSature(this.effortTranchantSature);
            this.setMomentEffortSature(this.momentEffortSature);
        }
        this.setActionG1(this.actionG1);
        this.setActionG33(this.actionG33);
    }

    public void calculerForceVoile() {
        this.actionG1 = new G1_SI_PoidPropre(this.laCoupe, this.leCDC, this.position, 0);
        this.actionG22G32 = new G22_G32_SI_PousAtter(this.laCoupe, this.leCDC, this.position, 0);
        this.actionQ11 = new Q11_SI_PousSurchgLiq(this.laCoupe, this.leCDC, this.position, 0);
        this.actionQ13 = new Q13_FA13_SI_PousHydroOuDyn(this.laCoupe, this.leCDC, this.position);
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            this.effortNormal = this.pondMeth * this.pondGMax * this.actionG1.getIntensiteV();
            this.effortTranchantHumide = -this.pondMeth * (this.pondGMax * this.actionG22G32.getIntensiteVHumide() + this.pondF1Q1 * this.actionQ11.getIntensiteV() + this.pondF1Q1 * this.actionQ13.getIntensiteV());
            this.momentEffortHumide = this.pondMeth * (this.pondGMax * this.actionG22G32.getMomentVHumide() + this.pondF1Q1 * this.actionQ11.getMomentV() + this.pondF1Q1 * this.actionQ13.getMomentV()) - this.pondMeth * this.pondGMax * this.actionG1.getMomentV();
        } else {
            this.effortNormal = this.actionG1.getIntensiteV();
            this.effortTranchantHumide = -(this.actionG22G32.getIntensiteVHumide() + this.actionQ11.getIntensiteV() + this.actionQ13.getIntensiteV());
            this.momentEffortHumide = this.actionG22G32.getMomentVHumide() + this.actionQ11.getMomentV() + this.actionQ13.getMomentV() - this.actionG1.getMomentV();
        }
        if (this.options.getTypeCalculSE() != 202) {
            if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
                this.effortTranchantSature = -this.pondMeth * (this.pondGMax * this.actionG22G32.getIntensiteVSature() + this.pondF1Q1 * this.actionQ11.getIntensiteV() + this.pondF1Q1 * this.actionQ13.getIntensiteV());
                this.momentEffortSature = this.pondMeth * (this.pondGMax * this.actionG22G32.getMomentVSature() + this.pondF1Q1 * this.actionQ11.getMomentV() + this.pondF1Q1 * this.actionQ13.getMomentV()) - this.pondMeth * this.pondGMax * this.actionG1.getMomentV();
            } else {
                this.effortTranchantSature = -(this.actionG22G32.getIntensiteVSature() + this.actionQ11.getIntensiteV() + this.actionQ13.getIntensiteV());
                this.momentEffortSature = this.actionG22G32.getMomentVSature() + this.actionQ11.getMomentV() + this.actionQ13.getMomentV() - this.actionG1.getMomentV();
            }
        }
        this.setEffortNormalHumide(this.effortNormal);
        this.setExcentriciteHumide(this.excentricite);
        this.setEffortTranchantHumide(this.effortTranchantHumide);
        this.setMomentEffortHumide(this.momentEffortHumide);
        if (this.options.getTypeCalculSE() != 202) {
            this.setEffortNormalSature(this.effortNormal);
            this.setExcentriciteSature(this.excentricite);
            this.setEffortTranchantSature(this.effortTranchantSature);
            this.setMomentEffortSature(this.momentEffortSature);
        }
        this.setActionG1(this.actionG1);
        this.setActionG22G32(this.actionG22G32);
        this.setActionQ11(this.actionQ11);
        this.setActionQ13(this.actionQ13);
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        super.miseAJourResDetaille(leResDetaille);
        leResDetaille.put("ELUReduction", this);
    }

    public int getCodeSection() {
        return this.codeSection;
    }

    public F_SI_PousTerres getActionF() {
        return this.actionF;
    }

    public G1_SI_PoidPropre getActionG1() {
        return this.actionG1;
    }

    public G21_G31_SI_PoidAtter getActionG21G31() {
        return this.actionG21G31;
    }

    public G22_G32_SI_PousAtter getActionG22G32() {
        return this.actionG22G32;
    }

    public Q11_SI_PousSurchgLiq getActionQ11() {
        return this.actionQ11;
    }

    public Q12_SI_PoidSurchgLiq getActionQ12() {
        return this.actionQ12;
    }

    public Q13_FA13_SI_PousHydroOuDyn getActionQ13() {
        return this.actionQ13;
    }

    public ELUFrottement getEluFrot() {
        return this.eluFrot;
    }

    public void setActionF(F_SI_PousTerres actionF) {
        this.actionF = actionF;
    }

    public void setActionG1(G1_SI_PoidPropre actionG1) {
        this.actionG1 = actionG1;
    }

    public void setActionG21G31(G21_G31_SI_PoidAtter actionG21G31) {
        this.actionG21G31 = actionG21G31;
    }

    public void setActionG22G32(G22_G32_SI_PousAtter actionG22G32) {
        this.actionG22G32 = actionG22G32;
    }

    public void setActionQ11(Q11_SI_PousSurchgLiq actionQ11) {
        this.actionQ11 = actionQ11;
    }

    public void setActionQ12(Q12_SI_PoidSurchgLiq actionQ12) {
        this.actionQ12 = actionQ12;
    }

    public void setActionQ13(Q13_FA13_SI_PousHydroOuDyn actionQ13) {
        this.actionQ13 = actionQ13;
    }

    public G33_SI_SousPressions getActionG33() {
        return this.actionG33;
    }

    public void setActionG33(G33_SI_SousPressions actionG33) {
        this.actionG33 = actionG33;
    }
}

