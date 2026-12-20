/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Actions.ChoixTheoriePous;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.Vector;

public class G22_PousAtter
extends Action {
    ChoixTheoriePous leChoixTheorie;
    private double hparFictifRank = 0.0;

    public G22_PousAtter(PlanDeCoupe laC, CasDeCharge leCDC, ChoixTheoriePous leChoixTheorie, OptionsDeCalcul options) {
        super(laC, leCDC, options);
        this.leChoixTheorie = leChoixTheorie;
        this.setCode(22);
        if (leCDC.getSituation() != 3 && !leCDC.isDejaugeage()) {
            this.calculer();
        }
    }

    public G22_PousAtter(PlanDeCoupe laC, CasDeCharge leCDC, ChoixTheoriePous leChoixTheorie, OptionsDeCalcul options, boolean rankineSI) {
        super(laC, leCDC, options);
        this.leChoixTheorie = new ChoixTheoriePous(laC, leCDC, true);
        this.setCode(22);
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
        double deltaSolParement = this.leCDC.getLeSol().getDeltaSolParem() * Math.PI / 180.0;
        double gamma = this.leCDC.getLeSol().getGamma();
        double gammaSat = this.leCDC.getLeSol().getGammaSat();
        String theorie = this.leChoixTheorie.getTheorie();
        double iangleAtt = this.leChoixTheorie.getAngleIAtt();
        double angleGamma = this.leChoixTheorie.getAngleGamma();
        double tetaLigneGlisRank = this.leChoixTheorie.getTetaLigneGlisRank();
        double lambdaParFictifGeom = this.leChoixTheorie.getLambdaParFictifGeom();
        double kahStabExt = this.leChoixTheorie.getKahStabExt();
        double longBaseSemelle = lC.getLongBaseSemelle();
        double epaisSemelle = lC.getEpaisSemelle();
        double fruitAmont = 0.0;
        fruitAmont = lC.getTypeStructure() == 1 ? lC.getFruitAmont() : 0.0;
        double longTalon = lC.getLongTalon();
        double g22PousTerHumide = 0.0;
        double g22PousTerSature = 0.0;
        double g22HPousTerHumide = 0.0;
        double g22VPousTerHumide = 0.0;
        double g22HPousTerSature = 0.0;
        double g22VPousTerSature = 0.0;
        double xg22PousTer = 0.0;
        double yg22PousTer = 0.0;
        double mg22VPousTerHumide = 0.0;
        double mg22HPousTerHumide = 0.0;
        double mg22VPousTerSature = 0.0;
        double mg22HPousTerSature = 0.0;
        if (!(hautAtt - epaisSemelle <= 0.0)) {
            if (theorie.equals("Coulomb")) {
                this.hparFictifRank = hautAtt;
                g22PousTerHumide = kahStabExt * gamma * hautAtt * hautAtt / 2.0;
                g22HPousTerHumide = g22PousTerHumide * Math.cos(lambdaParFictifGeom + deltaSolParement);
                g22VPousTerHumide = g22PousTerHumide * Math.sin(lambdaParFictifGeom + deltaSolParement);
                xg22PousTer = longBaseSemelle - (hautAtt / 3.0 - epaisSemelle) * Math.tan(lambdaParFictifGeom);
                yg22PousTer = hautAtt / 3.0;
                mg22VPousTerHumide = xg22PousTer * g22VPousTerHumide;
                mg22HPousTerHumide = yg22PousTer * g22HPousTerHumide;
                if (gamma != 0.0) {
                    g22PousTerSature = g22PousTerHumide * gammaSat / gamma;
                    g22HPousTerSature = g22HPousTerHumide * gammaSat / gamma;
                    g22VPousTerSature = g22VPousTerHumide * gammaSat / gamma;
                    mg22VPousTerSature = mg22VPousTerHumide * gammaSat / gamma;
                    mg22HPousTerSature = mg22HPousTerHumide * gammaSat / gamma;
                }
            } else if (theorie.equals("Rankine")) {
                double longAtt = longTalon + (hautAtt - epaisSemelle) * fruitAmont;
                this.hparFictifRank = hautAtt + longAtt * Math.tan(iangleAtt);
                g22PousTerHumide = kahStabExt / 2.0 * gamma * this.hparFictifRank * this.hparFictifRank;
                g22HPousTerHumide = g22PousTerHumide * Math.cos(iangleAtt);
                g22VPousTerHumide = g22PousTerHumide * Math.sin(iangleAtt);
                xg22PousTer = longBaseSemelle;
                yg22PousTer = this.hparFictifRank / 3.0;
                mg22VPousTerHumide = xg22PousTer * g22VPousTerHumide;
                mg22HPousTerHumide = yg22PousTer * g22HPousTerHumide;
                if (gamma != 0.0) {
                    g22PousTerSature = g22PousTerHumide * gammaSat / gamma;
                    g22HPousTerSature = g22HPousTerHumide * gammaSat / gamma;
                    g22VPousTerSature = g22VPousTerHumide * gammaSat / gamma;
                    mg22VPousTerSature = mg22VPousTerHumide * gammaSat / gamma;
                    mg22HPousTerSature = mg22HPousTerHumide * gammaSat / gamma;
                }
            }
            this.setIntensiteVHumide(g22VPousTerHumide);
            this.setIntensiteVSature(g22VPousTerSature);
            this.setDistanceH(xg22PousTer);
            this.setMomentVHumide(mg22VPousTerHumide);
            this.setMomentVSature(mg22VPousTerSature);
            this.setIntensiteRHumide(g22PousTerHumide);
            this.setIntensiteRSature(g22PousTerSature);
            this.setIntensiteHHumide(g22HPousTerHumide);
            this.setIntensiteHSature(g22HPousTerSature);
            this.setMomentHHumide(mg22HPousTerHumide);
            this.setMomentHSature(mg22HPousTerSature);
            this.setDistanceV(yg22PousTer);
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
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.leChoixTheorie.getKaqHStabExt())));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.leChoixTheorie.getLambdaParFictifGeom() * 180.0 / Math.PI)));
    }

    public double getHparFictifRank() {
        return this.hparFictifRank;
    }
}

