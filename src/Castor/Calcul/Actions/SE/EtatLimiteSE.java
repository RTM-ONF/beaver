/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.ActionSituation;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Hashtable;
import java.util.TreeMap;

public abstract class EtatLimiteSE {
    protected static final double POND_METH = 1.125;
    protected static final double POND_GMAX = 1.2;
    protected static final double POND_GMIN = 0.8888888888888888;
    protected static final double POND_GWMAX = 1.0;
    protected static final double POND_GWMIN = 1.05;
    protected static final double POND_F1Q1 = 1.3333333333333333;
    protected static final double POND_F2Q2 = 1.2;
    protected static final double POND_F3Q3 = 1.2;
    private static double pondMeth = 1.125;
    private static double pondGMax = 1.2;
    private static double pondGMin = 0.8888888888888888;
    private static double pondGWMax = 1.0;
    private static double pondGWMin = 1.05;
    private static double pondF1Q1 = 1.3333333333333333;
    private static double pondF2Q2 = 1.2;
    private static double pondF3Q3 = 1.2;
    public PlanDeCoupe laCoupe;
    public CasDeCharge leCDC;
    public ActionSituation actionSituationEnHumide;
    public ActionSituation actionSituationEnSature;
    public OptionsDeCalcul options;
    public double longBaseSemelle = 0.0;
    public boolean etatEquilibre = false;

    public EtatLimiteSE() {
    }

    public EtatLimiteSE(PlanDeCoupe laCoupe, CasDeCharge leCDC, ActionSituation actionSituationEnHumide, ActionSituation actionSituationEnSature, OptionsDeCalcul options) {
        this.laCoupe = laCoupe;
        this.leCDC = leCDC;
        this.actionSituationEnHumide = actionSituationEnHumide;
        this.actionSituationEnSature = actionSituationEnSature;
        this.options = options;
        if (laCoupe instanceof CoupeAutostablePoids) {
            laCoupe = (CoupeAutostablePoids)laCoupe;
            this.longBaseSemelle = laCoupe.getLongBaseSemelle();
        }
    }

    protected void traiterChoixTypePonderationSE() {
    }

    protected abstract Hashtable calculerSollicitations(ActionSituation var1);

    public abstract void verifierEtatEquilibre();

    public abstract void miseAJourResDetaille(TreeMap var1);

    public double getPondMeth() {
        return pondMeth;
    }

    public double getPondGMax() {
        return pondGMax;
    }

    public double getPondGMin() {
        return pondGMin;
    }

    public double getPondGWMax() {
        return pondGWMax;
    }

    public double getPondGWMin() {
        return pondGWMin;
    }

    public double getPondF1Q1() {
        return pondF1Q1;
    }

    public double getPondF2Q2() {
        return pondF2Q2;
    }

    public double getPondF3Q3() {
        return pondF3Q3;
    }

    public boolean isEtatEquilibre() {
        return this.etatEquilibre;
    }
}

