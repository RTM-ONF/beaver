/*
 * Decompiled with CFR 0.152.
 */
package Castor.GestionAffichage;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.Calcul.Projet;
import java.net.URL;
import java.util.TreeMap;
import java.util.Vector;

public class DecoderResultats {
    public static boolean isStabExtVerif(PlanDeCoupe planDeCoupe) {
        boolean pdcStable = true;
        Vector lesSE = planDeCoupe.getLesSE();
        Vector vec = new Vector(planDeCoupe.getLesCDC().keySet());
        int nbCdc = planDeCoupe.getLesCDC().size();
        int currentCDC = 0;
        while (currentCDC < nbCdc) {
            StabiliteExterne stabExterne = (StabiliteExterne)lesSE.elementAt(currentCDC);
            String nom = (String)vec.elementAt(currentCDC);
            CasDeCharge c = planDeCoupe.getCdc(nom);
            stabExterne.miseAJourResDetaille();
            TreeMap leResDetaille = stabExterne.getResDetailleELUMobSol();
            c.setVerifELUMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            pdcStable = pdcStable && c.isVerifELUMobSol();
            leResDetaille = stabExterne.getResDetailleELURenversement();
            c.setVerifELURenversement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            pdcStable = pdcStable && c.isVerifELURenversement();
            leResDetaille = stabExterne.getResDetailleELUGlissement();
            c.setVerifELUGlissement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            boolean bl = pdcStable = pdcStable && c.isVerifELUGlissement();
            if (c.getSituation() != 2 && (c.getSituation() != 3 || c.isTypeEcoulement())) {
                leResDetaille = stabExterne.getResDetailleELSDecompSol();
                c.setVerifELSDecompSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
                pdcStable = pdcStable && c.isVerifELSDecompSol();
                leResDetaille = stabExterne.getResDetailleELSMobSol();
                c.setVerifELSMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
                pdcStable = pdcStable && c.isVerifELSMobSol();
            }
            ++currentCDC;
        }
        return pdcStable;
    }

    public static String DecodageExpert(CasDeCharge leCDC, TreeMap h, int EtatLimite) {
        String s = "";
        String s2 = "";
        switch (EtatLimite) {
            case 0: {
                if (h != null) {
                    int typeCalcul = (Integer)h.get("Type de calcul Stabilite externe");
                    try {
                        if (leCDC.getSituation() != 2 && (leCDC.getSituation() != 3 || leCDC.isTypeEcoulement())) {
                            if (typeCalcul == 202) {
                                s = String.valueOf(s) + "<p>Pas de v\u00e9rification de l'ELS de d\u00e9compression du sol.</p>";
                                break;
                            }
                            s = String.valueOf(s) + "<p>Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol " + h.get("Gamma utilise") + ".</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9quilibre d\u00e9pend du pourcentage de sol comprim\u00e9.</p>";
                            s = String.valueOf(s) + "<p>Pourcentage sol comprim\u00e9 sous la fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage sol comprim\u00e9"), " %") + "</p>";
                            s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 sous la fondation requis: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage sol comprim\u00e9 requis"), " %") + "</p>";
                            s = String.valueOf(s) + "<p><b>Equilibre de d\u00e9compression du sol: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                            if (typeCalcul != 201) break;
                            boolean etatReglexcentriciteEls = new Boolean(h.get("Verification de l'\u00e9tat d'equilibre").toString());
                            boolean etatreglesolcomp = new Boolean(h.get("Verification de l'\u00e9tat de la regle sur le sol comprime").toString());
                            if (!etatReglexcentriciteEls) break;
                            if (etatreglesolcomp) {
                                s = String.valueOf(s) + "<p>La r\u00e8gle d'excentricit\u00e9 est v\u00e9rifi\u00e9e.</p>";
                                break;
                            }
                            s = String.valueOf(s) + "<p>La r\u00e8gle d'excentricit\u00e9 est v\u00e9rifi\u00e9e mais elle est moins p\u00e9nalisante que dans le Fascicule 62.</p>";
                            break;
                        }
                        s2 = leCDC.getSituation() == 2 ? "accidentelle" : "en cours de construction avec un \u00e9coulement de type lave";
                        s = String.valueOf(s) + "<p> Pas de calcul des ELS en situation " + s2 + ".</p>";
                    }
                    catch (Exception ex) {
                        ex.printStackTrace();
                        ex.getMessage();
                    }
                    break;
                }
                s2 = leCDC.getSituation() == 2 ? "accidentelle" : "en cours de construction avec un \u00e9coulement de type lave";
                s = String.valueOf(s) + "<p>Pas de calcul des ELS en situation " + s2 + ".</p>";
                break;
            }
            case 1: {
                if (h != null) {
                    int typeCalcul = (Integer)h.get("Type de calcul Stabilite externe");
                    try {
                        if (leCDC.getSituation() == 2 || leCDC.getSituation() == 3 && !leCDC.isTypeEcoulement()) break;
                        if (typeCalcul == 202) {
                            s = String.valueOf(s) + "<p>La v\u00e9rification n\u00e9cessite la v\u00e9rification de la r\u00e8gle d'excentricit\u00e9 et de la r\u00e8gle sur les contraintes admissibles.</p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante sollicitant la fondation : " + DecoderResultats.verifValidite((Double)h.get("Inclinaison Resultante Calc"), " \u00b0") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte de rupture du sol en fondation"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                            s = String.valueOf(s) + "<p>Abscisse du point d'application de la r\u00e9sultante: " + DecoderResultats.verifValidite((Double)h.get("Abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Valeur minimale de l'abscisse du point d'application de la r\u00e9sultante: " + DecoderResultats.verifValidite((Double)h.get("Valeur minimale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Valeur maximale de l'abscisse du point d'application de la r\u00e9sultante: " + DecoderResultats.verifValidite((Double)h.get("Valeur maximale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            if (new Double(h.get("RapportMaxAdmissibleSigmaMaxMin").toString()) != 0.0) {
                                s = String.valueOf(s) + "<p></P><P><U>Param\u00e8tres pour la v\u00e9rification du rapport des contraintes:</U></P>";
                                s = String.valueOf(s) + "<P>Contrainte minimum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma min"), " kPa") + "</P>";
                                s = String.valueOf(s) + "<P>Contrainte maximum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma max"), " kPa") + "</P>";
                                s = String.valueOf(s) + "<p>&#963<SUB>max</SUB> / &#963<SUB>min</SUB> maximum calcul\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Rapport Sigma Max/Min"), "") + "</p>";
                                double rapportSigmaMaxMin = new Double(h.get("Rapport Sigma Max/Min").toString());
                                double rapportSigmaMaxAdm = new Double(h.get("Rapport Sigma Max Admissible").toString());
                                boolean etatVerificationSigma = new Boolean(h.get("Verification de l'etat de verification de sigma").toString());
                                s = !etatVerificationSigma && rapportSigmaMaxMin > rapportSigmaMaxAdm ? String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: non v\u00e9rifi\u00e9; risque de tassement diff\u00e9rentiel</p>" : String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: v\u00e9rifi\u00e9</p>";
                            }
                        } else {
                            s = String.valueOf(s) + "<p>Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol satur\u00e9.</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9tat d'\u00e9quilibre d\u00e9pend de l'\u00e9tat de v\u00e9rification des contraintes.</p>";
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification de l'\u00e9tat des contraintes:</U></p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante sollicitant la fondation : " + DecoderResultats.verifValidite((Double)h.get("Inclinaison Resultante Calc"), " \u00b0") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte de rupture du sol en fondation"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle des contraintes: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de verification de sigma"), "") + "</P>";
                            if (typeCalcul == 201) {
                                if (new Double(h.get("RapportMaxAdmissibleSigmaMaxMin").toString()) != 0.0) {
                                    s = String.valueOf(s) + "<P><U>Param\u00e8tres pour la v\u00e9rification du rapport des contraintes:</U></P>";
                                    s = String.valueOf(s) + "<P>Contrainte minimum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma min"), " kPa") + "</P>";
                                    s = String.valueOf(s) + "<P>Contrainte maximum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma max"), " kPa") + "</P>";
                                    s = String.valueOf(s) + "<p>&#963<SUB>max</SUB> / &#963<SUB>min</SUB> maximum calcul\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Rapport Sigma Max/Min"), "") + "</p>";
                                    double rapportSigmaMaxMin = new Double(h.get("Rapport Sigma Max/Min").toString());
                                    double rapportSigmaMaxAdm = new Double(h.get("Rapport Sigma Max Admissible").toString());
                                    boolean etatVerificationSigma = new Boolean(h.get("Verification de l'etat de verification de sigma").toString());
                                    s = etatVerificationSigma && rapportSigmaMaxMin > rapportSigmaMaxAdm ? String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: non v\u00e9rifi\u00e9; risque de tassement diff\u00e9rentiel</p>" : String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: v\u00e9rifi\u00e9</p>";
                                }
                                s = String.valueOf(s) + "<P><U>Param\u00e8tres pour la v\u00e9rification de la r\u00e8gle d'excentricit\u00e9:</U></P>";
                                s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                                Double ratioMax = (Double)h.get("Pourcentage requis de sol comprim\u00e9");
                                s = String.valueOf(s) + "<p>Abscisse du point d'application de la r\u00e9sultante: " + DecoderResultats.verifValidite((Double)h.get("Abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                                s = String.valueOf(s) + "<p>Abcisse point de passage r\u00e9sultante minimum admissible: " + DecoderResultats.verifValidite((Double)h.get("Valeur minimale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                                s = String.valueOf(s) + "<p>Abcisse point de passage r\u00e9sultante maximum admissible: " + DecoderResultats.verifValidite((Double)h.get("Valeur maximale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                                s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                            }
                        }
                        s = String.valueOf(s) + "<p>Contrainte tangentielle sol-fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte tangentielle solfondation"), " kPa") + "</p>";
                        s = String.valueOf(s) + "<p><b>Equilibre de mobilisation du sol: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                    }
                    catch (Exception ex) {
                        ex.printStackTrace();
                        ex.getMessage();
                    }
                    break;
                }
                s2 = leCDC.getSituation() == 2 ? "accidentelle" : "en cours de construction avec un \u00e9coulement de type lave ";
                s = String.valueOf(s) + "<p>Pas de calcul des ELS en situation " + s2 + ".</p>";
                break;
            }
            case 2: {
                if (h == null) break;
                try {
                    s = String.valueOf(s) + "Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol " + h.get("Gamma utilise") + ".</p>";
                    s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante de calcul: " + DecoderResultats.verifValidite((Double)h.get("Inclinaison de la r\u00e9sultante de calcul"), " \u00b0") + "</p>";
                    s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante admissible: " + DecoderResultats.verifValidite((Double)h.get("Inclinaison de la r\u00e9sultante admissible"), " \u00b0") + "</p>";
                    s = String.valueOf(s) + "<p><b>Equilibre de glissement: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                }
                catch (Exception e) {
                    e.printStackTrace();
                    e.getMessage();
                }
                break;
            }
            case 3: {
                if (h == null) break;
                int typeCalcul = (Integer)h.get("Type de calcul Stabilite externe");
                try {
                    switch (typeCalcul) {
                        case 200: {
                            s = String.valueOf(s) + "<p>Les calculs sont effectu\u00e9s avec le poids volumique du sol satur\u00e9.</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9tat d'\u00e9quilibre d\u00e9pend uniquement de l'\u00e9tat de v\u00e9rification des contraintes.</p>";
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification de l'\u00e9tat des contraintes:</U></p>";
                            s = String.valueOf(s) + "Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante sollicitant la fondation : " + DecoderResultats.verifValidite((Double)h.get("Inclinaison Resultante Calc"), " \u00b0") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte admissible en fondation"), " kPa") + "</p>";
                            break;
                        }
                        case 201: {
                            s = String.valueOf(s) + "<p>Les calculs sont effectu\u00e9s avec le poids volumique du sol satur\u00e9.</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9tat d'\u00e9quilibre d\u00e9pend de l'\u00e9tat de v\u00e9rification des contraintes et de l'\u00e9tat de la r\u00e8gle d'excentricit\u00e9.</p>";
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification de l'\u00e9tat des contraintes:</U></p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante sollicitant la fondation : " + DecoderResultats.verifValidite((Double)h.get("Inclinaison Resultante Calc"), " \u00b0") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte admissible en fondation"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle des contraintes: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de verification de sigma"), "") + "</p>";
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification de la r\u00e8gle d'excentricit\u00e9:</U></p>";
                            s = String.valueOf(s) + "Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                            s = String.valueOf(s) + "<p>Excentricit\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Excentricite"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Abscisse du point de passage de la r\u00e9sultante: " + DecoderResultats.verifValidite((Double)h.get("Abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Abscisse du point de passage de la r\u00e9sultante minimum admissible: " + DecoderResultats.verifValidite((Double)h.get("Valeur minimale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Abscisse du point de passage de la r\u00e9sultante maximum admissible: " + DecoderResultats.verifValidite((Double)h.get("Valeur maximale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                            if (new Double(h.get("RapportMaxAdmissibleSigmaMaxMin").toString()) == 0.0) break;
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification du rapport des contraintes:</U></p>";
                            s = String.valueOf(s) + "<p>Contrainte minimum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma min"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte maximum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma max"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>&#963<SUB>max</SUB> / &#963<SUB>min</SUB> maximum calcul\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Rapport contrainte maxi/contrainte mini"), "") + "</p>";
                            boolean verif = new Boolean(h.get("Verification de l'etat de la regle de rapport Sigma").toString());
                            if (verif) {
                                s = String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: v\u00e9rifi\u00e9</p>";
                                break;
                            }
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: non v\u00e9rifi\u00e9 ; risque de tassement diff\u00e9rentiel</p>";
                            break;
                        }
                        case 202: {
                            s = String.valueOf(s) + "<p>Les calculs sont effectu\u00e9s avec le poids volumique du sol humide.</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9tat d'\u00e9quilibre d\u00e9pend de l'\u00e9tat de v\u00e9rification des contraintes et de l'\u00e9tat de la r\u00e8gle d'excentricit\u00e9.</p>";
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification de l'\u00e9tat des contraintes:</U></p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante sollicitant la fondation : " + DecoderResultats.verifValidite((Double)h.get("Inclinaison Resultante Calc"), " \u00b0") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte admissible en fondation"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle des contraintes: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de verification de sigma"), "") + "</p>";
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification de la r\u00e8gle d'excentricit\u00e9:</U></p>";
                            s = String.valueOf(s) + "Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                            s = String.valueOf(s) + "<p>Excentricit\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Excentricite"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Abscisse du point de passage de la r\u00e9sultante: " + DecoderResultats.verifValidite((Double)h.get("Abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Abscisse du point de passage de la r\u00e9sultante minimum admissible: " + DecoderResultats.verifValidite((Double)h.get("Valeur minimale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Abscisse du point de passage de la r\u00e9sultante maximum admissible: " + DecoderResultats.verifValidite((Double)h.get("Valeur maximale de l'abscisse du point d'application de la r\u00e9sultante"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                            if (new Double(h.get("RapportMaxAdmissibleSigmaMaxMin").toString()) == 0.0) break;
                            s = String.valueOf(s) + "<p><U>Param\u00e8tres pour la v\u00e9rification du rapport des contraintes:</U></p>";
                            s = String.valueOf(s) + "<p>Contrainte minimum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma min"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte maximum calcul\u00e9e: " + DecoderResultats.verifValidite((Double)h.get("sigma max"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>&#963<SUB>max</SUB> / &#963<SUB>min</SUB> maximum calcul\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Rapport contrainte maxi/contrainte mini"), "") + "</p>";
                            boolean verif2 = new Boolean(h.get("Verification de l'etat de la regle de rapport Sigma").toString());
                            s = verif2 ? String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: v\u00e9rifi\u00e9</p>" : String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: non v\u00e9rifi\u00e9 ; risque de tassement diff\u00e9rentiel</p>";
                        }
                    }
                    s = String.valueOf(s) + "<p>Contrainte tangentielle sol-fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte tangentielle solfondation"), " kPa") + "</p>";
                    s = String.valueOf(s) + "<p><b>Equilibre de mobilisation du sol: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                }
                catch (NullPointerException e) {
                    e.printStackTrace();
                    e.getMessage();
                }
                break;
            }
            case 4: {
                if (h == null) break;
                try {
                    if ((Integer)h.get("Type de calcul Stabilite externe") == 202) {
                        s = String.valueOf(s) + "<p>L'\u00e9quilibre d\u00e9pend des moments:</p>";
                        s = String.valueOf(s) + "<p>Moment de renversement: " + DecoderResultats.verifValidite((Double)h.get("Moment de renversement"), " kN.m") + "</p>";
                        s = String.valueOf(s) + "<p>Moment stabilisateur: " + DecoderResultats.verifValidite((Double)h.get("Moment stabilisateur"), " kN.m") + "</p>";
                    } else {
                        s = String.valueOf(s) + "<p>Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol " + h.get("Gamma utilise") + ".</p>";
                        s = String.valueOf(s) + "<p>L'\u00e9quilibre d\u00e9pend du pourcentage de sol comprim\u00e9.</p>";
                        s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 sous la fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                        s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 sous la fondation requis: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage requis de sol comprime"), " %") + "</p>";
                        s = String.valueOf(s) + "<p>Abcissse du point d'application de la r\u00e9sultante: " + DecoderResultats.verifValidite((Double)h.get("Abcissse du point d'application de la resultante"), " m") + "</p>";
                    }
                    s = String.valueOf(s) + "<p><b>Equilibre de renversement: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                    break;
                }
                catch (NullPointerException e) {
                    e.printStackTrace();
                    e.getMessage();
                }
            }
        }
        return s;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String DecodageDetaille(CasDeCharge leCDC, TreeMap h, int EtatLimite) {
        String s = "";
        String s2 = "";
        switch (EtatLimite) {
            case 0: {
                if (h != null) {
                    int typeCalcul = (Integer)h.get("Type de calcul Stabilite externe");
                    try {
                        if (leCDC.getSituation() != 2 && (leCDC.getSituation() != 3 || leCDC.isTypeEcoulement())) {
                            if (typeCalcul == 202) {
                                s = String.valueOf(s) + "<p>Pas de v\u00e9rification de l'ELS de d\u00e9compression du sol </p>";
                                return String.valueOf(s) + "<p></p>";
                            } else {
                                s = String.valueOf(s) + "<p>Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol." + h.get("Gamma utilise") + "</p>";
                                s = String.valueOf(s) + "<p>L'\u00e9quilibre d\u00e9pend du pourcentage de sol comprim\u00e9.</p>";
                                s = String.valueOf(s) + "<p>Pourcentage sol comprim\u00e9 sous la fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage sol comprim\u00e9"), " %") + "</p>";
                                if (typeCalcul != 200) {
                                    boolean etatReglexcentriciteEls = new Boolean(h.get("Verification de l'etat d'equilibre").toString());
                                    boolean etatreglesolcomp = new Boolean(h.get("Verification de l'etat de la regle sur le sol comprime").toString());
                                    if (etatReglexcentriciteEls) {
                                        s = etatreglesolcomp ? String.valueOf(s) + "<p>La r\u00e8gle d'excentricit\u00e9 est v\u00e9rifi\u00e9e.</p>" : String.valueOf(s) + "<p>La r\u00e8gle d'excentricit\u00e9 est v\u00e9rifi\u00e9e mais elle est moins p\u00e9nalisante que dans le Fascicule 62.</p>";
                                    }
                                }
                                s = String.valueOf(s) + "<p><b>Equilibre de d\u00e9compression du sol: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                            }
                            return String.valueOf(s) + "<p></p>";
                        }
                        s2 = leCDC.getSituation() == 2 ? "Accidentelle" : "En cours de construction avec un \u00e9coulement de type lave";
                        s = String.valueOf(s) + "<p> Pas de calcul des ELS en situation " + s2 + "</p>";
                        return String.valueOf(s) + "<p></p>";
                    }
                    catch (Exception ex) {
                        ex.printStackTrace();
                        ex.getMessage();
                    }
                    return String.valueOf(s) + "<p></p>";
                }
                s2 = leCDC.getSituation() == 2 ? "Accidentelle" : "En cours de construction avec un \u00e9coulement de type lave";
                s = String.valueOf(s) + "<p>Pas de calcul des ELS en situation " + s2 + "</p>";
                return String.valueOf(s) + "<p></p>";
            }
            case 1: {
                if (h != null) {
                    int typeCalcul = (Integer)h.get("Type de calcul Stabilite externe");
                    try {
                        if (leCDC.getSituation() == 2) return String.valueOf(s) + "<p></p>";
                        if (leCDC.getSituation() == 3) {
                            if (!leCDC.isTypeEcoulement()) return String.valueOf(s) + "<p></p>";
                        }
                        if (typeCalcul == 202) {
                            s = String.valueOf(s) + "<p>La v\u00e9rification n\u00e9cessite la v\u00e9rification de la r\u00e8gle d'excentricit\u00e9 et de la r\u00e8gle sur les contraintes admissibles.</p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte de rupture du sol en fondation"), "kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                            double rapportMaxSigmaMaxMin = new Double(h.get("RapportMaxAdmissibleSigmaMaxMin").toString());
                            if (rapportMaxSigmaMaxMin != 0.0) {
                                double rapportSigmaMaxMin = new Double(h.get("Rapport Sigma Max/Min").toString());
                                double rapportSigmaMaxAdm = new Double(h.get("Rapport Sigma Max Admissible").toString());
                                boolean etatVerificationSigma = new Boolean(h.get("Verification de l'etat de verification de sigma").toString());
                                s = !etatVerificationSigma && rapportSigmaMaxMin > rapportSigmaMaxAdm ? String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: non v\u00e9rifi\u00e9; risque de tassement diff\u00e9rentiel</p>" : String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: v\u00e9rifi\u00e9</p>";
                            }
                        } else {
                            s = String.valueOf(s) + "<p>Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol satur\u00e9.</p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte de rupture du sol en fondation"), " kPa") + "</p>";
                            if (typeCalcul == 201) {
                                s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                                Double ratioMax = (Double)h.get("Pourcentage requis de sol comprim\u00e9");
                                if (ratioMax == 100.0) {
                                    s = String.valueOf(s) + "<p>Etat de v\u00e9rification de sigma: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de verification de sigma"), "") + "</p>";
                                }
                                s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                                double rapportSigmaMaxMin = new Double(h.get("Rapport Sigma Max/Min").toString());
                                double rapportSigmaMaxAdm = new Double(h.get("Rapport Sigma Max Admissible").toString());
                                boolean etatVerificationSigma = new Boolean(h.get("Verification de l'etat de verification de sigma").toString());
                                s = !etatVerificationSigma && rapportSigmaMaxMin > rapportSigmaMaxAdm ? String.valueOf(s) + "<p>Attention, risque de tassement!</p>" : String.valueOf(s) + "<p>L'\u00e9tat est v\u00e9rifi\u00e9 sans risque de tassement.</p>";
                            }
                        }
                        s = String.valueOf(s) + "<p>Contrainte tangentielle sol-fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte tangentielle solfondation"), " kPa") + "</p>";
                        s = String.valueOf(s) + "<p><b>Equilibre de mobilisation du sol: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                        return String.valueOf(s) + "<p></p>";
                    }
                    catch (Exception ex) {
                        ex.printStackTrace();
                        ex.getMessage();
                    }
                    return String.valueOf(s) + "<p></p>";
                } else {
                    s2 = leCDC.getSituation() == 2 ? "Accidentelle" : "En cours de construction avec un \u00e9coulement de type lave";
                    s = String.valueOf(s) + "<p>Pas de calcul des ELS en situation " + s2 + "</p>";
                }
                return String.valueOf(s) + "<p></p>";
            }
            case 2: {
                if (h == null) return String.valueOf(s) + "<p></p>";
                try {
                    s = String.valueOf(s) + "Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol " + h.get("Gamma utilise") + ".</p>";
                    s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante de calcul: " + DecoderResultats.verifValidite((Double)h.get("Inclinaison de la r\u00e9sultante de calcul"), " \u00b0") + "</p>";
                    s = String.valueOf(s) + "<p>Inclinaison de la r\u00e9sultante admissible: " + DecoderResultats.verifValidite((Double)h.get("Inclinaison de la r\u00e9sultante admissible"), " \u00b0") + "</p>";
                    s = String.valueOf(s) + "<p><b>Equilibre de glissement: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                    return String.valueOf(s) + "<p></p>";
                }
                catch (Exception e) {
                    e.printStackTrace();
                    e.getMessage();
                }
                return String.valueOf(s) + "<p></p>";
            }
            case 3: {
                if (h == null) return String.valueOf(s) + "<p></p>";
                int typeCalcul = (Integer)h.get("Type de calcul Stabilite externe");
                try {
                    switch (typeCalcul) {
                        case 200: {
                            s = String.valueOf(s) + "<p>Les calculs sont effectu\u00e9s avec le poids volumique du sol satur\u00e9.</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9tat d'\u00e9quilibre d\u00e9pend uniquement de l'\u00e9tat de v\u00e9rification des contraintes.</p>";
                            s = String.valueOf(s) + "<p></p><p><U>Param\u00e8tres pour la v\u00e9rification de l'\u00e9tat des contraintes:</U></p>";
                            s = String.valueOf(s) + "Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte admissible en fondation"), " kPa") + "</p>";
                            break;
                        }
                        case 201: {
                            s = String.valueOf(s) + "<p>Les calculs sont effectu\u00e9s avec le poids volumique du sol satur\u00e9.</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9tat d'\u00e9quilibre d\u00e9pend de l'\u00e9tat de v\u00e9rification des contraintes et de l'\u00e9tat de la r\u00e8gle d'excentricit\u00e9.</p>";
                            s = String.valueOf(s) + "<p></p><p><U>Param\u00e8tres pour la v\u00e9rification de l'\u00e9tat des contraintes:</U></p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte admissible en fondation"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle des contraintes: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de verification de sigma"), "") + "</p>";
                            s = String.valueOf(s) + "<p></p><p><U>Param\u00e8tres pour la v\u00e9rification de la r\u00e8gle d'excentricit\u00e9:</U></p>";
                            s = String.valueOf(s) + "Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                            s = String.valueOf(s) + "<p>Excentricit\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Excentricite"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle de rapport Sigma"), "") + "</p>";
                            break;
                        }
                        case 202: {
                            s = String.valueOf(s) + "<p>Les calculs sont effectu\u00e9s avec le poids volumique du sol humide.</p>";
                            s = String.valueOf(s) + "<p>L'\u00e9tat d'\u00e9quilibre d\u00e9pend de l'\u00e9tat de v\u00e9rification des contraintes et de l'\u00e9tat de la r\u00e8gle d'excentricit\u00e9.</p>";
                            s = String.valueOf(s) + "<p></p><p><U>Param\u00e8tres pour la v\u00e9rification de l'\u00e9tat des contraintes:</U></p>";
                            s = String.valueOf(s) + "<p>Contrainte de r\u00e9f\u00e9rence: " + DecoderResultats.verifValidite((Double)h.get("Contrainte (verticale) de r\u00e9f\u00e9rence"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p>Contrainte admissible en fondation: " + DecoderResultats.verifValidite((Double)h.get("Contrainte admissible en fondation"), " kPa") + "</p>";
                            s = String.valueOf(s) + "<p></p><p><U>Param\u00e8tres pour la v\u00e9rification de la r\u00e8gle d'excentricit\u00e9:</U></p>";
                            s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 en fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                            s = String.valueOf(s) + "<p>Excentricit\u00e9: " + DecoderResultats.verifValidite((Double)h.get("Excentricite"), " m") + "</p>";
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle d'excentricit\u00e9: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle d'excentricite"), "") + "</p>";
                            if (new Double(h.get("RapportMaxAdmissibleSigmaMaxMin").toString()) == 0.0) break;
                            s = String.valueOf(s) + "<p>Etat de la r\u00e8gle sur le rapport des contraintes: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat de la regle de rapport Sigma"), "") + "</p>";
                        }
                    }
                    s = String.valueOf(s) + "<p><b>Equilibre de mobilisation du sol: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                    return String.valueOf(s) + "<p></p>";
                }
                catch (NullPointerException e) {
                    e.printStackTrace();
                    e.getMessage();
                }
                return String.valueOf(s) + "<p></p>";
            }
            case 4: {
                if (h == null) return String.valueOf(s) + "<p></p>";
                try {
                    if ((Integer)h.get("Type de calcul Stabilite externe") == 202) {
                        s = String.valueOf(s) + "<p>L'\u00e9quilibre d\u00e9pend des moments:</p>";
                        s = String.valueOf(s) + "<p>Moment de renversement: " + DecoderResultats.verifValidite((Double)h.get("Moment de renversement"), " kN.m") + "</p>";
                        s = String.valueOf(s) + "<p>Moment stabilisateur: " + DecoderResultats.verifValidite((Double)h.get("Moment stabilisateur"), " kN.m") + "</p>";
                    } else {
                        s = String.valueOf(s) + "<p>Les r\u00e9sultats sont issus des calculs effectu\u00e9s avec le poids volumique du sol " + h.get("Gamma utilise") + ".</p>";
                        s = String.valueOf(s) + "<p>L'\u00e9quilibre d\u00e9pend du pourcentage de sol comprim\u00e9.</p>";
                        s = String.valueOf(s) + "<p>Pourcentage de sol comprim\u00e9 sous la fondation: " + DecoderResultats.verifValidite((Double)h.get("Pourcentage de sol comprime en fondation"), " %") + "</p>";
                    }
                    s = String.valueOf(s) + "<p><b>Equilibre de renversement: " + DecoderResultats.verifValidite((Boolean)h.get("Verification de l'etat d'equilibre"), "") + "</b></p>";
                    return String.valueOf(s) + "<p></p>";
                }
                catch (NullPointerException e) {
                    e.printStackTrace();
                    e.getMessage();
                }
                return String.valueOf(s) + "<p></p>";
            }
        }
        return s;
    }

    public static String verifValidite(Object o, String unite) {
        if (o == null) {
            return "Valeur non calcul\u00e9e avec les donn\u00e9es saisies";
        }
        if (o instanceof Double) {
            if (((Double)o).isNaN()) {
                return "Erreur : division par z\u00e9ro";
            }
            if (((Double)o).isInfinite()) {
                return "Erreur : valeur infinie";
            }
            return DecoderResultats.fairePuissance(o, unite);
        }
        if (o instanceof Integer) {
            return new OptionsDeCalcul().toString((Integer)o);
        }
        if (o instanceof Boolean) {
            if (((Boolean)o).booleanValue()) {
                return " v\u00e9rifi\u00e9";
            }
            return " non v\u00e9rifi\u00e9";
        }
        return String.valueOf(o.toString()) + unite;
    }

    public static String verifValiditeTableau(Object o) {
        if (o == null) {
            return "pas calcul\u00e9";
        }
        if (o instanceof Double && ((Double)o).isNaN()) {
            return "div. par z\u00e9ro";
        }
        if (o instanceof Double && ((Double)o).isInfinite()) {
            return "infini";
        }
        if (o instanceof Integer) {
            return new OptionsDeCalcul().toString((Integer)o);
        }
        return o.toString();
    }

    private static String fairePuissance(Object valeur, String unite) {
        double val1 = (Double)valeur;
        double val = Math.abs(val1);
        if (val != 0.0) {
            if (val >= 1000000.0) {
                if (unite.startsWith(" M")) {
                    unite = unite.substring(2);
                    unite = " T" + unite;
                } else if (unite.startsWith(" k")) {
                    unite = unite.substring(2);
                    unite = " G" + unite;
                } else {
                    unite = unite.substring(1);
                    unite = " M" + unite;
                }
                val1 /= 1000000.0;
            } else if (val >= 1000.0) {
                if (unite.startsWith(" G")) {
                    unite = unite.substring(2);
                    unite = " T" + unite;
                } else if (unite.startsWith(" M")) {
                    unite = unite.substring(2);
                    unite = " G" + unite;
                } else if (unite.startsWith(" k")) {
                    unite = unite.substring(2);
                    unite = " M" + unite;
                } else {
                    unite = " k" + unite;
                }
                val1 /= 1000.0;
            } else if (val <= 0.001 && val > 1.0E-6) {
                if (unite.startsWith(" G")) {
                    unite = unite.substring(2);
                    unite = " M" + unite;
                } else if (unite.startsWith(" M")) {
                    unite = unite.substring(2);
                    unite = " k" + unite;
                } else if (unite.startsWith(" k")) {
                    unite = unite.substring(2);
                } else {
                    unite = unite.substring(1);
                    unite = " m" + unite;
                }
                val1 *= 1000.0;
            } else if (val <= 1.0E-6) {
                if (unite.startsWith(" G")) {
                    unite = unite.substring(2);
                    unite = " k" + unite;
                } else if (unite.startsWith(" M")) {
                    unite = unite.substring(2);
                } else if (unite.startsWith(" k")) {
                    unite = unite.substring(2);
                    unite = " m" + unite;
                } else {
                    unite = unite.substring(1);
                    unite = " \u00b5" + unite;
                }
                val1 *= 1000000.0;
            }
        }
        return String.valueOf(val1) + unite;
    }

    public static String afficherErreur(PlanDeCoupe lePlanDeCoupe, TreeMap liste) {
        String listeErreurs = "";
        Vector listeCDC = new Vector(lePlanDeCoupe.getLesCDC().values());
        int j = 0;
        while (j < listeCDC.size()) {
            CasDeCharge casDeCharge = (CasDeCharge)listeCDC.get(j);
            if (liste.containsKey(casDeCharge.getNom())) {
                listeErreurs = String.valueOf(listeErreurs) + "Cas de charge : " + casDeCharge.getNom() + "\n";
                listeErreurs = String.valueOf(listeErreurs) + liste.get(casDeCharge.getNom()) + "\n\n";
            }
            ++j;
        }
        return listeErreurs;
    }

    public static String afficheDebutResultat(URL Logo, Projet projet, PlanDeCoupe planDeCoupe, String typeStabilite, String typeResultat) {
        String espace = "&nbsp;";
        String sautDeLignes = "<p></p><p></p>";
        String result = "<HTML><table><tr><td width=\"30%\"><IMG SRC='" + Logo + "' align=\"center\" hspace='20' width='50' height='53'></td>";
        result = String.valueOf(result) + "<TD width=\"35%\"></TD>";
        result = String.valueOf(result) + "<td width=\"80%\"><p align='center'><B>Projet : </B>" + projet.getNom() + "</P>";
        result = String.valueOf(result) + "<p align = \"center\"><b>" + typeStabilite + "</p>";
        result = String.valueOf(result) + "<p align = \"center\"><b>Note de calcul " + typeResultat + "</p></td></tr></table>";
        result = String.valueOf(result) + "<P><b>Nom du plan de coupe: </b>" + planDeCoupe.getNom() + "</P>";
        result = String.valueOf(result) + "<P>Date de saisie des donn\u00e9es de la coupe: " + planDeCoupe.getDateSaisie() + "</P>";
        if (typeStabilite.compareTo("Comparaison de structure pour la stabilit\u00e9 externe") == 0) {
            String structureComp = planDeCoupe.getTypeStructure() == 0 ? "Poids" : "Autostable";
            result = String.valueOf(result) + "<b>Comparaison du plan de coupe </B>" + planDeCoupe.getStructure() + " <B>avec un plan de coupe </B>" + structureComp;
        } else {
            result = String.valueOf(result) + "<p><b>Structure du plan de coupe: </b>" + planDeCoupe.getStructure() + "</p>";
        }
        result = String.valueOf(result) + "<p></p><p><b>Options de calcul: </p>";
        result = typeStabilite.compareTo("V\u00e9rification de la stabilit\u00e9 externe") == 0 ? String.valueOf(result) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + planDeCoupe.getOptions().getDonnees(false) + "</BLOCKQUOTE>" : String.valueOf(result) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \">" + planDeCoupe.getOptions().getDonnees(true) + "</BLOCKQUOTE>";
        result = String.valueOf(result) + "<p><b>Date des calculs: </b>" + planDeCoupe.getDateCalcul() + "</p>";
        return result;
    }
}

