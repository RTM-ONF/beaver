/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class F_SI_PousTerres
extends Action {
    private double longTalonF = 0.0;
    private double hautParement = 0.0;
    private double fruitAmont = 0.0;
    private double fruitAval = 0.0;
    private double kahStabExt = 0.0;
    private double kaqHStabExt = 0.0;
    private double g22TalV = 0.0;
    private double qFA11TalV = 0.0;
    private double mG22TalV = 0.0;
    private double mQFA11TalV = 0.0;

    public F_SI_PousTerres() {
    }

    public F_SI_PousTerres(PlanDeCoupe laC, CasDeCharge leCDC, double position) {
        super(laC, leCDC, position, 1);
        this.setCode(10);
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
        double kAHRank;
        this.longTalonF = this.laC.getLongTalon() - this.position;
        double epaisSemelle = this.laC.getEpaisSemelle();
        double phiRad = this.leCDC.getLeSol().getPhi() * Math.PI / 180.0;
        double penteAttRad = Math.atan(this.leCDC.getPenteAtAmont());
        this.hautParement = this.leCDC.getHautAtAmont() + (this.laC.getLongTalon() + (this.leCDC.getHautAtAmont() - epaisSemelle) * this.fruitAmont) * this.leCDC.getPenteAtAmont();
        double phiSol = this.leCDC.getLeSol().getPhi() * Math.PI / 180.0;
        double numProvkAHRank = Math.cos(penteAttRad) - Math.sqrt(Math.pow(Math.cos(penteAttRad), 2.0) - Math.pow(Math.cos(phiSol), 2.0));
        double denProvkAHRank = Math.cos(penteAttRad) + Math.sqrt(Math.cos(penteAttRad) * Math.cos(penteAttRad) - Math.cos(phiSol) * Math.cos(phiSol));
        this.kahStabExt = kAHRank = Math.cos(penteAttRad) * (Math.cos(penteAttRad) - Math.sqrt(Math.pow(Math.cos(penteAttRad), 2.0) - Math.pow(Math.cos(phiSol), 2.0))) / (Math.cos(penteAttRad) + Math.sqrt(Math.pow(Math.cos(penteAttRad), 2.0) - Math.pow(Math.cos(phiSol), 2.0)));
        this.kaqHStabExt = this.kahStabExt / Math.cos(penteAttRad);
        if (this.leCDC.getSituation() != 3 && this.leCDC.getHautAtAmont() > epaisSemelle && !this.leCDC.isDejaugeage()) {
            this.g22TalV = 0.5 * this.kahStabExt * this.leCDC.getLeSol().getGamma() * Math.pow(this.hautParement - epaisSemelle, 2.0) * Math.sin(penteAttRad);
        }
        double zG22TalV = this.longTalonF;
        this.mG22TalV = zG22TalV * this.g22TalV;
        if (this.leCDC.getSituation() != 3 && this.leCDC.getSituation() != 0 && this.leCDC.getHautAtAmont() > epaisSemelle && !this.leCDC.isDejaugeage()) {
            this.qFA11TalV = this.kaqHStabExt * this.leCDC.getPoidsVolEcoul() * this.leCDC.getHautEcoul() * (this.hautParement - epaisSemelle) * Math.sin(penteAttRad);
        }
        double zQFa11TalV = this.longTalonF;
        this.mQFA11TalV = this.qFA11TalV * zQFa11TalV;
        this.setDistanceH(0.0);
        this.setDistanceV(0.0);
        this.setIntensiteH(0.0);
        this.setIntensiteV(this.g22TalV + this.qFA11TalV);
        this.setIntensiteR(this.g22TalV + this.qFA11TalV);
        this.setMomentV(this.mG22TalV + this.mQFA11TalV);
        this.setMomentH(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }

    public double getKaqHStabExt() {
        return this.kaqHStabExt;
    }

    public double getKahStabExt() {
        return this.kahStabExt;
    }

    public double getHautParement() {
        return this.hautParement;
    }

    public double getG22TalV() {
        return this.g22TalV;
    }

    public double getQFA11TalV() {
        return this.qFA11TalV;
    }

    public double getMG22TalV() {
        return this.mG22TalV;
    }

    public double getMQFA11TalV() {
        return this.mQFA11TalV;
    }
}

