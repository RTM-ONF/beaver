/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.TreeMap;

public abstract class EtatLimiteSI {
    public static final double POND_METH = 1.125;
    private static final double POND_GMAX = 1.2;
    private static final double POND_GMIN = 0.8888888888888888;
    private static final double POND_F1Q1 = 1.3333333333333333;
    public static final double POND_F2Q2 = 1.2;
    private static double pondMeth = 1.125;
    private static double pondGMax = 1.2;
    private static double pondGMin = 0.8888888888888888;
    private static double pondF1Q1 = 1.3333333333333333;
    private static double pondF2Q2 = 1.2;
    protected PlanDeCoupe laCoupe;
    protected CasDeCharge leCDC;
    protected OptionsDeCalcul options;
    protected double position = 0.0;
    protected int codeSection = 0;
    protected double force = 0.0;
    protected double momentForce = 0.0;
    protected double resultante = 0.0;
    protected double momentResultante = 0.0;
    protected double effortNormal = 0.0;
    protected double effortTranchant = 0.0;
    protected double momentEffort = 0.0;
    protected double excentricite = 0.0;
    protected double forceHumide = 0.0;
    protected double excentriciteHumide = 0.0;
    protected double momentForceHumide = 0.0;
    protected double resultanteHumide = 0.0;
    protected double momentResultanteHumide = 0.0;
    protected double effortNormalHumide = 0.0;
    protected double effortTranchantHumide = 0.0;
    protected double momentEffortHumide = 0.0;
    protected double forceSature = 0.0;
    protected double excentriciteSature = 0.0;
    protected double momentForceSature = 0.0;
    protected double resultanteSature = 0.0;
    protected double momentResultanteSature = 0.0;
    protected double effortNormalSature = 0.0;
    protected double effortTranchantSature = 0.0;
    protected double momentEffortSature = 0.0;
    public static final int VOILE = 0;
    public static final int TALON = 1;
    public static final int BAVOLET = 2;

    public EtatLimiteSI() {
    }

    public EtatLimiteSI(PlanDeCoupe coupe, CasDeCharge leCDC, OptionsDeCalcul options, int codeSection, double position) {
        this.leCDC = leCDC;
        this.options = options;
        this.codeSection = codeSection;
        this.position = position;
        this.laCoupe = coupe;
        if (coupe instanceof CoupeAutostablePoids) {
            this.laCoupe = (CoupeAutostablePoids)this.laCoupe;
        }
    }

    public void traiterChoixTypePonderationSI() {
    }

    public abstract void calculerForce();

    public void miseAJourResDetaille(TreeMap leResDetaille) {
    }

    public double getPondMeth() {
        return pondMeth;
    }

    public double getPondGMax() {
        return pondGMax;
    }

    public double getPondGMin() {
        return pondGMin;
    }

    public double getPondF1Q1() {
        return pondF1Q1;
    }

    public double getPondF2Q2() {
        return pondF2Q2;
    }

    public double getResultante() {
        return this.resultante;
    }

    public double getMomentResultante() {
        return this.momentResultante;
    }

    public double getMomentForce() {
        return this.momentForce;
    }

    public double getForce() {
        return this.force;
    }

    public void setResultante(double resultante) {
        this.resultante = resultante;
    }

    public void setMomentResultante(double momentResultante) {
        this.momentResultante = momentResultante;
    }

    public void setMomentForce(double momentForce) {
        this.momentForce = momentForce;
    }

    public void setForce(double force) {
        this.force = force;
    }

    public double getEffortNormal() {
        return this.effortNormal;
    }

    public double getEffortTranchant() {
        return this.effortTranchant;
    }

    public void setEffortTranchant(double effortTranchant) {
        this.effortTranchant = effortTranchant;
    }

    public void setEffortNormal(double effortNormal) {
        this.effortNormal = effortNormal;
    }

    public double getMomentEffort() {
        return this.momentEffort;
    }

    public void setMomentEffort(double momentEffort) {
        this.momentEffort = momentEffort;
    }

    public double getEffortNormalHumide() {
        return this.effortNormalHumide;
    }

    public double getEffortNormalSature() {
        return this.effortNormalSature;
    }

    public void setEffortNormalSature(double effortNormalSature) {
        this.effortNormalSature = effortNormalSature;
    }

    public void setEffortNormalHumide(double effortNormalHumide) {
        this.effortNormalHumide = effortNormalHumide;
    }

    public double getEffortTranchantSature() {
        return this.effortTranchantSature;
    }

    public double getEffortTranchantHumide() {
        return this.effortTranchantHumide;
    }

    public void setEffortTranchantSature(double effortTranchantSature) {
        this.effortTranchantSature = effortTranchantSature;
    }

    public void setEffortTranchantHumide(double effortTranchantHumide) {
        this.effortTranchantHumide = effortTranchantHumide;
    }

    public double getMomentEffortHumide() {
        return this.momentEffortHumide;
    }

    public double getMomentEffortSature() {
        return this.momentEffortSature;
    }

    public void setMomentEffortSature(double momentEffortSature) {
        this.momentEffortSature = momentEffortSature;
    }

    public void setMomentEffortHumide(double momentEffortHumide) {
        this.momentEffortHumide = momentEffortHumide;
    }

    public double getMomentForceSature() {
        return this.momentForceSature;
    }

    public double getMomentForceHumide() {
        return this.momentForceHumide;
    }

    public void setMomentForceHumide(double momentForceHumide) {
        this.momentForceHumide = momentForceHumide;
    }

    public void setMomentForceSature(double momentForceSature) {
        this.momentForceSature = momentForceSature;
    }

    public double getMomentResultanteSature() {
        return this.momentResultanteSature;
    }

    public double getMomentResultanteHumide() {
        return this.momentResultanteHumide;
    }

    public void setMomentResultanteHumide(double momentResultanteHumide) {
        this.momentResultanteHumide = momentResultanteHumide;
    }

    public void setMomentResultanteSature(double momentResultanteSature) {
        this.momentResultanteSature = momentResultanteSature;
    }

    public double getResultanteHumide() {
        return this.resultanteHumide;
    }

    public double getResultanteSature() {
        return this.resultanteSature;
    }

    public void setResultanteSature(double resultanteSature) {
        this.resultanteSature = resultanteSature;
    }

    public void setResultanteHumide(double resultanteHumide) {
        this.resultanteHumide = resultanteHumide;
    }

    public double getForceSature() {
        return this.forceSature;
    }

    public double getForceHumide() {
        return this.forceHumide;
    }

    public void setForceSature(double forceSature) {
        this.forceSature = forceSature;
    }

    public void setForceHumide(double forceHumide) {
        this.forceHumide = forceHumide;
    }

    public double getExcentriciteHumide() {
        return this.excentriciteHumide;
    }

    public double getExcentriciteSature() {
        return this.excentriciteSature;
    }

    public void setExcentriciteSature(double excentriciteSature) {
        this.excentriciteSature = excentriciteSature;
    }

    public void setExcentriciteHumide(double excentriciteHumide) {
        this.excentriciteHumide = excentriciteHumide;
    }

    public int getCodeSection() {
        return this.codeSection;
    }

    public double getPosition() {
        return this.position;
    }

    public double getExcentricite() {
        return this.excentricite;
    }

    public void setExcentricite(double excentricite) {
        this.excentricite = excentricite;
    }

    public CasDeCharge getLeCDC() {
        return this.leCDC;
    }
}

