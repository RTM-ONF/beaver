/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G32_PousAtterDejauge
extends Action {
    private double hautAtt;
    private double hautLiq;
    private double gammaLiq;
    private double gammaEau;

    public G32_PousAtterDejauge(PlanDeCoupe laC, CasDeCharge leCDC) {
        super(laC, leCDC, null);
        this.hautAtt = this.leCDC.getHautAtAmont();
        this.hautLiq = this.leCDC.getHautEcoul();
        this.gammaLiq = this.leCDC.getPoidsVolEcoul();
        this.gammaEau = 10.0;
        this.setCode(32);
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
        if (this.gammaEau * this.hautAtt * this.hautAtt == 0.0) {
            this.setIntensiteV(0.0);
            this.setDistanceH(longBaseSemelle);
            this.setMomentV(0.0);
            this.setIntensiteR(0.0);
            this.setIntensiteH(0.0);
            this.setMomentH(0.0);
            this.setDistanceV(0.0);
        } else {
            double g32PousterDejaug;
            double g32HPousterDejaug = g32PousterDejaug = this.gammaEau * this.hautAtt * this.hautAtt / 2.0 + this.hautLiq * this.gammaLiq * this.hautAtt;
            double g32VPousterDejaug = 0.0;
            double xg32PousterDejaug = longBaseSemelle;
            double yg32PousterDejaug = 0.0;
            if (g32PousterDejaug != 0.0) {
                yg32PousterDejaug = (this.hautAtt * this.hautAtt * this.hautAtt * this.gammaEau + 3.0 * this.hautAtt * this.hautAtt * this.gammaLiq * this.hautLiq) / (6.0 * g32PousterDejaug);
            }
            double mg32VPousterDejaug = 0.0;
            double mg32HPousterDejaug = yg32PousterDejaug * g32HPousterDejaug;
            this.setIntensiteV(g32VPousterDejaug);
            this.setDistanceH(xg32PousterDejaug);
            this.setMomentV(mg32VPousterDejaug);
            this.setIntensiteR(g32PousterDejaug);
            this.setIntensiteH(g32HPousterDejaug);
            this.setMomentH(mg32HPousterDejaug);
            this.setDistanceV(yg32PousterDejaug);
        }
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

