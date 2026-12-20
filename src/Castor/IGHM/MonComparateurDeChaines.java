/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Comparator;
import java.util.Vector;

public class MonComparateurDeChaines
implements Comparator {
    public int compare(Object o1, Object o2) throws ClassCastException {
        String s1 = "";
        String s2 = "";
        if (o1 instanceof String) {
            s1 = (String)o1;
            s2 = (String)o2;
        }
        if (o1 instanceof PlanDeCoupe) {
            s1 = ((PlanDeCoupe)o1).getNom();
            s2 = ((PlanDeCoupe)o2).getNom();
        }
        if (o1 instanceof CasDeCharge) {
            s1 = ((CasDeCharge)o1).getNom();
            s2 = ((CasDeCharge)o2).getNom();
        }
        return s1.compareToIgnoreCase(s2);
    }

    public boolean comparDonnees(Vector listeInit, Vector listeFinal) {
        if (listeInit.size() != listeFinal.size()) {
            return false;
        }
        int i = 0;
        while (i < listeInit.size()) {
            if (!listeInit.get(i).equals(listeFinal.get(i))) {
                return false;
            }
            ++i;
        }
        return true;
    }
}

