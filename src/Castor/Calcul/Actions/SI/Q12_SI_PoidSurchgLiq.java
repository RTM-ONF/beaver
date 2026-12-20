/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class Q12_SI_PoidSurchgLiq
extends Action {
    private double longTalonQ12 = 0.0;

    public Q12_SI_PoidSurchgLiq() {
    }

    public Q12_SI_PoidSurchgLiq(PlanDeCoupe laC, CasDeCharge leCDC, double position, int codeSection) {
        super(laC, leCDC, position, 1);
        this.setCode(12);
        this.calculer();
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC, this.codeSection);
        }
    }

    public void calculer(CoupeAutostablePoids lC, int codeSection) {
        switch (codeSection) {
            case 0: {
                break;
            }
            case 1: {
                this.calculerDansTalon(lC);
                break;
            }
            case 2: {
                break;
            }
        }
    }

    public void calculerDansTalon(CoupeAutostablePoids lC) {
        this.longTalonQ12 = lC.getLongTalon() - this.position;
        double xQ12TalStabi = this.longTalonQ12 / 2.0;
        double q12TalStabi = 0.0;
        q12TalStabi = this.longTalonQ12 * this.leCDC.getPoidsVolEcoul() * this.leCDC.getHautEcoul();
        double mQ12TalStabi = xQ12TalStabi * q12TalStabi;
        this.setDistanceH(xQ12TalStabi);
        this.setDistanceV(0.0);
        this.setIntensiteH(0.0);
        this.setIntensiteV(q12TalStabi);
        this.setIntensiteR(q12TalStabi);
        this.setMomentV(mQ12TalStabi);
        this.setMomentH(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

