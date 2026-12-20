/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SI.ELSFrottement;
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

public class ELSReduction
extends EtatLimiteSI {
    private ELSFrottement elsFrot = new ELSFrottement();

    public ELSReduction() {
    }

    public ELSReduction(ELSFrottement elsFrot, OptionsDeCalcul options) {
        super(elsFrot.laCoupe, elsFrot.leCDC, options, elsFrot.codeSection, elsFrot.position);
        this.elsFrot = elsFrot;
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
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            F_SI_PousTerres actionF = new F_SI_PousTerres(this.laCoupe, this.leCDC, this.position);
            G1_SI_PoidPropre actionG1 = new G1_SI_PoidPropre(this.laCoupe, this.leCDC, this.position, 1);
            G21_G31_SI_PoidAtter actionG21G31 = new G21_G31_SI_PoidAtter(this.laCoupe, this.leCDC, this.position);
            G22_G32_SI_PousAtter actionG22G32 = new G22_G32_SI_PousAtter(this.laCoupe, this.leCDC, this.position, 1);
            G33_SI_SousPressions actionG33 = new G33_SI_SousPressions(this.laCoupe, this.leCDC, this.position, 1);
            Q11_SI_PousSurchgLiq actionQ11 = new Q11_SI_PousSurchgLiq(this.laCoupe, this.leCDC, this.position, 1);
            Q12_SI_PoidSurchgLiq actionQ12 = new Q12_SI_PoidSurchgLiq(this.laCoupe, this.leCDC, this.position, 1);
            this.effortNormalHumide = actionG22G32.getIntensiteVHumide() + actionQ11.getIntensiteV() - this.elsFrot.getForceHumide();
            this.excentriciteHumide = (-actionG22G32.getIntensiteVHumide() * actionG22G32.getDistanceV() - this.elsFrot.laCoupe.getEpaisSemelle() / 2.0 * this.elsFrot.getForceHumide()) / (actionG22G32.getIntensiteVHumide() + actionQ11.getIntensiteV() + this.elsFrot.getForceHumide());
            this.effortTranchantHumide = actionG1.getIntensiteV() + actionG21G31.getIntensiteVHumide() - actionG33.getIntensiteV() + actionF.getIntensiteV() + actionQ12.getIntensiteV() - this.elsFrot.getResultanteHumide();
            this.momentEffortHumide = -(actionG1.getMomentV() + actionG21G31.getMomentVHumide() + actionF.getMomentV() + actionQ12.getMomentV()) + actionG22G32.getMomentVHumide() + this.elsFrot.getMomentResultanteHumide() + this.elsFrot.getMomentForceHumide() + actionG33.getMomentV();
            if (this.options.getTypeCalculSE() != 202) {
                this.effortNormalSature = actionG22G32.getIntensiteVSature() + actionQ11.getIntensiteV() - this.elsFrot.getForceSature();
                this.excentriciteSature = (-actionG22G32.getIntensiteVSature() * actionG22G32.getDistanceV() - this.elsFrot.laCoupe.getEpaisSemelle() / 2.0 * this.elsFrot.getForceSature()) / (actionG22G32.getIntensiteVSature() + actionQ11.getIntensiteV() + this.elsFrot.getForceSature());
                this.effortTranchantSature = actionG1.getIntensiteV() + actionG21G31.getIntensiteVSature() - actionG33.getIntensiteV() + actionF.getIntensiteV() + actionQ12.getIntensiteV() - this.elsFrot.getResultanteSature();
                this.momentEffortSature = -(actionG1.getMomentV() + actionG21G31.getMomentVSature() + actionF.getMomentV() + actionQ12.getMomentV()) + actionG22G32.getMomentVSature() + this.elsFrot.getMomentResultanteSature() + this.elsFrot.getMomentForceSature() + actionG33.getMomentV();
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
    }

    public void calculerForceBavolet() {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            G1_SI_PoidPropre actionG1 = new G1_SI_PoidPropre(this.laCoupe, this.leCDC, this.position, 2);
            G33_SI_SousPressions actionG33 = new G33_SI_SousPressions(this.laCoupe, this.leCDC, this.position, 2);
            this.excentricite = -this.elsFrot.laCoupe.getEpaisSemelle() / 2.0;
            this.effortNormalHumide = this.elsFrot.getForceHumide();
            this.effortTranchantHumide = -actionG1.getIntensiteV() + this.elsFrot.getResultanteHumide() + actionG33.getIntensiteV();
            this.momentEffortHumide = actionG1.getMomentV() - this.elsFrot.getMomentResultanteHumide() - actionG33.getMomentV() + this.elsFrot.getMomentForceHumide();
            if (this.options.getTypeCalculSE() != 202) {
                this.effortNormalSature = this.elsFrot.getForceSature();
                this.effortTranchantSature = -actionG1.getIntensiteV() + this.elsFrot.getResultanteSature() + actionG33.getIntensiteV();
                this.momentEffortSature = actionG1.getMomentV() - this.elsFrot.getMomentResultanteSature() - actionG33.getMomentV() + this.elsFrot.getMomentForceSature();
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
        }
    }

    public void calculerForceVoile() {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            G1_SI_PoidPropre actionG1 = new G1_SI_PoidPropre(this.laCoupe, this.leCDC, this.position, 0);
            G22_G32_SI_PousAtter actionG22G32 = new G22_G32_SI_PousAtter(this.laCoupe, this.leCDC, this.position, 0);
            Q11_SI_PousSurchgLiq actionQ11 = new Q11_SI_PousSurchgLiq(this.laCoupe, this.leCDC, this.position, 0);
            Q13_FA13_SI_PousHydroOuDyn actionQ13 = new Q13_FA13_SI_PousHydroOuDyn(this.laCoupe, this.leCDC, this.position);
            this.effortNormal = actionG1.getIntensiteV();
            this.excentricite = actionG1.getDistanceH();
            this.effortTranchantHumide = -(actionG22G32.getIntensiteVHumide() + actionQ11.getIntensiteV() + actionQ13.getIntensiteV());
            this.momentEffortHumide = actionG22G32.getMomentVHumide() + actionQ11.getMomentV() + actionQ13.getMomentV() - actionG1.getMomentV();
            if (this.options.getTypeCalculSE() != 202) {
                this.effortTranchantSature = -(actionG22G32.getIntensiteVSature() + actionQ11.getIntensiteV() + actionQ13.getIntensiteV());
                this.momentEffortSature = actionG22G32.getMomentVSature() + actionQ11.getMomentV() + actionQ13.getMomentV() - actionG1.getMomentV();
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
        }
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        super.miseAJourResDetaille(leResDetaille);
        leResDetaille.put("ELSReduction", this);
    }

    public ELSFrottement getElsFrot() {
        return this.elsFrot;
    }
}

