/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.ImageIcon;

public class ComparaisonStructures {
    private static String situation = "";
    private static ImageIcon croix;
    private static ImageIcon check;
    private static ImageIcon nonApplicable;

    public static void ComparaisonStructures(CastorMain parent, PlanDeCoupe pdc1) {
        croix = parent.getCroix();
        check = parent.getCheck();
        nonApplicable = parent.getNonApplicable();
        if (!pdc1.isStabExtCalc()) {
            pdc1.calculerStabExtPC();
        }
        Vector nomsCDC = new Vector(pdc1.getLesCDC().keySet());
        Vector lesStabExt1 = pdc1.getLesSE();
        ArrayList<Object[]> lignesJTable = new ArrayList<Object[]>();
        CoupeAutostablePoids coupeComparee = new CoupeAutostablePoids();
        try {
            coupeComparee = (CoupeAutostablePoids)parent.getProjet().getLesCoupesComparees().get(pdc1.getNom());
            coupeComparee.calculerStabExtPC();
        }
        catch (Exception e) {
            System.out.println("ComparaisonStructures > coupeComparee inexistante");
            e.printStackTrace();
        }
        Vector lesSE2 = coupeComparee.getLesSE();
        int currentCDC = 0;
        while (currentCDC < pdc1.getLesCDC().size()) {
            String nom = (String)nomsCDC.elementAt(currentCDC);
            CasDeCharge casDeCharge1 = pdc1.getCdc(nom);
            ComparaisonStructures.affecteSituation(casDeCharge1);
            StabiliteExterne stabExterne = (StabiliteExterne)lesStabExt1.elementAt(currentCDC);
            stabExterne.miseAJourResDetaille();
            casDeCharge1.miseAJourResultats(stabExterne);
            CasDeCharge cdc2 = coupeComparee.getCdc(nom);
            StabiliteExterne stabExterne2 = (StabiliteExterne)lesSE2.elementAt(currentCDC);
            stabExterne2.miseAJourResDetaille();
            Object ELUMobSol1 = new Object();
            Object ELSMobSol1 = new Object();
            Object ELUGlissement1 = new Object();
            Object ELSDecompSol1 = new Object();
            Object ELURenversement1 = new Object();
            ELUMobSol1 = casDeCharge1.isVerifELUMobSol() ? check : croix;
            ELUGlissement1 = ComparaisonStructures.affecterIcone(casDeCharge1.isVerifELUGlissement());
            ELURenversement1 = ComparaisonStructures.affecterIcone(casDeCharge1.isVerifELURenversement());
            if (casDeCharge1.getSituation() != 2 && (casDeCharge1.getSituation() != 3 || casDeCharge1.isTypeEcoulement())) {
                ELSMobSol1 = ComparaisonStructures.affecterIcone(casDeCharge1.isVerifELSMobSol());
                ELSDecompSol1 = ComparaisonStructures.affecterIcone(casDeCharge1.isVerifELSDecompSol());
            } else if (casDeCharge1.getSituation() == 3 && casDeCharge1.isTypeEcoulement()) {
                ELSMobSol1 = ComparaisonStructures.affecterIcone(casDeCharge1.isVerifELSMobSol());
                ELSDecompSol1 = ComparaisonStructures.affecterIcone(casDeCharge1.isVerifELSDecompSol());
            } else {
                ELSMobSol1 = nonApplicable;
                ELSDecompSol1 = nonApplicable;
            }
            Object[] Ligne = new Object[]{situation, casDeCharge1.getNom(), pdc1.getStructure(), ELUMobSol1, ELSMobSol1, ELUGlissement1, ELSDecompSol1, ELURenversement1};
            lignesJTable.add(Ligne);
            cdc2.miseAJourResultats(stabExterne2);
            Object ELUMobSol2 = new Object();
            Object ELSMobSol2 = new Object();
            Object ELUGlissement2 = new Object();
            Object ELSDecompSol2 = new Object();
            Object ELURenversement2 = new Object();
            ELUMobSol2 = cdc2.isVerifELUMobSol() ? check : croix;
            ELUMobSol2 = ComparaisonStructures.affecterIcone(cdc2.isVerifELUMobSol());
            ELUGlissement2 = ComparaisonStructures.affecterIcone(cdc2.isVerifELUGlissement());
            ELURenversement2 = ComparaisonStructures.affecterIcone(cdc2.isVerifELURenversement());
            if (cdc2.getSituation() != 2 && (cdc2.getSituation() != 3 || cdc2.isTypeEcoulement())) {
                ELSMobSol2 = ComparaisonStructures.affecterIcone(cdc2.isVerifELSMobSol());
                ELSDecompSol2 = ComparaisonStructures.affecterIcone(cdc2.isVerifELSDecompSol());
            } else if (cdc2.getSituation() == 3 && cdc2.isTypeEcoulement()) {
                ELSMobSol2 = ComparaisonStructures.affecterIcone(cdc2.isVerifELSMobSol());
                ELSDecompSol2 = ComparaisonStructures.affecterIcone(cdc2.isVerifELSDecompSol());
            } else {
                ELSMobSol2 = nonApplicable;
                ELSDecompSol2 = nonApplicable;
            }
            Object[] Ligne2 = new Object[]{situation, cdc2.getNom(), coupeComparee.getStructure(), ELUMobSol2, ELSMobSol2, ELUGlissement2, ELSDecompSol2, ELURenversement2};
            lignesJTable.add(Ligne2);
            Object[] LigneFin = new Object[]{"", "", "", "", "", "", "", ""};
            lignesJTable.add(LigneFin);
            ++currentCDC;
        }
        parent.faireModelCompStruct(lignesJTable);
    }

    private static void affecteLigneTable(Object ELUMobSol2, Object ELSMobSol2, Object ELUGlissement2, Object ELSDecompSol2, Object ELURenversement2, CasDeCharge casDeCharge) {
        ELUMobSol2 = ComparaisonStructures.affecterIcone(casDeCharge.isVerifELUMobSol());
        ELUGlissement2 = ComparaisonStructures.affecterIcone(casDeCharge.isVerifELUGlissement());
        ELURenversement2 = ComparaisonStructures.affecterIcone(casDeCharge.isVerifELURenversement());
        if (casDeCharge.getSituation() != 2 && (casDeCharge.getSituation() != 3 || casDeCharge.isTypeEcoulement())) {
            ELSMobSol2 = ComparaisonStructures.affecterIcone(casDeCharge.isVerifELUMobSol());
            ELSDecompSol2 = ComparaisonStructures.affecterIcone(casDeCharge.isVerifELUMobSol());
        } else if (casDeCharge.getSituation() == 3 && casDeCharge.isTypeEcoulement()) {
            ELSMobSol2 = ComparaisonStructures.affecterIcone(casDeCharge.isVerifELSMobSol());
            ELSDecompSol2 = ComparaisonStructures.affecterIcone(casDeCharge.isVerifELSDecompSol());
        } else {
            ELSMobSol2 = nonApplicable;
            ELSDecompSol2 = nonApplicable;
        }
    }

    public static String getSituation() {
        return situation;
    }

    public static void affecteSituation(CasDeCharge casDeCharge) {
        switch (casDeCharge.getSituation()) {
            case 0: {
                situation = "Durable";
                break;
            }
            case 1: {
                situation = "Transitoire";
                break;
            }
            case 2: {
                situation = "Accidentelle";
                break;
            }
            case 3: {
                situation = "EnCoursDeContruction";
                break;
            }
            default: {
                situation = "Erreur";
            }
        }
    }

    private static Object affecterIcone(boolean element) {
        Object retour = new Object();
        retour = element ? check : croix;
        return retour;
    }
}

