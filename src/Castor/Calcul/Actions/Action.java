/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.Vector;

public abstract class Action {
    private int codeAction;
    private double distanceH;
    private double distanceV;
    private double intensiteH;
    private double intensiteV;
    private double intensiteR;
    private double momentH;
    private double momentV;
    private double intensiteVHumide;
    private double intensiteRHumide;
    private double intensiteHHumide;
    private double momentHHumide;
    private double momentVHumide;
    private double intensiteVSature;
    private double intensiteRSature;
    private double intensiteHSature;
    private double momentHSature;
    private double momentVSature;
    public PlanDeCoupe laC;
    public CasDeCharge leCDC;
    public OptionsDeCalcul options;
    public double position = 0.0;
    public static final int VOILE = 0;
    public static final int TALON = 1;
    public static final int BAVOLET = 2;
    public int codeSection = 0;

    public Action() {
    }

    public Action(PlanDeCoupe laC, OptionsDeCalcul options) {
        this.laC = laC;
        this.leCDC = null;
        this.options = options;
    }

    public Action(PlanDeCoupe laC, CasDeCharge leCDC, OptionsDeCalcul options) {
        this.laC = laC;
        this.leCDC = leCDC;
        this.options = options;
    }

    public Action(PlanDeCoupe laC, CasDeCharge leCDC, double position, int codeSection) {
        this.laC = laC;
        this.leCDC = leCDC;
        this.position = position;
        this.codeSection = codeSection;
    }

    public abstract void calculer();

    public void setCode(int c) {
        this.codeAction = c;
    }

    public void setDistanceH(double d) {
        this.distanceH = d;
    }

    public void setDistanceV(double d) {
        this.distanceV = d;
    }

    public void setIntensiteH(double d) {
        this.intensiteH = d;
    }

    public void setIntensiteV(double d) {
        this.intensiteV = d;
    }

    public void setIntensiteR(double d) {
        this.intensiteR = d;
    }

    public void setMomentH(double d) {
        this.momentH = d;
    }

    public void setMomentV(double d) {
        this.momentV = d;
    }

    public int getCode() {
        return this.codeAction;
    }

    public double getIntensiteH() {
        return this.intensiteH;
    }

    public double getIntensiteV() {
        return this.intensiteV;
    }

    public double getIntensiteR() {
        return this.intensiteR;
    }

    public double getDistanceH() {
        return this.distanceH;
    }

    public double getDistanceV() {
        return this.distanceV;
    }

    public double getMomentH() {
        return this.momentH;
    }

    public double getMomentV() {
        return this.momentV;
    }

    public int getCodeSection() {
        return this.codeSection;
    }

    public int setCodeSection(int codeSection) {
        this.codeSection = codeSection;
        return this.codeSection;
    }

    public void miseAJourRes(Vector leResDetaille) {
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteR)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteV)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteH)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.distanceH)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.distanceV)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.momentV)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.momentH)));
    }

    public void miseAJourResHumide(Vector leResDetaille) {
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteRHumide)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteVHumide)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteHHumide)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.distanceH)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.distanceV)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.momentVHumide)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.momentHHumide)));
    }

    public void miseAJourResSature(Vector leResDetaille) {
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteRSature)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteVSature)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.intensiteHSature)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.distanceH)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.distanceV)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.momentVSature)));
        leResDetaille.add(new Double(FormatDonnee.FormatDouble(this.momentHSature)));
    }

    public double getIntensiteRHumide() {
        return this.intensiteRHumide;
    }

    public void setIntensiteRHumide(double intensiteRHumide) {
        this.intensiteRHumide = intensiteRHumide;
    }

    public double getIntensiteVHumide() {
        return this.intensiteVHumide;
    }

    public void setIntensiteVHumide(double intensiteVHumide) {
        this.intensiteVHumide = intensiteVHumide;
    }

    public double getMomentHHumide() {
        return this.momentHHumide;
    }

    public void setMomentHHumide(double momentHHumide) {
        this.momentHHumide = momentHHumide;
    }

    public double getMomentVHumide() {
        return this.momentVHumide;
    }

    public void setMomentVHumide(double momentVHumide) {
        this.momentVHumide = momentVHumide;
    }

    public double getIntensiteRSature() {
        return this.intensiteRSature;
    }

    public void setIntensiteRSature(double intensiteRSature) {
        this.intensiteRSature = intensiteRSature;
    }

    public double getIntensiteVSature() {
        return this.intensiteVSature;
    }

    public void setIntensiteVSature(double intensiteVSature) {
        this.intensiteVSature = intensiteVSature;
    }

    public double getMomentHSature() {
        return this.momentHSature;
    }

    public void setMomentHSature(double momentHSature) {
        this.momentHSature = momentHSature;
    }

    public double getMomentVSature() {
        return this.momentVSature;
    }

    public void setMomentVSature(double momentVSature) {
        this.momentVSature = momentVSature;
    }

    public double getIntensiteHHumide() {
        return this.intensiteHHumide;
    }

    public double getIntensiteHSature() {
        return this.intensiteHSature;
    }

    public void setIntensiteHSature(double intensiteHSature) {
        this.intensiteHSature = intensiteHSature;
    }

    public void setIntensiteHHumide(double intensiteHHumide) {
        this.intensiteHHumide = intensiteHHumide;
    }
}

