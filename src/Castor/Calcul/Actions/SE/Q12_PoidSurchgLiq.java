/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class Q12_PoidSurchgLiq
extends Action {
    public Q12_PoidSurchgLiq(PlanDeCoupe laC, CasDeCharge leCDC) {
        super(laC, leCDC, null);
        this.setCode(12);
        if (leCDC.getSituation() != 0) {
            this.calculer();
        }
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC);
        }
    }

    public void calculer(CoupeAutostablePoids lC) {
        double hautAtt = this.leCDC.getHautAtAmont();
        double hautLiq = this.leCDC.getHautEcoul();
        double gammaLiq = this.leCDC.getPoidsVolEcoul();
        double longBaseSemelle = lC.getLongBaseSemelle();
        double epaisSemelle = lC.getEpaisSemelle();
        double fruitAmont = 0.0;
        double fruitAval = 0.0;
        if (lC.getTypeStructure() == 1) {
            fruitAmont = lC.getFruitAmont();
            fruitAval = lC.getFruitAval();
        } else {
            fruitAmont = 0.0;
            fruitAval = 0.0;
        }
        double longTalon = lC.getLongTalon();
        double longAtt = longTalon + (hautAtt - epaisSemelle) * fruitAmont;
        double volumeTotaLiq = longAtt * hautLiq;
        double q12PoiLiq = volumeTotaLiq * gammaLiq;
        double xq12PoiLiq = longBaseSemelle - longAtt / 2.0;
        double mq12PoiLiq = xq12PoiLiq * q12PoiLiq;
        this.setDistanceH(xq12PoiLiq);
        this.setDistanceV(0.0);
        this.setIntensiteH(0.0);
        this.setIntensiteV(q12PoiLiq);
        this.setIntensiteR(q12PoiLiq);
        this.setMomentV(mq12PoiLiq);
        this.setMomentH(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

