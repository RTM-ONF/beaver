/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G1_SI_PoidPropre
extends Action {
    private double hautSection = 0.0;
    private double fruitAmont = 0.0;
    private double fruitAval = 0.0;

    public G1_SI_PoidPropre() {
    }

    public G1_SI_PoidPropre(PlanDeCoupe laC, CasDeCharge leCDC, double position, int codeSection) {
        super(laC, leCDC, position, codeSection);
        this.setCode(1);
        this.calculer();
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            if (this.laC.getTypeStructure() == 1) {
                this.fruitAmont = this.laC.getFruitAmont();
                this.fruitAval = this.laC.getFruitAval();
            }
            this.calculer((CoupeAutostablePoids)this.laC, this.codeSection);
        }
    }

    private void calculer(CoupeAutostablePoids laCoupe, int codeSection) {
        switch (codeSection) {
            case 0: {
                this.calculerDansVoile();
                break;
            }
            case 1: {
                this.calculerDansTalon();
                break;
            }
            case 2: {
                this.calculerDansBavolet();
                break;
            }
        }
    }

    public void calculerDansVoile() {
        this.hautSection = this.laC.getHautTotale() - this.laC.getEpaisSemelle() - this.position;
        double g1Voilei = this.hautSection * (this.laC.getEpaisVoile() + this.hautSection * (this.fruitAmont + this.fruitAval) / 2.0) * this.laC.getLeBeton().getPoidsVolumique();
        double xG1Voilei = 0.0;
        if ((this.fruitAmont != 0.0 || this.fruitAval != 0.0) && this.hautSection != 0.0) {
            xG1Voilei = Math.abs((Math.pow(this.hautSection, 3.0) * (Math.pow(this.fruitAmont, 2.0) - Math.pow(this.fruitAval, 2.0)) + 3.0 * Math.pow(this.hautSection, 2.0) * this.laC.getEpaisVoile() * (this.fruitAmont - this.fruitAval)) / (6.0 * Math.pow(this.hautSection, 2.0) * (this.fruitAmont + this.fruitAval) + 12.0 * this.hautSection * this.laC.getEpaisVoile()));
        }
        double mG1Voilei = g1Voilei * xG1Voilei;
        this.setIntensiteV(g1Voilei);
        this.setDistanceH(xG1Voilei);
        this.setMomentV(mG1Voilei);
        this.setIntensiteR(g1Voilei);
        this.setIntensiteH(0.0);
        this.setMomentH(0.0);
        this.setDistanceV(xG1Voilei);
    }

    public void calculerDansTalon() {
        this.hautSection = this.laC.getLongTalon() - this.position;
        double g1TalStabi = this.hautSection * this.laC.getEpaisSemelle() * this.laC.getLeBeton().getPoidsVolumique();
        double xG1TalStabi = this.hautSection / 2.0;
        double mG1TalStabi = g1TalStabi * xG1TalStabi;
        this.setIntensiteV(g1TalStabi);
        this.setDistanceH(xG1TalStabi);
        this.setMomentV(mG1TalStabi);
        this.setIntensiteR(g1TalStabi);
        this.setIntensiteH(0.0);
        this.setMomentH(0.0);
        this.setDistanceV(0.0);
    }

    public void calculerDansBavolet() {
        this.hautSection = this.laC.getLongBavolet();
        double g1Bav = this.hautSection * this.laC.getEpaisSemelle() * this.laC.getLeBeton().getPoidsVolumique();
        double xG1Bav = this.hautSection / 2.0;
        double mG1Bav = xG1Bav * g1Bav;
        this.setIntensiteV(g1Bav);
        this.setDistanceH(xG1Bav);
        this.setMomentV(mG1Bav);
        this.setIntensiteR(g1Bav);
        this.setIntensiteH(0.0);
        this.setMomentH(0.0);
        this.setDistanceV(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

