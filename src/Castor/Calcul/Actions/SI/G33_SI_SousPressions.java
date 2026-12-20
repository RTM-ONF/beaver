/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G33_SI_SousPressions
extends Action {
    private double hautSection = 0.0;
    private double usousPressAmont = 0.0;
    private double usousPressAval = 0.0;

    public G33_SI_SousPressions() {
    }

    public G33_SI_SousPressions(PlanDeCoupe laC, CasDeCharge leCDC, double position, int codeSection) {
        super(laC, leCDC, position, codeSection);
        this.setCode(33);
        if (leCDC.isSousPressionDefinie()) {
            this.usousPressAmont = leCDC.getSousPression().getPressionAmont();
            this.usousPressAval = leCDC.getSousPression().getPressionAval();
            this.calculer();
        }
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC, this.codeSection);
        }
    }

    private void calculer(CoupeAutostablePoids laCoupe, int codeSection) {
        switch (codeSection) {
            case 0: {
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

    public void calculerDansTalon() {
        this.hautSection = this.laC.getLongTalon() - this.position;
        double g33TalStabi = 0.0;
        if (this.laC.getLongBaseSemelle() != 0.0) {
            g33TalStabi = this.hautSection * (this.usousPressAmont - (this.usousPressAmont - this.usousPressAval) * this.hautSection / (2.0 * this.laC.getLongBaseSemelle()));
        }
        double xg33TalStabi = 0.0;
        if (this.laC.getLongBaseSemelle() != 0.0 && g33TalStabi != 0.0) {
            xg33TalStabi = Math.pow(this.hautSection, 2.0) * (0.5 * (this.usousPressAmont - (this.usousPressAmont - this.usousPressAval) * this.hautSection / this.laC.getLongBaseSemelle()) + 0.3333333333333333 * (this.usousPressAmont - this.usousPressAval) * this.hautSection / this.laC.getLongBaseSemelle()) / g33TalStabi;
        }
        double mg33TalStabi = g33TalStabi * xg33TalStabi;
        this.setIntensiteV(g33TalStabi);
        this.setDistanceH(xg33TalStabi);
        this.setMomentV(mg33TalStabi);
        this.setIntensiteR(g33TalStabi);
        this.setIntensiteH(0.0);
        this.setMomentH(0.0);
        this.setDistanceV(0.0);
    }

    public void calculerDansBavolet() {
        this.hautSection = this.laC.getLongBavolet();
        double g33Bav = 0.0;
        if (this.laC.getLongBaseSemelle() != 0.0) {
            g33Bav = this.hautSection * (this.usousPressAval + (this.usousPressAmont - this.usousPressAval) * this.hautSection / (2.0 * this.laC.getLongBaseSemelle()));
        }
        double xg33Bav = 0.0;
        if (this.laC.getLongBaseSemelle() != 0.0 && g33Bav != 0.0) {
            xg33Bav = Math.pow(this.hautSection, 2.0) * (this.usousPressAval / 2.0 + 0.16666666666666666 * (this.usousPressAmont - this.usousPressAval) * this.hautSection / this.laC.getLongBaseSemelle()) / g33Bav;
        }
        double mg33Bav = xg33Bav * g33Bav;
        this.setIntensiteV(g33Bav);
        this.setDistanceH(xg33Bav);
        this.setMomentV(mg33Bav);
        this.setIntensiteR(g33Bav);
        this.setIntensiteH(0.0);
        this.setMomentH(0.0);
        this.setDistanceV(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

