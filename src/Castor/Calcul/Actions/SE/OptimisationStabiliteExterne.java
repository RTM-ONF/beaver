/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class OptimisationStabiliteExterne {
    private static PlanDeCoupe planDeCoupe;
    private static Vector lesStabExt;
    private static Vector lesELVerifs;
    public static final int VALIDE = 0;
    public static final int NONVALIDE = 1;
    public static final int NONAPPLICABLE = 2;

    public static Vector Optimiser(Vector v) {
        lesELVerifs = new Vector();
        int i = 0;
        while (i < v.size()) {
            boolean etatLimiteVerif = true;
            planDeCoupe = (PlanDeCoupe)v.get(i);
            if (planDeCoupe.verifDonneesAvantCalcul().isEmpty()) {
                planDeCoupe.calculerStabExtPC();
                lesStabExt = planDeCoupe.getLesSE();
                int j = 0;
                while (j < lesStabExt.size()) {
                    StabiliteExterne SE = (StabiliteExterne)lesStabExt.elementAt(j);
                    Vector leResGlob = SE.getResGlob();
                    for (int etatLimite = 0; etatLimite < leResGlob.size(); ++etatLimite) {
                        if (((Boolean)leResGlob.elementAt(etatLimite)).booleanValue()) {
                            continue;
                        }
                        etatLimiteVerif = false;
                        break;
                    }
                    ++j;
                }
                if (etatLimiteVerif) {
                    lesELVerifs.add(new Integer(0));
                } else {
                    lesELVerifs.add(new Integer(1));
                }
            } else {
                lesELVerifs.add(new Integer(2));
            }
            ++i;
        }
        return lesELVerifs;
    }
}

