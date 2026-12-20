/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G31_PoidAtterDejauge
extends Action {
    private double hautAtt;
    private double penteAttAmont;
    private double gammaSolSat;

    public G31_PoidAtterDejauge(PlanDeCoupe laC, CasDeCharge leCDC) {
        super(laC, leCDC, null);
        this.hautAtt = this.leCDC.getHautAtAmont();
        this.penteAttAmont = this.leCDC.getPenteAtAmont();
        this.gammaSolSat = this.leCDC.getLeSol().getGammaSat();
        this.setCode(31);
        if ((leCDC.getSituation() == 1 || leCDC.getSituation() == 2) && leCDC.isDejaugeage()) {
            this.calculer();
        }
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC);
        }
    }

    public void calculer(CoupeAutostablePoids lC) {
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
        double longAtt = longTalon + (this.hautAtt - epaisSemelle) * fruitAmont;
        if (!(this.hautAtt - epaisSemelle <= 0.0)) {
            double volumeRectangcenAtt = longTalon * (this.hautAtt - epaisSemelle);
            double lbaseRectangcenAtt = longTalon;
            double xg31RectangcenAtt = longBaseSemelle - lbaseRectangcenAtt / 2.0;
            double volumeTriangleavalAtt = (this.hautAtt - epaisSemelle) * (this.hautAtt - epaisSemelle) * fruitAmont / 2.0;
            double lbaseTriangleavalAtt = (this.hautAtt - epaisSemelle) * fruitAmont;
            double xg31TriangleavalAtt = longBaseSemelle - longTalon - lbaseTriangleavalAtt / 3.0;
            double volumeTrianglesupAtt = longAtt * (longAtt * this.penteAttAmont) / 2.0;
            double lbaseTrianglesupAtt = longAtt;
            double xg31TrianglesupAtt = longBaseSemelle - lbaseTrianglesupAtt / 3.0;
            double volumeTotalAtt = volumeTriangleavalAtt + volumeRectangcenAtt + volumeTrianglesupAtt;
            double g31PoiattSat = volumeTotalAtt * this.gammaSolSat;
            double xg31PoiattSat = 0.0;
            if (volumeTotalAtt != 0.0) {
                xg31PoiattSat = (xg31TriangleavalAtt * volumeTriangleavalAtt + xg31RectangcenAtt * volumeRectangcenAtt + xg31TrianglesupAtt * volumeTrianglesupAtt) / volumeTotalAtt;
            }
            double mg31PoiattSat = xg31PoiattSat * g31PoiattSat;
            this.setIntensiteV(g31PoiattSat);
            this.setDistanceH(xg31PoiattSat);
            this.setMomentV(mg31PoiattSat);
            this.setIntensiteR(g31PoiattSat);
            this.setIntensiteH(0.0);
            this.setMomentH(0.0);
            this.setDistanceV(0.0);
        }
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

