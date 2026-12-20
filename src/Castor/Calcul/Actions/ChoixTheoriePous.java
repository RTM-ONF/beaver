/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.PlanDeCoupe;

public class ChoixTheoriePous {
    private double angleIAtt = 0.0;
    private double angleGamma = 0.0;
    private double tetaLigneGlisRank = 0.0;
    private double lambdaParFictifGeom = 0.0;
    private double kahStabExt = 0.0;
    private double kaqHStabExt = 0.0;
    private String theorie = "";
    private boolean rankineSI = false;
    protected PlanDeCoupe laC = new CoupeAutostablePoids();
    protected CasDeCharge leCDC = new CasDeCharge();

    public ChoixTheoriePous() {
    }

    public ChoixTheoriePous(PlanDeCoupe laC, CasDeCharge leCDC) {
        this.laC = laC;
        this.leCDC = leCDC;
        this.theorie = leCDC.getChoixTheoriePoussee();
        this.calculer();
        leCDC.setChoixTheoriePoussee(this.theorie);
    }

    public ChoixTheoriePous(PlanDeCoupe laC, CasDeCharge leCDC, boolean rankineSI) {
        this.laC = laC;
        this.leCDC = leCDC;
        this.rankineSI = true;
        this.theorie = "Rankine";
        this.calculer();
        leCDC.setChoixTheoriePoussee(this.theorie);
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC);
        }
    }

    public void calculer(CoupeAutostablePoids lC) {
        double PenteAtAmont = this.leCDC.getPenteAtAmont();
        MRemblai s = this.leCDC.getLeSol();
        double phiSol = s.getPhi() * Math.PI / 180.0;
        double HAtAmont = this.leCDC.getHautAtAmont();
        double deltaSolParement = s.getDeltaSolParem() * Math.PI / 180.0;
        double fruitAmont = lC.getFruitAmont();
        double longTalon = lC.getLongTalon();
        double epaisSemelle = lC.getEpaisSemelle();
        if (!(HAtAmont - epaisSemelle <= 0.0)) {
            this.angleIAtt = Math.atan(PenteAtAmont);
            double sinusGamma = Math.sin(this.angleIAtt) / Math.sin(phiSol);
            this.angleGamma = Math.atan(sinusGamma / Math.sqrt(1.0 - sinusGamma * sinusGamma));
            this.tetaLigneGlisRank = 0.7853981633974483 + phiSol / 2.0 + this.angleGamma / 2.0 - this.angleIAtt / 2.0;
            this.lambdaParFictifGeom = Math.atan(fruitAmont + longTalon / (HAtAmont - epaisSemelle));
            if (this.tetaLigneGlisRank <= 1.5707963267948966 - this.lambdaParFictifGeom && !this.rankineSI) {
                double kAHCoulomb;
                this.theorie = "Coulomb";
                double numProvkAHCoulomb = Math.cos(phiSol - this.lambdaParFictifGeom) * Math.cos(phiSol - this.lambdaParFictifGeom) / Math.cos(this.lambdaParFictifGeom + deltaSolParement);
                double denProvkAHCoulomb = (1.0 + Math.sqrt(Math.sin(phiSol + deltaSolParement) * Math.sin(phiSol - this.angleIAtt) / (Math.cos(this.lambdaParFictifGeom + deltaSolParement) * Math.cos(this.angleIAtt - this.lambdaParFictifGeom)))) * (1.0 + Math.sqrt(Math.sin(phiSol + deltaSolParement) * Math.sin(phiSol - this.angleIAtt) / (Math.cos(this.lambdaParFictifGeom + deltaSolParement) * Math.cos(this.angleIAtt - this.lambdaParFictifGeom))));
                this.kahStabExt = kAHCoulomb = numProvkAHCoulomb / denProvkAHCoulomb / (Math.cos(this.lambdaParFictifGeom) * Math.cos(this.lambdaParFictifGeom));
                this.kaqHStabExt = this.kahStabExt * Math.cos(this.lambdaParFictifGeom) / Math.cos(this.lambdaParFictifGeom - this.angleIAtt);
            } else {
                double kAHRank;
                this.theorie = "Rankine";
                double numProvkAHRank = Math.cos(this.angleIAtt) - Math.sqrt(Math.pow(Math.cos(this.angleIAtt), 2.0) - Math.pow(Math.cos(phiSol), 2.0));
                double denProvkAHRank = Math.cos(this.angleIAtt) + Math.sqrt(Math.pow(Math.cos(this.angleIAtt), 2.0) - Math.pow(Math.cos(phiSol), 2.0));
                this.kahStabExt = kAHRank = Math.cos(this.angleIAtt) * numProvkAHRank / denProvkAHRank;
                this.kaqHStabExt = this.kahStabExt / Math.cos(this.angleIAtt);
            }
        }
    }

    public double getAngleIAtt() {
        return this.angleIAtt;
    }

    public double getAngleGamma() {
        return this.angleGamma;
    }

    public double getTetaLigneGlisRank() {
        return this.tetaLigneGlisRank;
    }

    public double getLambdaParFictifGeom() {
        return this.lambdaParFictifGeom;
    }

    public double getKahStabExt() {
        return this.kahStabExt;
    }

    public double getKaqHStabExt() {
        return this.kaqHStabExt;
    }

    public String getTheorie() {
        return this.theorie;
    }

    public boolean rankineSI() {
        return this.rankineSI;
    }

    public void setKahStabExt(double kAHStabExt) {
        this.kahStabExt = kAHStabExt;
    }
}

