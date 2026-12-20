/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Actions.ChoixTheoriePous;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.Vector;

public class G21_PoidAtter
extends Action {
    ChoixTheoriePous leChoixTheorie;

    public G21_PoidAtter(PlanDeCoupe laC, CasDeCharge leCDC, ChoixTheoriePous leChoixTheorie) {
        super(laC, leCDC, null);
        this.leChoixTheorie = leChoixTheorie;
        this.setCode(21);
        if (leCDC.getSituation() != 3 && !leCDC.isDejaugeage()) {
            this.calculer();
        }
    }

    public G21_PoidAtter(PlanDeCoupe laC, CasDeCharge leCDC, ChoixTheoriePous leChoixTheorie, boolean rankineSI) {
        super(laC, leCDC, null);
        this.leChoixTheorie = new ChoixTheoriePous(laC, leCDC, rankineSI);
        this.setCode(21);
        if (leCDC.getSituation() != 3 && !leCDC.isDejaugeage()) {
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
        double penteAtt = this.leCDC.getPenteAtAmont();
        double gamma = this.leCDC.getLeSol().getGamma();
        double gammaSat = this.leCDC.getLeSol().getGammaSat();
        double lbaseSemelle = lC.getLongBaseSemelle();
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
        String theorie = this.leChoixTheorie.getTheorie();
        double iangleAtt = this.leChoixTheorie.getAngleIAtt();
        double volumeTriangleAvalAtt = 0.0;
        double lbaseTriangleAvalAtt = 0.0;
        double volumeTotalAtt = 0.0;
        double g21PoiAttHumide = 0.0;
        double g21PoiAttSat = 0.0;
        double xg21PoiAtt = 0.0;
        double mg21PoiAttHumide = 0.0;
        double mg21PoiAttSature = 0.0;
        if (!(hautAtt - epaisSemelle <= 0.0)) {
            if (theorie.equals("Rankine")) {
                double longAtt = longTalon + (hautAtt - epaisSemelle) * fruitAmont;
                double volumeRectangCenAtt = longTalon * (hautAtt - epaisSemelle);
                double lbaseRectangCenAtt = longTalon;
                double xg21RectangCenAtt = lbaseSemelle - lbaseRectangCenAtt / 2.0;
                volumeTriangleAvalAtt = (hautAtt - epaisSemelle) * (hautAtt - epaisSemelle) * fruitAmont / 2.0;
                lbaseTriangleAvalAtt = (hautAtt - epaisSemelle) * fruitAmont;
                double xg21TriangleAvalAtt = lbaseSemelle - longTalon - lbaseTriangleAvalAtt / 3.0;
                double volumeTriangleSupAtt = longAtt * longAtt * penteAtt / 2.0;
                double lbaseTriangleSupAtt = longAtt;
                double xg21TriangleSupAtt = lbaseSemelle - lbaseTriangleSupAtt / 3.0;
                volumeTotalAtt = volumeTriangleAvalAtt + volumeRectangCenAtt + volumeTriangleSupAtt;
                g21PoiAttHumide = volumeTotalAtt * gamma;
                xg21PoiAtt = volumeTotalAtt != 0.0 ? (xg21TriangleAvalAtt * volumeTriangleAvalAtt + xg21RectangCenAtt * volumeRectangCenAtt + xg21TriangleSupAtt * volumeTriangleSupAtt) / volumeTotalAtt : 0.0;
                mg21PoiAttHumide = xg21PoiAtt * g21PoiAttHumide;
            } else if (theorie.equals("Coulomb")) {
                volumeTriangleAvalAtt = longTalon * ((hautAtt - epaisSemelle) / 2.0);
                lbaseTriangleAvalAtt = longTalon;
                double lambdaParFictifGeom = Math.atan(fruitAmont + longTalon / (hautAtt - epaisSemelle));
                double xg21TriangleAvalAtt = lbaseSemelle - ((hautAtt - epaisSemelle) * Math.tan(lambdaParFictifGeom) + longTalon) / 3.0;
                volumeTotalAtt = volumeTriangleAvalAtt;
                g21PoiAttHumide = volumeTotalAtt * gamma;
                xg21PoiAtt = xg21TriangleAvalAtt;
                mg21PoiAttHumide = xg21PoiAtt * g21PoiAttHumide;
            }
            if (gamma != 0.0) {
                g21PoiAttSat = g21PoiAttHumide * gammaSat / gamma;
                mg21PoiAttSature = mg21PoiAttHumide * gammaSat / gamma;
            } else {
                g21PoiAttSat = 0.0;
                mg21PoiAttSature = 0.0;
            }
            this.setIntensiteVHumide(g21PoiAttHumide);
            this.setIntensiteVSature(g21PoiAttSat);
            this.setDistanceH(xg21PoiAtt);
            this.setMomentVHumide(mg21PoiAttHumide);
            this.setMomentVSature(mg21PoiAttSature);
            this.setIntensiteRHumide(g21PoiAttHumide);
            this.setIntensiteRSature(g21PoiAttSat);
            this.setIntensiteHHumide(0.0);
            this.setIntensiteHSature(0.0);
            this.setMomentHHumide(0.0);
            this.setMomentHSature(0.0);
            this.setDistanceV(0.0);
        }
    }

    public void miseAJourRes(Vector leResDetaille) {
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getIntensiteVHumide())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getIntensiteVSature())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getDistanceH())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getMomentVHumide())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getMomentVSature())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getIntensiteRHumide())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getIntensiteRSature())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getIntensiteHHumide())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getIntensiteHSature())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getMomentHHumide())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getMomentHSature())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.getDistanceV())));
    }
}

