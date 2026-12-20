/*
 * Decompiled with CFR 0.152.
 */
package Castor.GestionAffichage;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.GestionAffichage.DecoderResultats;
import java.util.TreeMap;
import java.util.Vector;

public class AffStabExterne {
    public static String affResSynth(PlanDeCoupe planDeCoupe) {
        String res = "<p></p>";
        res = String.valueOf(res) + AffStabExterne.verifStabExterne(planDeCoupe, 2);
        res = String.valueOf(res) + "<P></P><P><B>Les deux tableaux suivants d\u00e9taillent la v\u00e9rification des \u00e9tats limites et donnent le bilan des actions.</B></P></td></tr></HTML>";
        return res;
    }

    public static String affResDetail(PlanDeCoupe planDeCoupe) {
        String res = "<p></p>";
        res = String.valueOf(res) + AffStabExterne.verifStabExterne(planDeCoupe, 3);
        res = String.valueOf(res) + "<P><B>Les deux tableaux pr\u00e9sent\u00e9s dans les pages suivantes d\u00e9taillent la v\u00e9rification des \u00e9tats limites et donnent le bilan des actions.</B></P></td></tr></HTML>";
        return res;
    }

    public static String affResExpert(PlanDeCoupe planDeCoupe) {
        String res = "<p></p>";
        res = String.valueOf(res) + AffStabExterne.verifStabExterne(planDeCoupe, 4);
        res = String.valueOf(res) + "<P><B>Les deux tableaux pr\u00e9sent\u00e9s dans les pages suivantes d\u00e9taillent la v\u00e9rification des \u00e9tats limites et donnent le bilan des actions.</B></P></TD></TR></HTML>";
        return res;
    }

    protected static String verifStabExterne(PlanDeCoupe planDeCoupe, int synthOuAutre) {
        String res = "";
        res = String.valueOf(res) + "<P><B>Bilan des calculs de stabilit\u00e9 externe : </B>";
        res = DecoderResultats.isStabExtVerif(planDeCoupe) ? String.valueOf(res) + "la stabilit\u00e9 externe de l'ouvrage est v\u00e9rifi\u00e9e.</p>" : String.valueOf(res) + "la stabilit\u00e9 externe de l'ouvrage n'est pas v\u00e9rifi\u00e9e.</p>";
        switch (synthOuAutre) {
            case 2: {
                res = String.valueOf(res) + AffStabExterne.verifSynth(planDeCoupe);
                break;
            }
            case 3: {
                res = String.valueOf(res) + AffStabExterne.verifDetail(planDeCoupe);
                break;
            }
            case 4: {
                res = String.valueOf(res) + AffStabExterne.verifExpert(planDeCoupe);
            }
        }
        return res;
    }

    private static String verifSynth(PlanDeCoupe planDeCoupe) {
        Vector vec = new Vector(planDeCoupe.getLesCDC().keySet());
        String res = "";
        if (!DecoderResultats.isStabExtVerif(planDeCoupe)) {
            res = "<p>Etats limites non v\u00e9rifi\u00e9s: </p>";
            res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">";
            int currentCDC = 0;
            while (currentCDC < planDeCoupe.getLesCDC().size()) {
                String nom = (String)vec.elementAt(currentCDC);
                CasDeCharge c = planDeCoupe.getCdc(nom);
                if (!c.isVerifELSDecompSol() && planDeCoupe.getOptions().getTypeCalculSE() != 202) {
                    res = String.valueOf(res) + "<p>ELS de d\u00e9compression du sol pour le cas de charge '" + c.getNom() + "'</p>";
                }
                if (!c.isVerifELSMobSol()) {
                    res = planDeCoupe.getOptions().getTypeCalculSE() != 202 ? String.valueOf(res) + "<p>ELS de mobilisation du sol pour le cas de cas de charge '" + c.getNom() + "'</p>" : String.valueOf(res) + "<p>Equilibre de portance pour le cas de cas de charge '" + c.getNom() + "'</p>";
                }
                if (!c.isVerifELUMobSol()) {
                    res = String.valueOf(res) + "<p>ELU de mobilisation du sol pour le cas de cas charge '" + c.getNom() + "'</p>";
                }
                if (!c.isVerifELUGlissement()) {
                    res = String.valueOf(res) + "<p>ELU de glissement pour le cas de cas charge '" + c.getNom() + "'</p>";
                }
                if (!c.isVerifELURenversement()) {
                    res = String.valueOf(res) + "<p>Etat limite ultime de renversement pour le cas de cas charge '" + c.getNom() + "'</p>";
                }
                ++currentCDC;
            }
            res = String.valueOf(res) + "</BLOCKQUOTE>";
        }
        return res;
    }

    private static String verifDetail(PlanDeCoupe planDeCoupe) {
        String res = "<p></p>";
        Vector lesSE = planDeCoupe.getLesSE();
        Vector vec = new Vector(planDeCoupe.getLesCDC().keySet());
        int nbCdc = planDeCoupe.getLesCDC().size();
        int currentCDC = 0;
        while (currentCDC < nbCdc) {
            StabiliteExterne stabExterne = (StabiliteExterne)lesSE.elementAt(currentCDC);
            String nom = (String)vec.elementAt(currentCDC);
            CasDeCharge c = planDeCoupe.getCdc(nom);
            int TypeJustification = planDeCoupe.getOptions().getTypeCalculSE();
            stabExterne.miseAJourResDetaille();
            res = String.valueOf(res) + "<b>Cas de charge " + c.getNom() + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">";
            res = planDeCoupe.getOptions().getTypeCalculSE() != 202 ? String.valueOf(res) + "<b>ELU de mobilisation du sol" : String.valueOf(res) + "<b>Equilibre au poin\u00e7onnement";
            TreeMap leResDetaille = stabExterne.getResDetailleELUMobSol();
            c.setVerifELUMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageDetaille(c, leResDetaille, 3) + "</BLOCKQUOTE>";
            res = TypeJustification != 202 ? String.valueOf(res) + "<b>ELU de renversement</b>" : String.valueOf(res) + "<b>Equilibre au renversement</b>";
            leResDetaille = stabExterne.getResDetailleELURenversement();
            c.setVerifELURenversement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageDetaille(c, leResDetaille, 4) + "</BLOCKQUOTE>";
            res = TypeJustification != 202 ? String.valueOf(res) + "<b>ELU de glissement</b>" : String.valueOf(res) + "<b>Equilibre au glissement</b>";
            leResDetaille = stabExterne.getResDetailleELUGlissement();
            c.setVerifELUGlissement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageDetaille(c, leResDetaille, 2) + "</BLOCKQUOTE>";
            if (TypeJustification != 202) {
                res = String.valueOf(res) + "<b>ELS de d\u00e9compression du sol</b>";
                if (c.getSituation() == 0 || c.getSituation() == 1 || c.getSituation() == 3 && c.isTypeEcoulement()) {
                    leResDetaille = stabExterne.getResDetailleELSDecompSol();
                    c.setVerifELSDecompSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
                    res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageDetaille(c, leResDetaille, 0) + "</BLOCKQUOTE>";
                } else {
                    res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">Pas de v\u00e9rification en situation " + c.toString().toLowerCase() + "</BLOCKQUOTE><p></p>";
                }
            }
            res = TypeJustification != 202 ? String.valueOf(res) + "<b>ELS de mobilisation du sol</b>" : String.valueOf(res) + "<b>Equilibre de portance</b>";
            if (c.getSituation() == 0 || c.getSituation() == 1 || c.getSituation() == 3 && c.isTypeEcoulement()) {
                leResDetaille = stabExterne.getResDetailleELSMobSol();
                c.setVerifELSMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
                res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageDetaille(c, leResDetaille, 1) + "</BLOCKQUOTE>";
            } else {
                res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">Pas de v\u00e9rification en situation " + c.toString().toLowerCase() + "</BLOCKQUOTE><p></p>";
            }
            res = String.valueOf(res) + "</BLOCKQUOTE>";
            ++currentCDC;
        }
        return res;
    }

    private static String verifExpert(PlanDeCoupe planDeCoupe) {
        String res = "<p></p>";
        Vector lesSE = planDeCoupe.getLesSE();
        Vector vec = new Vector(planDeCoupe.getLesCDC().keySet());
        int nbCdc = planDeCoupe.getLesCDC().size();
        int currentCDC = 0;
        while (currentCDC < nbCdc) {
            StabiliteExterne stabExterne = (StabiliteExterne)lesSE.elementAt(currentCDC);
            String nomCDC = (String)vec.elementAt(currentCDC);
            CasDeCharge c = planDeCoupe.getCdc(nomCDC);
            stabExterne.miseAJourResDetaille();
            int TypeJustification = planDeCoupe.getOptions().getTypeCalculSE();
            res = String.valueOf(res) + "<b>Cas de charge " + c.getNom() + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">";
            res = planDeCoupe.getOptions().getTypeCalculSE() != 202 ? String.valueOf(res) + "<b>ELU de mobilisation du sol</b>" : String.valueOf(res) + "<b>Equilibre au poin\u00e7onnement</b>";
            TreeMap leResDetaille = stabExterne.getResDetailleELUMobSol();
            c.setVerifELUMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageExpert(c, leResDetaille, 3) + "</BLOCKQUOTE>";
            res = TypeJustification != 202 ? String.valueOf(res) + "<b>ELU de renversement</b>" : String.valueOf(res) + "<b>Equilibre au renversement</b>";
            leResDetaille = stabExterne.getResDetailleELURenversement();
            c.setVerifELURenversement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageExpert(c, leResDetaille, 4) + "</BLOCKQUOTE>";
            res = TypeJustification != 202 ? String.valueOf(res) + "<b>ELU de glissement</b>" : String.valueOf(res) + "<b>Equilibre au glissement</b>";
            leResDetaille = stabExterne.getResDetailleELUGlissement();
            c.setVerifELUGlissement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageExpert(c, leResDetaille, 2) + "</BLOCKQUOTE>";
            if (TypeJustification != 202) {
                res = String.valueOf(res) + "<b>ELS de d\u00e9compression du sol</b>";
                if (c.getSituation() == 0 || c.getSituation() == 1 || c.getSituation() == 3 && c.isTypeEcoulement()) {
                    leResDetaille = stabExterne.getResDetailleELSDecompSol();
                    c.setVerifELSDecompSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
                    res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageExpert(c, leResDetaille, 0) + "</BLOCKQUOTE>";
                } else {
                    res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">Pas de v\u00e9rification en situation " + c.toString().toLowerCase() + "</BLOCKQUOTE>";
                }
            }
            res = TypeJustification != 202 ? String.valueOf(res) + "<b>ELS de mobilisation du sol</b>" : String.valueOf(res) + "<b>Equilibre de portance</b>";
            if (c.getSituation() == 0 || c.getSituation() == 1 || c.getSituation() == 3 && c.isTypeEcoulement()) {
                leResDetaille = stabExterne.getResDetailleELSMobSol();
                c.setVerifELSMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
                res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + DecoderResultats.DecodageExpert(c, leResDetaille, 1) + "</BLOCKQUOTE>";
            } else {
                res = String.valueOf(res) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">Pas de v\u00e9rification en situation " + c.toString().toLowerCase() + "</BLOCKQUOTE>";
            }
            res = String.valueOf(res) + "</BLOCKQUOTE>";
            ++currentCDC;
        }
        return res;
    }
}

