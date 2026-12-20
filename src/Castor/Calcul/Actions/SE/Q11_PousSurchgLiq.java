/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Actions.ChoixTheoriePous;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class Q11_PousSurchgLiq
extends Action {
    ChoixTheoriePous leChoixTheorie;

    public Q11_PousSurchgLiq(PlanDeCoupe laC, CasDeCharge leCDC, ChoixTheoriePous leChoixTheorie) {
        super(laC, leCDC, null);
        this.leChoixTheorie = leChoixTheorie;
        this.setCode(11);
        if (!(leCDC.getSituation() != 1 && leCDC.getSituation() != 2 || leCDC.isDejaugeage())) {
            this.calculer();
        }
    }

    public Q11_PousSurchgLiq(PlanDeCoupe laC, CasDeCharge leCDC, ChoixTheoriePous leChoixTheorie, boolean rankineSI) {
        super(laC, leCDC, null);
        this.leChoixTheorie = new ChoixTheoriePous(laC, leCDC, true);
        this.setCode(11);
        if (!(leCDC.getSituation() != 1 && leCDC.getSituation() != 2 || leCDC.isDejaugeage())) {
            this.calculer();
        }
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC);
        }
    }

    public void calculer(CoupeAutostablePoids lC) {
        String theorie = this.leChoixTheorie.getTheorie();
        double kaqHStabExt = this.leChoixTheorie.getKaqHStabExt();
        double lambdaParFictifGeom = this.leChoixTheorie.getLambdaParFictifGeom();
        double iangleAtt = this.leChoixTheorie.getAngleIAtt();
        double hautAtt = this.leCDC.getHautAtAmont();
        double deltaSolParement = this.leCDC.getLeSol().getDeltaSolParem() * Math.PI / 180.0;
        double gammaLiq = this.leCDC.getPoidsVolEcoul();
        double hautLiq = this.leCDC.getHautEcoul();
        double longBaseSemelle = lC.getLongBaseSemelle();
        double epaisSemelle = lC.getEpaisSemelle();
        double fruitAmont = 0.0;
        fruitAmont = lC.getTypeStructure() == 1 ? lC.getFruitAmont() : 0.0;
        double longTalon = lC.getLongTalon();
        double xq11PouSurchargLiq = 0.0;
        double yq11PouSurchargLiq = 0.0;
        double q11HPouSurchargLiq = 0.0;
        double q11VPouSurchargLiq = 0.0;
        double q11PouSurchargLiq = 0.0;
        double mq11VPouSurchargLiq = 0.0;
        double mq11HPouSurchargLiq = 0.0;
        if (theorie.equals("Rankine")) {
            double longAtt = longTalon + (hautAtt - epaisSemelle) * fruitAmont;
            double hparFictifRank = hautAtt + longAtt * Math.tan(iangleAtt);
            q11PouSurchargLiq = kaqHStabExt * gammaLiq * hautLiq * hparFictifRank;
            q11HPouSurchargLiq = q11PouSurchargLiq * Math.cos(iangleAtt);
            q11VPouSurchargLiq = q11PouSurchargLiq * Math.sin(iangleAtt);
            xq11PouSurchargLiq = longBaseSemelle;
            yq11PouSurchargLiq = hparFictifRank / 2.0;
            mq11VPouSurchargLiq = xq11PouSurchargLiq * q11VPouSurchargLiq;
            mq11HPouSurchargLiq = yq11PouSurchargLiq * q11HPouSurchargLiq;
        }
        if (theorie.equals("Coulomb")) {
            q11PouSurchargLiq = kaqHStabExt * gammaLiq * hautLiq * hautAtt;
            q11HPouSurchargLiq = q11PouSurchargLiq * Math.cos(lambdaParFictifGeom + deltaSolParement);
            q11VPouSurchargLiq = q11PouSurchargLiq * Math.sin(lambdaParFictifGeom + deltaSolParement);
            xq11PouSurchargLiq = longBaseSemelle - (hautAtt / 2.0 - epaisSemelle) * Math.tan(lambdaParFictifGeom);
            yq11PouSurchargLiq = hautAtt / 2.0;
            mq11VPouSurchargLiq = xq11PouSurchargLiq * q11VPouSurchargLiq;
            mq11HPouSurchargLiq = yq11PouSurchargLiq * q11HPouSurchargLiq;
        }
        this.setDistanceH(xq11PouSurchargLiq);
        this.setDistanceV(yq11PouSurchargLiq);
        this.setIntensiteH(q11HPouSurchargLiq);
        this.setIntensiteV(q11VPouSurchargLiq);
        this.setIntensiteR(q11PouSurchargLiq);
        this.setMomentV(mq11VPouSurchargLiq);
        this.setMomentH(mq11HPouSurchargLiq);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

