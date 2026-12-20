/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G21_G31_SI_PoidAtter
extends Action {
    private double longTalonG21 = 0.0;
    private double hautAttSect = 0.0;
    private double fruitAmont = 0.0;
    private double fruitAval = 0.0;

    public G21_G31_SI_PoidAtter() {
    }

    public G21_G31_SI_PoidAtter(PlanDeCoupe laC, CasDeCharge leCDC, double position) {
        super(laC, leCDC, position, 1);
        this.setCode(21);
        this.calculer();
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            if (this.laC.getTypeStructure() == 1) {
                this.fruitAmont = this.laC.getFruitAmont();
                this.fruitAval = this.laC.getFruitAval();
            }
            this.calculer(this.codeSection);
        }
    }

    public void calculer(int codeSection) {
        switch (codeSection) {
            case 0: {
                break;
            }
            case 1: {
                this.calculerDansTalon();
                break;
            }
            case 2: {
                break;
            }
        }
    }

    public void calculerDansTalon() {
        this.longTalonG21 = this.laC.getLongTalon() - this.position;
        this.hautAttSect = this.leCDC.getHautAtAmont() < this.laC.getEpaisSemelle() ? 0.0 : (this.fruitAmont * (this.leCDC.getHautAtAmont() - this.laC.getEpaisSemelle()) + this.position) * this.leCDC.getPenteAtAmont() + (this.leCDC.getHautAtAmont() - this.laC.getEpaisSemelle());
        double gamma = this.leCDC.getLeSol().getGamma();
        double gammaSat = this.leCDC.getLeSol().getGammaSat();
        double g21TriangSupAtt = Math.pow(this.longTalonG21, 2.0) * this.leCDC.getPenteAtAmont() / 2.0;
        double xG21TriangSupAtt = 2.0 * this.longTalonG21 / 3.0;
        double g21RectAtt = this.hautAttSect * this.longTalonG21;
        double xG21RectAtt = this.longTalonG21 / 2.0;
        double xG21PoiAtt = 0.0;
        if (g21TriangSupAtt + g21RectAtt != 0.0) {
            xG21PoiAtt = (xG21TriangSupAtt * g21TriangSupAtt + xG21RectAtt * g21RectAtt) / (g21TriangSupAtt + g21RectAtt);
        }
        double g21PoiAttTalHumide = 0.0;
        if (!this.leCDC.isDejaugeage()) {
            g21PoiAttTalHumide = (g21TriangSupAtt + g21RectAtt) * gamma;
        }
        double mG21PoiAttTalHumide = xG21PoiAtt * g21PoiAttTalHumide;
        double g31PoiAttTal = 0.0;
        if (this.leCDC.getSituation() != 0 && this.leCDC.isDejaugeage()) {
            g31PoiAttTal = (g21TriangSupAtt + g21RectAtt) * this.leCDC.getLeSol().getGammaSat();
        }
        double mG31PoiAttTal = g31PoiAttTal * xG21PoiAtt;
        double g21PoiAttTalSat = g21PoiAttTalHumide * gammaSat / gamma;
        double mG21PoiAttTalSat = mG21PoiAttTalHumide * gammaSat / gamma;
        this.setIntensiteVHumide(g31PoiAttTal + g21PoiAttTalHumide);
        this.setIntensiteVSature(g31PoiAttTal + g21PoiAttTalSat);
        this.setDistanceH(0.0);
        this.setMomentVHumide(mG31PoiAttTal + mG21PoiAttTalHumide);
        this.setMomentVSature(mG31PoiAttTal + mG21PoiAttTalSat);
        this.setIntensiteRHumide(g31PoiAttTal + g21PoiAttTalHumide);
        this.setIntensiteRSature(g31PoiAttTal + g21PoiAttTalSat);
        this.setIntensiteH(0.0);
        this.setMomentH(0.0);
        this.setDistanceV(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }
}

