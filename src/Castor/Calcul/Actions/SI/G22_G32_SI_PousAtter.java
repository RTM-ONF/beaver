/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class G22_G32_SI_PousAtter
extends Action {
    private double hautParementG22 = 0.0;
    private double epaisSemelle = 0.0;
    private double kaHCoulombDBNuls = 0.0;
    private double kaQCoulombDBNuls = 0.0;
    private static double gammaW = 10.0;
    private double gamma = 0.0;
    private double gammaSat = 0.0;
    private double fruitAmont = 0.0;
    private double fruitAval = 0.0;

    public G22_G32_SI_PousAtter() {
    }

    public G22_G32_SI_PousAtter(PlanDeCoupe laC, CasDeCharge leCDC, double position, int codeSection) {
        super(laC, leCDC, position, codeSection);
        this.setCode(22);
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
        this.gamma = this.leCDC.getLeSol().getGamma();
        this.gammaSat = this.leCDC.getLeSol().getGammaSat();
        double phiRad = this.leCDC.getLeSol().getPhi() * Math.PI / 180.0;
        double penteAttRad = Math.atan(this.leCDC.getPenteAtAmont());
        double numKa = Math.pow(Math.cos(phiRad), 2.0);
        double denomKa = Math.pow(1.0 + Math.sqrt(Math.sin(phiRad) * Math.sin(phiRad - penteAttRad) / Math.cos(penteAttRad)), 2.0);
        this.kaHCoulombDBNuls = numKa / denomKa;
        this.kaQCoulombDBNuls = this.kaHCoulombDBNuls / Math.cos(penteAttRad);
        switch (codeSection) {
            case 0: {
                this.calculerDansVoile();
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

    public void calculerDansVoile() {
        double g22VoileiHumide = 0.0;
        if (!this.leCDC.isDejaugeage() && this.position + this.laC.getEpaisSemelle() < this.leCDC.getHautAtAmont()) {
            g22VoileiHumide = 0.5 * this.kaHCoulombDBNuls * this.leCDC.getLeSol().getGamma() * Math.pow(this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle(), 2.0) * Math.cos(this.fruitAmont);
        }
        double zg22Voilei = (this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle()) / 3.0;
        double mG22VoileiHumide = zg22Voilei * g22VoileiHumide;
        double g22VoileiSature = g22VoileiHumide * this.gammaSat / this.gamma;
        double mG22VoileiSature = mG22VoileiHumide * this.gammaSat / this.gamma;
        double g32Voilei = 0.0;
        if (this.leCDC.getSituation() != 3 && this.leCDC.getSituation() != 0 && this.leCDC.isDejaugeage() && this.position + this.laC.getEpaisSemelle() < this.leCDC.getHautAtAmont()) {
            g32Voilei = Math.pow(this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle(), 2.0) * gammaW / 2.0 + this.leCDC.getHautEcoul() * this.leCDC.getPoidsVolEcoul() * (this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle());
        }
        double zG32Voilei = 0.0;
        if (this.leCDC.isDejaugeage() && g32Voilei != 0.0) {
            zG32Voilei = (Math.pow(this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle(), 3.0) * gammaW + 3.0 * Math.pow(this.leCDC.getHautAtAmont() - this.position - this.laC.getEpaisSemelle(), 2.0) * this.leCDC.getPoidsVolEcoul() * this.leCDC.getHautEcoul()) / (6.0 * g32Voilei);
        }
        double mG32Voilei = g32Voilei * zG32Voilei;
        if (!this.leCDC.isDejaugeage()) {
            this.setIntensiteVHumide(g22VoileiHumide);
            this.setIntensiteVSature(g22VoileiSature);
            this.setDistanceH(0.0);
            this.setMomentVHumide(mG22VoileiHumide);
            this.setMomentVSature(mG22VoileiSature);
            this.setIntensiteRHumide(g22VoileiHumide);
            this.setIntensiteRSature(g22VoileiSature);
            this.setIntensiteH(0.0);
            this.setMomentH(0.0);
            this.setDistanceV(0.0);
        } else {
            this.setIntensiteVHumide(g32Voilei);
            this.setIntensiteVSature(g32Voilei);
            this.setDistanceH(0.0);
            this.setMomentVHumide(mG32Voilei);
            this.setMomentVSature(mG32Voilei);
            this.setIntensiteRHumide(g32Voilei);
            this.setIntensiteRSature(g32Voilei);
            this.setIntensiteH(0.0);
            this.setMomentH(0.0);
            this.setDistanceV(0.0);
        }
    }

    public void calculerDansTalon() {
        this.epaisSemelle = this.laC.getEpaisSemelle();
        this.hautParementG22 = this.leCDC.getHautAtAmont() + (this.laC.getLongTalon() + (this.leCDC.getHautAtAmont() - this.epaisSemelle) * this.fruitAmont) * this.leCDC.getPenteAtAmont();
        double g22TalStabi = 0.0;
        if (this.leCDC.getSituation() != 3 && this.leCDC.getHautAtAmont() > this.epaisSemelle && !this.leCDC.isDejaugeage()) {
            g22TalStabi = this.kaHCoulombDBNuls * this.epaisSemelle * this.leCDC.getLeSol().getGamma() * (this.hautParementG22 - this.epaisSemelle);
        }
        double zG22TalStabi = (Math.pow(this.hautParementG22, 3.0) - Math.pow(this.hautParementG22 - this.epaisSemelle, 2.0) * (2.0 * this.epaisSemelle + this.hautParementG22)) / (this.epaisSemelle * (6.0 * this.hautParementG22 - 3.0 * this.epaisSemelle)) - this.epaisSemelle / 2.0;
        double mG22TalStabi = zG22TalStabi * g22TalStabi;
        double g32TalStabi = 0.0;
        if (this.leCDC.getSituation() != 3 && this.leCDC.isDejaugeage()) {
            g32TalStabi = this.epaisSemelle * gammaW * (this.hautParementG22 - this.epaisSemelle / 2.0) + this.leCDC.getHautEcoul() * this.leCDC.getPoidsVolEcoul() * this.epaisSemelle;
        }
        double mG32TalStabi = g32TalStabi * zG22TalStabi;
        if (!this.leCDC.isDejaugeage()) {
            this.setIntensiteVHumide(g22TalStabi);
            this.setIntensiteVSature(g22TalStabi * this.gammaSat / this.gamma);
            this.setDistanceH(0.0);
            this.setMomentVHumide(mG22TalStabi);
            this.setMomentVSature(mG22TalStabi * this.gammaSat / this.gamma);
            this.setIntensiteRHumide(g22TalStabi);
            this.setIntensiteRSature(g22TalStabi * this.gammaSat / this.gamma);
            this.setIntensiteH(0.0);
            this.setMomentH(0.0);
            this.setDistanceV(zG22TalStabi);
        } else {
            this.setIntensiteVHumide(g32TalStabi);
            this.setIntensiteVSature(g32TalStabi);
            this.setDistanceH(0.0);
            this.setMomentVHumide(mG32TalStabi);
            this.setMomentVSature(mG32TalStabi);
            this.setIntensiteRHumide(g32TalStabi);
            this.setIntensiteRSature(g32TalStabi);
            this.setIntensiteH(0.0);
            this.setMomentH(0.0);
            this.setDistanceV(zG22TalStabi);
        }
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }

    public double getKaHCoulombDBNuls() {
        return this.kaHCoulombDBNuls;
    }

    public double getKaQCoulombDBNuls() {
        return this.kaQCoulombDBNuls;
    }

    public double getHautParementG22() {
        return this.hautParementG22;
    }
}

