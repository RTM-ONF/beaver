/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class Q11_SI_PousSurchgLiq
extends Action {
    private double epaisSemelle = 0.0;
    private double kaHCoulombDBNuls = 0.0;
    private double kaQCoulombDBNuls = 0.0;
    private double q11Voilei = 0.0;
    private double q11TalStabi = 0.0;
    private double fA11TalStabi = 0.0;
    private double mQ11Voilei = 0.0;
    private double fA11Voilei = 0.0;
    private double mFA11voilei = 0.0;

    public Q11_SI_PousSurchgLiq() {
    }

    public Q11_SI_PousSurchgLiq(PlanDeCoupe laC, CasDeCharge leCDC, double position, int codeSection) {
        super(laC, leCDC, position, codeSection);
        this.setCode(11);
        this.calculer();
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC, this.codeSection);
        }
    }

    public void calculer(CoupeAutostablePoids lC, int codeSection) {
        double phiRad = this.leCDC.getLeSol().getPhi() * Math.PI / 180.0;
        double penteAttRad = Math.atan(this.leCDC.getPenteAtAmont());
        double numKa = Math.pow(Math.cos(phiRad), 2.0);
        double denomKa = Math.pow(1.0 + Math.sqrt(Math.sin(phiRad) * Math.sin(phiRad - penteAttRad) / Math.cos(penteAttRad)), 2.0);
        this.kaHCoulombDBNuls = numKa / denomKa;
        this.kaQCoulombDBNuls = this.kaHCoulombDBNuls / Math.cos(penteAttRad);
        switch (codeSection) {
            case 0: {
                this.calculerDansVoile(lC);
                break;
            }
            case 1: {
                this.calculerDansTalon(lC);
                break;
            }
            case 2: {
                break;
            }
        }
    }

    public void calculerDansVoile(CoupeAutostablePoids lC) {
        if (this.position + this.laC.getEpaisSemelle() <= this.leCDC.getHautAtAmont() && (this.leCDC.getSituation() == 1 || this.leCDC.getSituation() == 3 && this.leCDC.isTypeEcoulement()) && !this.leCDC.isDejaugeage()) {
            this.q11Voilei = this.kaQCoulombDBNuls * this.leCDC.getPoidsVolEcoul() * this.leCDC.getHautEcoul() * (this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle());
        }
        double zQ11Voilei = 0.0;
        if (this.q11Voilei != 0.0) {
            zQ11Voilei = 0.5 * (this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle());
        }
        this.mQ11Voilei = this.q11Voilei * zQ11Voilei;
        if (this.position + this.laC.getEpaisSemelle() <= this.leCDC.getHautAtAmont() && (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) && !this.leCDC.isDejaugeage()) {
            this.fA11Voilei = this.kaQCoulombDBNuls * this.leCDC.getPoidsVolEcoul() * this.leCDC.getHautEcoul() * (this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle());
        }
        double zFA11voilei = 0.0;
        if (this.fA11Voilei != 0.0) {
            zFA11voilei = 0.5 * (this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle());
        }
        this.mFA11voilei = zFA11voilei * this.fA11Voilei;
        if (this.leCDC.getSituation() == 1 || this.leCDC.getSituation() == 3 && this.leCDC.isTypeEcoulement()) {
            this.setDistanceH(0.0);
            this.setDistanceV(0.0);
            this.setIntensiteH(0.0);
            this.setIntensiteV(this.q11Voilei);
            this.setIntensiteR(this.q11Voilei);
            this.setMomentV(this.mQ11Voilei);
            this.setMomentH(0.0);
        }
        if (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) {
            this.setDistanceH(0.0);
            this.setDistanceV(0.0);
            this.setIntensiteH(0.0);
            this.setIntensiteV(this.fA11Voilei);
            this.setIntensiteR(this.fA11Voilei);
            this.setMomentV(this.mFA11voilei);
            this.setMomentH(0.0);
        }
    }

    public void calculerDansTalon(CoupeAutostablePoids lC) {
        this.epaisSemelle = lC.getEpaisSemelle();
        if (this.leCDC.getSituation() != 3 && this.leCDC.getHautAtAmont() > this.epaisSemelle && !this.leCDC.isDejaugeage()) {
            this.q11TalStabi = this.kaQCoulombDBNuls * this.leCDC.getPoidsVolEcoul() * this.leCDC.getHautEcoul() * this.epaisSemelle;
        }
        double zQ11TalStabi = 0.0;
        double mQ11TalStabi = 0.0;
        this.setDistanceH(0.0);
        this.setDistanceV(zQ11TalStabi);
        this.setIntensiteH(0.0);
        this.setIntensiteV(this.q11TalStabi);
        this.setIntensiteR(this.q11TalStabi);
        this.setMomentV(mQ11TalStabi);
        this.setMomentH(0.0);
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }

    public double getQ11Voilei() {
        return this.q11Voilei;
    }

    public double getFA11Voilei() {
        return this.fA11Voilei;
    }
}

