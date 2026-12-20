/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class Q13_PousHydroOuDyn
extends Action {
    public double hautSurverse;
    public static double gammaEau = 10.0;
    public double typeSituation = 0.0;

    public Q13_PousHydroOuDyn(PlanDeCoupe laC, CasDeCharge leCDC) {
        super(laC, leCDC, null);
        this.setCode(13);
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
        double hautLiq = this.leCDC.getHautEcoul();
        double hautAtt = this.leCDC.getHautAtAmont();
        double coefChoc = this.leCDC.getCoeffChoc();
        double gammaLiq = this.leCDC.getPoidsVolEcoul();
        this.typeSituation = this.leCDC.getSituation();
        double longBaseSemelle = lC.getLongBaseSemelle();
        double epaisSemelle = lC.getEpaisSemelle();
        double fruitAmont = 0.0;
        double fruitAval = 0.0;
        if (lC.getTypeStructure() == 1) {
            fruitAmont = lC.getFruitAmont();
            fruitAval = lC.getFruitAval();
        }
        double longTalon = lC.getLongTalon();
        double hautTotale = lC.getHautTotale();
        double lambdaParem = Math.atan(fruitAmont);
        this.hautSurverse = hautAtt + hautLiq - hautTotale;
        double q13PousHydro = 0.0;
        double q13HPousHydro = 0.0;
        double q13VPousHydro = 0.0;
        double yq13 = 0.0;
        double xq13 = 0.0;
        double mq13VPousHydro = 0.0;
        double mq13HPousHydro = 0.0;
        double q13PousDynLiq = 0.0;
        double q13HPousDynLiq = 0.0;
        double q13VPousDynLiq = 0.0;
        double mq13VPousDynLiq = 0.0;
        double mq13HPousDynLiq = 0.0;
        double yprovQ13H = 0.0;
        if (hautLiq + this.hautSurverse != 0.0) {
            yprovQ13H = (hautLiq - this.hautSurverse) * (2.0 * this.hautSurverse + hautLiq) / (3.0 * (hautLiq + this.hautSurverse));
        }
        if (this.hautSurverse >= 0.0) {
            xq13 = longBaseSemelle - longTalon - (hautAtt - epaisSemelle) * fruitAmont - yprovQ13H * fruitAmont;
            yq13 = hautAtt + yprovQ13H;
        } else {
            xq13 = longBaseSemelle - lC.getEpaisBeche() - longTalon - (hautAtt - epaisSemelle) * fruitAmont - hautLiq * fruitAmont / 3.0;
            yq13 = hautAtt + hautLiq / 3.0;
        }
        if (this.typeSituation != 2.0 && this.leCDC.isTypeEcoulement()) {
            if (this.hautSurverse >= 0.0) {
                q13PousHydro = gammaLiq * (Math.pow(hautLiq, 2.0) - Math.pow(this.hautSurverse, 2.0)) / 2.0;
                q13HPousHydro = q13PousHydro * Math.cos(lambdaParem);
                q13VPousHydro = q13PousHydro * Math.sin(lambdaParem);
                mq13VPousHydro = xq13 * q13VPousHydro;
                mq13HPousHydro = yq13 * q13HPousHydro;
            } else {
                q13PousHydro = gammaLiq * Math.pow(hautLiq, 2.0) / 2.0;
                q13HPousHydro = q13PousHydro * Math.cos(lambdaParem);
                q13VPousHydro = q13PousHydro * Math.sin(lambdaParem);
                mq13VPousHydro = xq13 * q13VPousHydro;
                mq13HPousHydro = yq13 * q13HPousHydro;
            }
            this.setDistanceH(xq13);
            this.setDistanceV(yq13);
            this.setIntensiteH(q13HPousHydro);
            this.setIntensiteV(q13VPousHydro);
            this.setIntensiteR(q13PousHydro);
            this.setMomentV(mq13VPousHydro);
            this.setMomentH(mq13HPousHydro);
        } else {
            if (this.hautSurverse >= 0.0) {
                q13PousDynLiq = coefChoc / 2.0 * gammaEau * (Math.pow(hautLiq, 2.0) - Math.pow(this.hautSurverse, 2.0));
                q13HPousDynLiq = q13PousDynLiq * Math.cos(lambdaParem);
                q13VPousDynLiq = q13PousDynLiq * Math.sin(lambdaParem);
                mq13VPousDynLiq = xq13 * q13VPousDynLiq;
                mq13HPousDynLiq = yq13 * q13HPousDynLiq;
            } else {
                q13PousDynLiq = coefChoc / 2.0 * gammaEau * Math.pow(hautLiq, 2.0);
                q13HPousDynLiq = q13PousDynLiq * Math.cos(lambdaParem);
                q13VPousDynLiq = q13PousDynLiq * Math.sin(lambdaParem);
                mq13VPousDynLiq = xq13 * q13VPousDynLiq;
                mq13HPousDynLiq = yq13 * q13HPousDynLiq;
            }
            this.setDistanceH(xq13);
            this.setDistanceV(yq13);
            this.setIntensiteH(q13HPousDynLiq);
            this.setIntensiteV(q13VPousDynLiq);
            this.setIntensiteR(q13PousDynLiq);
            this.setMomentV(mq13VPousDynLiq);
            this.setMomentH(mq13HPousDynLiq);
        }
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

