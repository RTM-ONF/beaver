/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.Beton;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G1_PoidPropre
extends Action {
    private double volumeTotal;
    private double g1;

    public G1_PoidPropre(PlanDeCoupe laC, OptionsDeCalcul options) {
        super(laC, options);
        this.setCode(1);
        this.calculer();
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC);
        }
    }

    public void calculer(CoupeAutostablePoids lC) {
        double poidsPropreG1;
        double xg1ProvBeche;
        double volumeBeche;
        double epaisBeche = lC.getEpaisBeche();
        double epaisCuvette = lC.getEpaisCuvette();
        double epaisSemelle = lC.getEpaisSemelle();
        double epaisVoile = lC.getEpaisVoile();
        double fruitAmont = 0.0;
        double fruitAval = 0.0;
        if (lC.getTypeStructure() == 1) {
            fruitAmont = lC.getFruitAmont();
            fruitAval = lC.getFruitAval();
        } else {
            fruitAmont = 0.0;
            fruitAval = 0.0;
        }
        double hautBeche = lC.getHautBeche();
        double hautTotale = lC.getHautTotale();
        double longBavolet = lC.getLongBavolet();
        double longCuvette = lC.getLongCuvette();
        double longTalon = lC.getLongTalon();
        boolean typeCuvette = lC.getTypeCuvette();
        Beton leBeton = lC.getLeBeton();
        double volumeTriangleAmont = Math.pow(hautTotale - epaisSemelle, 2.0) * fruitAmont / 2.0;
        double lbaseTriangleAmont = (hautTotale - epaisSemelle) * fruitAmont;
        double xg1ProvTriangleAmont = lbaseTriangleAmont / 3.0;
        double volumeRectangCen = (hautTotale - epaisSemelle) * epaisVoile;
        double longBaseRectangCen = epaisVoile;
        double xg1ProvRectangCen = longBaseRectangCen / 2.0;
        double volumeTriangleAval = Math.pow(hautTotale - epaisSemelle, 2.0) * fruitAval / 2.0;
        double longBaseTriangleAval = (hautTotale - epaisSemelle) * fruitAval;
        double xg1ProvTriangleAval = longBaseTriangleAval * 2.0 / 3.0;
        double longBaseSemelle = longBavolet + longBaseTriangleAval + longBaseRectangCen + lbaseTriangleAmont + longTalon;
        double volumeSemelle = longBaseSemelle * epaisSemelle;
        double xg1ProvSemelle = longBaseSemelle / 2.0;
        if (epaisBeche != 0.0) {
            volumeBeche = epaisBeche * hautBeche;
            double longBaseBeche = epaisBeche;
            xg1ProvBeche = longBaseBeche / 2.0;
        } else {
            volumeBeche = 0.0;
            double longBaseBeche = 0.0;
            xg1ProvBeche = 0.0;
        }
        double volumeAvanceeCuvette = 0.0;
        double xg1AvanceeCuvette = 0.0;
        if (epaisCuvette != 0.0) {
            double lSurplombCuv = (longCuvette - epaisCuvette * fruitAval) / (1.0 + fruitAval);
            double hsurplombCuv = !typeCuvette ? 0.0 : lSurplombCuv;
            double volumeTriangleAmontCuv = Math.pow(epaisCuvette + hsurplombCuv, 2.0) * (fruitAval / 2.0);
            double lbaseTriangleAmontCuv = (epaisCuvette + hsurplombCuv) * fruitAval;
            double xg1ProvTriangleAmontCuv = lSurplombCuv + lbaseTriangleAmontCuv / 3.0;
            double volumeRectangAvalCuv = (epaisCuvette + hsurplombCuv) * lSurplombCuv;
            double lbaseRectangAvalCuv = lSurplombCuv;
            double xg1ProvRectangAvalCuv = lbaseRectangAvalCuv / 2.0;
            double volumeTriangleInfCuv = 0.0;
            double lbaseTriangleInfCuv = 0.0;
            double xg1ProvTriangleInfCuv = 0.0;
            if (typeCuvette) {
                volumeTriangleInfCuv = hsurplombCuv * lSurplombCuv / 2.0;
                lbaseTriangleInfCuv = lSurplombCuv;
                xg1ProvTriangleInfCuv = lbaseTriangleInfCuv / 3.0;
            }
            xg1AvanceeCuvette = (volumeAvanceeCuvette = volumeTriangleAmontCuv + volumeRectangAvalCuv + volumeTriangleInfCuv) != 0.0 ? longBavolet + longBaseTriangleAval - longCuvette + (xg1ProvTriangleAmontCuv * volumeTriangleAmontCuv + xg1ProvRectangAvalCuv * volumeRectangAvalCuv + xg1ProvTriangleInfCuv * volumeTriangleInfCuv) / volumeAvanceeCuvette : 0.0;
        }
        this.volumeTotal = volumeTriangleAmont + volumeRectangCen + volumeTriangleAval + volumeSemelle + volumeAvanceeCuvette + volumeBeche;
        this.g1 = poidsPropreG1 = this.volumeTotal * leBeton.getPoidsVolumique();
        double xg1TriangleAval = longBavolet + xg1ProvTriangleAval;
        double xg1RectangCen = longBavolet + longBaseTriangleAval + xg1ProvRectangCen;
        double xg1TriangleAmont = longBavolet + longBaseTriangleAval + longBaseRectangCen + xg1ProvTriangleAmont;
        double xg1Beche = longBaseSemelle - xg1ProvBeche;
        double xg1Semelle = xg1ProvSemelle;
        double xg1 = 0.0;
        if (this.volumeTotal != 0.0) {
            xg1 = (xg1Semelle * volumeSemelle + xg1TriangleAval * volumeTriangleAval + xg1RectangCen * volumeRectangCen + xg1TriangleAmont * volumeTriangleAmont + xg1Beche * volumeBeche + xg1AvanceeCuvette * volumeAvanceeCuvette) / this.volumeTotal;
        }
        double mg1 = xg1 * poidsPropreG1;
        this.setIntensiteV(poidsPropreG1);
        this.setDistanceH(xg1);
        this.setMomentV(mg1);
        this.setIntensiteR(poidsPropreG1);
        this.setIntensiteH(0.0);
        this.setMomentH(0.0);
        this.setDistanceV(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }

    public double getG1_PoidPropre() {
        return this.g1;
    }
}

