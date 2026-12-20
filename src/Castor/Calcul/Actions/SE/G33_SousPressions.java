/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G33_SousPressions
extends Action {
    private double g33SousPress = 0.0;
    private double xg33SousPress = 0.0;
    private double mg33SousPress = 0.0;

    public G33_SousPressions(PlanDeCoupe laC, CasDeCharge leCDC) {
        super(laC, leCDC, null);
        this.setCode(33);
        if (leCDC.isSousPressionDefinie() && (leCDC.getSituation() != 3 || leCDC.isTypeEcoulement())) {
            this.calculer();
        }
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC);
        }
    }

    public void calculer(CoupeAutostablePoids lC) {
        double gammaEau = 10.0;
        double usousPressAmont = this.leCDC.getSousPression().getPressionAmont();
        double usousPressAval = this.leCDC.getSousPression().getPressionAval();
        double longBaseSemelle = lC.getLongBaseSemelle();
        this.g33SousPress = (usousPressAmont + usousPressAval) / 2.0 * longBaseSemelle;
        this.xg33SousPress = usousPressAmont + usousPressAval == 0.0 ? 0.0 : longBaseSemelle / 3.0 * (2.0 * usousPressAmont + usousPressAval) / (usousPressAmont + usousPressAval);
        this.mg33SousPress = this.xg33SousPress * this.g33SousPress;
        this.setDistanceH(this.xg33SousPress);
        this.setDistanceV(0.0);
        this.setIntensiteH(0.0);
        this.setIntensiteV(this.g33SousPress);
        this.setIntensiteR(this.g33SousPress);
        this.setMomentV(0.0);
        this.setMomentH(this.mg33SousPress);
    }

    public double getg33SousPress() {
        return this.g33SousPress;
    }

    public double getXg33SousPress() {
        return this.xg33SousPress;
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

