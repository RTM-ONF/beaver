/*
 * Decompiled with CFR 0.152.
 */
package Castor.GestionAffichage;

import Castor.Calcul.Actions.SI.ELSFrottement;
import Castor.Calcul.Actions.SI.ELSReduction;
import Castor.Calcul.Actions.SI.ELUFrottement;
import Castor.Calcul.Actions.SI.ELUPoutresClassiques;
import Castor.Calcul.Actions.SI.ELUReduction;
import Castor.Calcul.Actions.SI.StabiliteInterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import Castor.GestionAffichage.AffStabExterne;
import java.util.Collection;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;

public class AffStabInterne {
    private static String sautDeLignes = "<p></p><p></p>";

    public AffStabInterne() {
        try {
            this.jbInit();
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static String affResSynth(PlanDeCoupe planDeCoupe) {
        String res = AffStabExterne.verifStabExterne(planDeCoupe, 2);
        res = String.valueOf(res) + AffStabInterne.afficheSectionsCoupe(planDeCoupe);
        if (!planDeCoupe.getSectionsVoile().isEmpty()) {
            res = String.valueOf(res) + "<p></p><p><B><U><FONTSIZE=+4>Sections du voile :</FONT></U></B></P>";
            res = String.valueOf(res) + AffStabInterne.afficheEluElsSynth(planDeCoupe, 0);
        }
        if (!planDeCoupe.getSectionsBavolet().isEmpty()) {
            res = String.valueOf(res) + "<p></p><p><B><U><FONTSIZE=+4>Sections du bavolet :</FONT></U></B></P>";
            res = String.valueOf(res) + AffStabInterne.afficheEluElsSynth(planDeCoupe, 2);
        }
        if (!planDeCoupe.getSectionsTalon().isEmpty()) {
            res = String.valueOf(res) + "<p></p><p><B><U><FONTSIZE=+4>Sections du talon :</FONT></U></B></P>";
            res = String.valueOf(res) + AffStabInterne.afficheEluElsSynth(planDeCoupe, 1);
        }
        res = String.valueOf(res) + sautDeLignes + "<P><B>Les trois tableaux pr\u00e9sent\u00e9s dans les pages suivantes d\u00e9taillent les sections d'acier calcul\u00e9es pour chaque section de coupe (voile, bavolet puis talon).</B></P></td></tr></HTML>";
        return res;
    }

    public static String affResExpert(PlanDeCoupe planDeCoupe) {
        String res = AffStabExterne.verifStabExterne(planDeCoupe, 2);
        res = String.valueOf(res) + AffStabInterne.afficheSectionsCoupe(planDeCoupe);
        if (!planDeCoupe.getSectionsVoile().isEmpty()) {
            res = String.valueOf(res) + "<p></p><p><B><U><FONTSIZE=+4>Sections du voile :</FONT></U></B></P>";
            res = String.valueOf(res) + AffStabInterne.afficheEluElsExp(planDeCoupe, 0);
        }
        if (!planDeCoupe.getSectionsBavolet().isEmpty()) {
            res = String.valueOf(res) + "<p></p><p><B><U><FONTSIZE=+4>Sections du bavolet :</FONT></U></B></P>";
            res = String.valueOf(res) + AffStabInterne.afficheEluElsExp(planDeCoupe, 2);
        }
        if (!planDeCoupe.getSectionsTalon().isEmpty()) {
            res = String.valueOf(res) + "<p></p><p><B><U><FONTSIZE=+4>Sections du talon :</FONT></U></B></P>";
            res = String.valueOf(res) + AffStabInterne.afficheEluElsExp(planDeCoupe, 1);
        }
        res = String.valueOf(res) + sautDeLignes + "<P><B>Les trois tableaux pr\u00e9sent\u00e9s dans les pages suivantes d\u00e9taillent les sections d'acier calcul\u00e9es pour chaque section de coupe (voile, bavolet puis talon).</B></P></td></tr></HTML>";
        return res;
    }

    private static String afficheSectionsCoupe(PlanDeCoupe planDeCoupe) {
        int i;
        String resultSection = "<p></p><TABLE cellspacing=\"0\" cellpadding=\"0\"><TH>Sections de coupe :</TH>";
        resultSection = String.valueOf(resultSection) + "<tr><TD>Sections du voile : </TD><TD>";
        if (!planDeCoupe.getSectionsVoile().isEmpty()) {
            i = 0;
            while (i < planDeCoupe.getSectionsVoile().size() - 1) {
                resultSection = String.valueOf(resultSection) + FormatDonnee.FormatDouble(new Double(planDeCoupe.getSectionsVoile().get(i).toString())) + " m, ";
                ++i;
            }
            resultSection = String.valueOf(resultSection) + FormatDonnee.FormatDouble(new Double(planDeCoupe.getSectionsVoile().get(planDeCoupe.getSectionsVoile().size() - 1).toString())) + " m.</TD></TR>";
        } else {
            resultSection = String.valueOf(resultSection) + "aucune section d\u00e9finie.</TD></TR>";
        }
        resultSection = String.valueOf(resultSection) + "<tr><TD>Sections du bavolet : </TD>";
        if (!planDeCoupe.getSectionsBavolet().isEmpty()) {
            i = 0;
            while (i < planDeCoupe.getSectionsBavolet().size() - 1) {
                resultSection = String.valueOf(resultSection) + FormatDonnee.FormatDouble(new Double(planDeCoupe.getSectionsBavolet().get(i).toString())) + " m, ";
                ++i;
            }
            resultSection = String.valueOf(resultSection) + FormatDonnee.FormatDouble(new Double(planDeCoupe.getSectionsBavolet().get(planDeCoupe.getSectionsBavolet().size() - 1).toString())) + " m.</TD></TR>";
        } else {
            resultSection = String.valueOf(resultSection) + "aucune section d\u00e9finie.</TD></TR>";
        }
        resultSection = String.valueOf(resultSection) + "<tr><TD>Sections du talon : </TD>";
        if (!planDeCoupe.getSectionsTalon().isEmpty()) {
            i = 0;
            while (i < planDeCoupe.getSectionsTalon().size() - 1) {
                resultSection = String.valueOf(resultSection) + FormatDonnee.FormatDouble(new Double(planDeCoupe.getSectionsTalon().get(i).toString())) + " m, ";
                ++i;
            }
            resultSection = String.valueOf(resultSection) + FormatDonnee.FormatDouble(new Double(planDeCoupe.getSectionsTalon().get(planDeCoupe.getSectionsTalon().size() - 1).toString())) + " m.</TD></TR>";
        } else {
            resultSection = String.valueOf(resultSection) + "aucune section d\u00e9finie.</TD></TR>";
        }
        resultSection = String.valueOf(resultSection) + "</TABLE> ";
        return resultSection;
    }

    private static String afficheEluElsSynth(PlanDeCoupe planDeCoupe, int codeSection) {
        double section = 0.0;
        String resultEL = "";
        String espace = "&nbsp;";
        String espace4 = "&nbsp;&nbsp;&nbsp;&nbsp;";
        Vector sections = new Vector();
        switch (codeSection) {
            case 0: {
                sections = planDeCoupe.getSectionsVoile();
                break;
            }
            case 1: {
                sections = planDeCoupe.getSectionsTalon();
                break;
            }
            case 2: {
                sections = planDeCoupe.getSectionsBavolet();
                break;
            }
        }
        if (!sections.isEmpty()) {
            Collection listeCDC = planDeCoupe.getLesCDC().values();
            int k = 0;
            while (k < sections.size()) {
                resultEL = String.valueOf(resultEL) + "<P>" + espace + "* <B>Section d'ordonn\u00e9e " + FormatDonnee.FormatDouble(new Double(sections.get(k).toString())) + " m :</B></P>";
                int j = 0;
                CasDeCharge cdcSectionRetenue = new CasDeCharge();
                Iterator it1 = listeCDC.iterator();
                if (it1.hasNext()) {
                    cdcSectionRetenue = (CasDeCharge)it1.next();
                }
                double sectionMax = 0.0;
                double sectionMin = 0.0;
                double sectionSupMax = 0.0;
                double sectionInfMax = 0.0;
                double armatSupMax = 0.0;
                double armatInfMax = 0.0;
                Hashtable resultRetenu = new Hashtable();
                StabiliteInterne stabInterne = (StabiliteInterne)planDeCoupe.getLesSI().get(j);
                switch (codeSection) {
                    case 0: {
                        resultRetenu = (Hashtable)stabInterne.getResDetailleVoile().get(planDeCoupe.getSectionsVoile().get(k));
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            sectionMax = new Double(resultRetenu.get("Section1").toString());
                            sectionMin = new Double(resultRetenu.get("Section2").toString());
                            break;
                        }
                        if (new Double(resultRetenu.get("Section1").toString()) != 0.0) {
                            sectionSupMax = new Double(resultRetenu.get("Section1").toString());
                            armatSupMax = new Double(resultRetenu.get("Armatures").toString());
                            break;
                        }
                        sectionInfMax = new Double(resultRetenu.get("Section2").toString());
                        armatInfMax = new Double(resultRetenu.get("Armatures").toString());
                        break;
                    }
                    case 1: {
                        resultRetenu = (Hashtable)stabInterne.getResDetailleTalon().get(planDeCoupe.getSectionsTalon().get(k));
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            sectionMax = new Double(resultRetenu.get("Section1").toString());
                            sectionMin = new Double(resultRetenu.get("Section2").toString());
                            break;
                        }
                        if (new Double(resultRetenu.get("Section1").toString()) != 0.0) {
                            sectionSupMax = new Double(resultRetenu.get("Section1").toString());
                            armatSupMax = new Double(resultRetenu.get("Armatures").toString());
                            break;
                        }
                        sectionInfMax = new Double(resultRetenu.get("Section2").toString());
                        armatInfMax = new Double(resultRetenu.get("Armatures").toString());
                        break;
                    }
                    case 2: {
                        resultRetenu = (Hashtable)stabInterne.getResDetailleBavolet().get(planDeCoupe.getSectionsBavolet().get(k));
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            sectionMax = new Double(resultRetenu.get("Section1").toString());
                            sectionMin = new Double(resultRetenu.get("Section2").toString());
                            break;
                        }
                        if (new Double(resultRetenu.get("Section1").toString()) != 0.0) {
                            sectionSupMax = new Double(resultRetenu.get("Section1").toString());
                            armatSupMax = new Double(resultRetenu.get("Armatures").toString());
                            break;
                        }
                        sectionInfMax = new Double(resultRetenu.get("Section2").toString());
                        armatInfMax = new Double(resultRetenu.get("Armatures").toString());
                        break;
                    }
                }
                Iterator it = listeCDC.iterator();
                while (it.hasNext()) {
                    try {
                        stabInterne = (StabiliteInterne)planDeCoupe.getLesSI().get(j);
                        CasDeCharge leCDC = (CasDeCharge)it.next();
                        Hashtable listeResultats = new Hashtable();
                        switch (codeSection) {
                            case 0: {
                                listeResultats = (Hashtable)stabInterne.getResDetailleVoile().get(planDeCoupe.getSectionsVoile().get(k));
                                break;
                            }
                            case 1: {
                                listeResultats = (Hashtable)stabInterne.getResDetailleTalon().get(planDeCoupe.getSectionsTalon().get(k));
                                break;
                            }
                            case 2: {
                                listeResultats = (Hashtable)stabInterne.getResDetailleBavolet().get(planDeCoupe.getSectionsBavolet().get(k));
                                break;
                            }
                        }
                        double sectionMaxCourante = new Double(listeResultats.get("Section1").toString());
                        double sectionMinCourante = new Double(listeResultats.get("Section2").toString());
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            if (sectionMax != -1.0 && sectionMaxCourante != -1.0 && sectionMinCourante != -1.0 && sectionMin != -1.0) {
                                if (sectionMaxCourante > sectionMax) {
                                    sectionMax = sectionMaxCourante;
                                    cdcSectionRetenue = leCDC;
                                }
                                if (sectionMinCourante > sectionMin) {
                                    sectionMin = sectionMinCourante;
                                }
                            } else {
                                sectionMax = -1.0;
                                sectionMin = -1.0;
                            }
                        } else if (sectionSupMax != -1.0 && sectionInfMax != -1.0 && sectionMaxCourante != -1.0 && sectionMinCourante != -1.0) {
                            if (sectionMaxCourante != 0.0) {
                                if (sectionMaxCourante > sectionSupMax) {
                                    sectionSupMax = sectionMaxCourante;
                                }
                                Double d = new Double(listeResultats.get("Armatures").toString());
                                if (d > armatSupMax) {
                                    armatSupMax = new Double(listeResultats.get("Armatures").toString());
                                }
                            } else {
                                if (sectionMinCourante > sectionInfMax) {
                                    sectionInfMax = sectionMinCourante;
                                }
                                Double d = new Double(listeResultats.get("Armatures").toString());
                                if (d > armatInfMax) {
                                    armatInfMax = new Double(listeResultats.get("Armatures").toString());
                                }
                            }
                        } else {
                            sectionSupMax = -1.0;
                            sectionInfMax = -1.0;
                            armatSupMax = -1.0;
                            armatInfMax = -1.0;
                        }
                        ++j;
                    }
                    catch (Exception ex) {
                        System.out.println("Erreur dans AffStabInterne");
                        ex.printStackTrace();
                    }
                }
                if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                    if (sectionMax != -1.0 && sectionMin != -1.0) {
                        switch (codeSection) {
                            case 0: {
                                resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier en amont retenue de " + sectionMin + " cm\u00b2 et section d'acier en aval retenue de " + sectionMax + " cm\u00b2.</B></P>";
                                section = sectionMin;
                                break;
                            }
                            case 1: {
                                resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier sup\u00e9rieure retenue de " + sectionMax + " cm\u00b2" + "' et section d'acier inf\u00e9rieure retenue de " + sectionMin + " cm\u00b2.</B></P>";
                                section = sectionMax;
                                break;
                            }
                            case 2: {
                                resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier inf\u00e9rieure retenue de " + sectionMax + " cm\u00b2" + "' et section d'acier sup\u00e9rieure retenue de " + sectionMin + " cm\u00b2.</B></P>";
                                section = sectionMax;
                            }
                            default: {
                                break;
                            }
                        }
                    }
                } else if (sectionSupMax != -1.0 && sectionInfMax != -1.0 && armatSupMax != -1.0 && armatInfMax != -1.0) {
                    double armatMax = Math.max(armatSupMax - sectionInfMax, armatInfMax - sectionSupMax);
                    switch (codeSection) {
                        case 0: {
                            resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier en amont retenue de " + sectionInfMax + " cm\u00b2 et section d'acier en aval retenue de " + sectionSupMax + " cm\u00b2 avec des armatures r\u00e9parties de " + armatMax + " cm\u00b2.</B></P><P></P>";
                            break;
                        }
                        case 1: {
                            resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier sup\u00e9rieure retenue de " + sectionSupMax + " cm\u00b2 et section d'acier inf\u00e9rieure retenue de " + sectionInfMax + " cm\u00b2 avec des armatures r\u00e9parties de " + armatMax + " cm\u00b2.</B></P><P></P>";
                            break;
                        }
                        case 2: {
                            resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier inf\u00e9rieure retenue de " + sectionSupMax + " cm\u00b2 et section d'acier sup\u00e9rieure retenue de " + sectionInfMax + " cm\u00b2 avec des armatures r\u00e9parties de " + armatMax + " cm\u00b2.</B></P><P></P>";
                        }
                    }
                } else {
                    resultEL = String.valueOf(resultEL) + "<P>" + espace4 + "Au moins un cas de charge ne permet pas de d\u00e9finir une section d'acier.</P><P></P>";
                }
                resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "Les r\u00e9sultats suivant d\u00e9taillent les calculs effectu\u00e9s sur ce cas de charge.</P>";
                ELUReduction eluReduction = (ELUReduction)resultRetenu.get("ELUReduc");
                resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "<I>Valeurs des \u00e9l\u00e9ments de r\u00e9duction au centre de gravit\u00e9 : </I></P>";
                if (cdcSectionRetenue.getSituation() != 2 && (cdcSectionRetenue.getSituation() != 3 || cdcSectionRetenue.isTypeEcoulement())) {
                    ELSReduction elsReduction = (ELSReduction)resultRetenu.get("ELSReduc");
                    resultEL = String.valueOf(resultEL) + AffStabInterne.afficheElementsReduc(planDeCoupe, eluReduction, elsReduction);
                } else {
                    resultEL = String.valueOf(resultEL) + AffStabInterne.afficheElementsReduc(planDeCoupe, eluReduction, null);
                }
                resultEL = String.valueOf(resultEL) + "<P>" + espace4 + "Section d'acier d\u00e9duite des \u00e9l\u00e9ments de r\u00e9duction avec le poids volumique ";
                resultEL = eluReduction.getLeCDC().isDejaugeage() ? String.valueOf(resultEL) + "satur\u00e9</P><P></P>" : ((Integer)resultRetenu.get("HumideOuSature") == 0 ? String.valueOf(resultEL) + "humide.</P><P></P>" : String.valueOf(resultEL) + "satur\u00e9.</P><P></P>");
                if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                    ELUPoutresClassiques eluPoutresClas = (ELUPoutresClassiques)resultRetenu.get("ELUHumide");
                    resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "La r\u00e8gle de non fragilit\u00e9, valable en flexion simple, donne une section d'acier de " + FormatDonnee.FormatDouble(eluPoutresClas.getSectionMinimale()) + " cm\u00b2.</P>";
                    if (Math.max(sectionMax, sectionMin) < eluPoutresClas.getSectionMinimale()) {
                        resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "Mais si on est loin de la flexion simple, cette valeur peut \u00eatre r\u00e9duite.</P>";
                    }
                }
                resultEL = String.valueOf(resultEL) + "<p></p>";
                ++k;
            }
        }
        return resultEL;
    }

    private static String afficheEluElsExp(PlanDeCoupe planDeCoupe, int codeSection) {
        double section = 0.0;
        String resultEL = "";
        String espace = "&nbsp;";
        String espace4 = "&nbsp;&nbsp;&nbsp;&nbsp;";
        Vector sections = new Vector();
        switch (codeSection) {
            case 0: {
                sections = planDeCoupe.getSectionsVoile();
                break;
            }
            case 1: {
                sections = planDeCoupe.getSectionsTalon();
                break;
            }
            case 2: {
                sections = planDeCoupe.getSectionsBavolet();
                break;
            }
        }
        if (!sections.isEmpty()) {
            Collection listeCDC = planDeCoupe.getLesCDC().values();
            int k = 0;
            while (k < sections.size()) {
                resultEL = String.valueOf(resultEL) + "<P>" + espace + "* <B>Section d'ordonn\u00e9e " + FormatDonnee.FormatDouble(new Double(sections.get(k).toString())) + " m :</B></P>";
                int j = 0;
                double sectionMax = 0.0;
                double sectionMin = 0.0;
                double sectionSupMax = 0.0;
                double sectionInfMax = 0.0;
                double armatSupMax = 0.0;
                double armatInfMax = 0.0;
                Hashtable resultRetenu = new Hashtable();
                StabiliteInterne stabInterne = (StabiliteInterne)planDeCoupe.getLesSI().get(j);
                switch (codeSection) {
                    case 0: {
                        resultRetenu = (Hashtable)stabInterne.getResDetailleVoile().get(planDeCoupe.getSectionsVoile().get(k));
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            sectionMax = new Double(resultRetenu.get("Section1").toString());
                            sectionMin = new Double(resultRetenu.get("Section2").toString());
                            break;
                        }
                        if (new Double(resultRetenu.get("Section1").toString()) != 0.0) {
                            sectionSupMax = new Double(resultRetenu.get("Section1").toString());
                            armatSupMax = new Double(resultRetenu.get("Armatures").toString());
                            break;
                        }
                        sectionInfMax = new Double(resultRetenu.get("Section2").toString());
                        armatInfMax = new Double(resultRetenu.get("Armatures").toString());
                        break;
                    }
                    case 1: {
                        resultRetenu = (Hashtable)stabInterne.getResDetailleTalon().get(planDeCoupe.getSectionsTalon().get(k));
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            sectionMax = new Double(resultRetenu.get("Section1").toString());
                            sectionMin = new Double(resultRetenu.get("Section2").toString());
                            break;
                        }
                        if (new Double(resultRetenu.get("Section1").toString()) != 0.0) {
                            sectionSupMax = new Double(resultRetenu.get("Section1").toString());
                            armatSupMax = new Double(resultRetenu.get("Armatures").toString());
                            break;
                        }
                        sectionInfMax = new Double(resultRetenu.get("Section2").toString());
                        armatInfMax = new Double(resultRetenu.get("Armatures").toString());
                        break;
                    }
                    case 2: {
                        resultRetenu = (Hashtable)stabInterne.getResDetailleBavolet().get(planDeCoupe.getSectionsBavolet().get(k));
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            sectionMax = new Double(resultRetenu.get("Section1").toString());
                            sectionMin = new Double(resultRetenu.get("Section2").toString());
                            break;
                        }
                        if (new Double(resultRetenu.get("Section1").toString()) != 0.0) {
                            sectionSupMax = new Double(resultRetenu.get("Section1").toString());
                            armatSupMax = new Double(resultRetenu.get("Armatures").toString());
                            break;
                        }
                        sectionInfMax = new Double(resultRetenu.get("Section2").toString());
                        armatInfMax = new Double(resultRetenu.get("Armatures").toString());
                        break;
                    }
                }
                Iterator it = listeCDC.iterator();
                while (it.hasNext()) {
                    try {
                        ELSReduction elsReduction;
                        stabInterne = (StabiliteInterne)planDeCoupe.getLesSI().get(j);
                        CasDeCharge leCDC = (CasDeCharge)it.next();
                        resultEL = String.valueOf(resultEL) + "<P>" + espace + espace + "- <U>Cas de charge '" + leCDC.getNom() + "'</U> :</P>";
                        Hashtable listeResultats = new Hashtable();
                        switch (codeSection) {
                            case 0: {
                                listeResultats = (Hashtable)stabInterne.getResDetailleVoile().get(planDeCoupe.getSectionsVoile().get(k));
                                break;
                            }
                            case 1: {
                                listeResultats = (Hashtable)stabInterne.getResDetailleTalon().get(planDeCoupe.getSectionsTalon().get(k));
                                break;
                            }
                            case 2: {
                                listeResultats = (Hashtable)stabInterne.getResDetailleBavolet().get(planDeCoupe.getSectionsBavolet().get(k));
                                break;
                            }
                        }
                        ELUReduction eluReduction = (ELUReduction)listeResultats.get("ELUReduc");
                        resultEL = String.valueOf(resultEL) + AffStabInterne.afficheActionsSI(planDeCoupe, eluReduction, codeSection, espace4);
                        if (codeSection != 0) {
                            resultEL = String.valueOf(resultEL) + "<P>" + espace4 + "<I>Actions sous la semelle :</I></P>";
                            if (leCDC.getSituation() != 2 && (leCDC.getSituation() != 3 || leCDC.isTypeEcoulement())) {
                                elsReduction = (ELSReduction)listeResultats.get("ELSReduc");
                                resultEL = String.valueOf(resultEL) + AffStabInterne.afficheEluOuEls(planDeCoupe, eluReduction.getEluFrot(), elsReduction.getElsFrot());
                            } else {
                                resultEL = String.valueOf(resultEL) + AffStabInterne.afficheEluOuEls(planDeCoupe, eluReduction.getEluFrot(), null);
                            }
                        }
                        resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "<I>Valeurs des \u00e9l\u00e9ments de r\u00e9duction au centre de gravit\u00e9 : </I></P>";
                        if (leCDC.getSituation() != 2 && (leCDC.getSituation() != 3 || leCDC.isTypeEcoulement())) {
                            elsReduction = (ELSReduction)listeResultats.get("ELSReduc");
                            resultEL = String.valueOf(resultEL) + AffStabInterne.afficheElementsReduc(planDeCoupe, eluReduction, elsReduction);
                        } else {
                            resultEL = String.valueOf(resultEL) + AffStabInterne.afficheElementsReduc(planDeCoupe, eluReduction, null);
                        }
                        resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "<I>Commentaires sur les r\u00e9sultats : </I></P>";
                        resultEL = String.valueOf(resultEL) + AffStabInterne.afficheCommentairesSI(listeResultats, espace4);
                        resultEL = String.valueOf(resultEL) + "<P>" + espace4 + "Section d'acier d\u00e9duite des \u00e9l\u00e9ments de r\u00e9duction avec le poids volumique ";
                        resultEL = eluReduction.getLeCDC().isDejaugeage() ? String.valueOf(resultEL) + "satur\u00e9.</P><P></P>" : ((Integer)listeResultats.get("HumideOuSature") == 0 ? String.valueOf(resultEL) + "humide.</P><P></P>" : String.valueOf(resultEL) + "satur\u00e9.</P><P></P>");
                        double sectionMaxCourante = new Double(listeResultats.get("Section1").toString());
                        double sectionMinCourante = new Double(listeResultats.get("Section2").toString());
                        if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                            if (sectionMax != -1.0 && sectionMaxCourante != -1.0 && sectionMinCourante != -1.0 && sectionMin != -1.0) {
                                if (sectionMaxCourante > sectionMax) {
                                    sectionMax = sectionMaxCourante;
                                }
                                if (sectionMinCourante > sectionMin) {
                                    sectionMin = sectionMinCourante;
                                }
                            } else {
                                sectionMax = -1.0;
                                sectionMin = -1.0;
                            }
                        } else if (sectionSupMax != -1.0 && sectionInfMax != -1.0 && sectionMaxCourante != -1.0 && sectionMinCourante != -1.0) {
                            if (sectionMaxCourante != 0.0) {
                                if (sectionMaxCourante > sectionSupMax) {
                                    sectionSupMax = sectionMaxCourante;
                                }
                                Double d = new Double(listeResultats.get("Armatures").toString());
                                if (d > armatSupMax) {
                                    armatSupMax = new Double(listeResultats.get("Armatures").toString());
                                }
                            } else {
                                if (sectionMinCourante > sectionInfMax) {
                                    sectionInfMax = sectionMinCourante;
                                }
                                Double d = new Double(listeResultats.get("Armatures").toString());
                                if (d > armatInfMax) {
                                    armatInfMax = new Double(listeResultats.get("Armatures").toString());
                                }
                            }
                        } else {
                            sectionSupMax = -1.0;
                            sectionInfMax = -1.0;
                            armatSupMax = -1.0;
                            armatInfMax = -1.0;
                        }
                        ++j;
                    }
                    catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
                if (new Integer(resultRetenu.get("Methode").toString()) == 0) {
                    if (sectionMax != -1.0 && sectionMin != -1.0) {
                        switch (codeSection) {
                            case 0: {
                                resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier en amont retenue de " + sectionMin + " cm\u00b2 et section d'acier en aval retenue de " + sectionMax + " cm\u00b2.</B></P>";
                                section = sectionMin;
                                break;
                            }
                            case 1: {
                                resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier sup\u00e9rieure retenue de " + sectionMax + " cm\u00b2 et section d'acier inf\u00e9rieure retenue de " + sectionMin + " cm\u00b2.</B></P>";
                                section = sectionMax;
                                break;
                            }
                            case 2: {
                                resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier sup\u00e9rieure retenue de " + sectionMin + " cm\u00b2 et section d'acier inf\u00e9rieure retenue de " + sectionMax + " cm\u00b2.</B></P>";
                                section = sectionMin;
                            }
                        }
                        ELUPoutresClassiques eluPoutresClas = (ELUPoutresClassiques)resultRetenu.get("ELUHumide");
                        resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "La r\u00e8gle de non fragilit\u00e9, valable en flexion simple, donne une section d'acier de " + FormatDonnee.FormatDouble(eluPoutresClas.getSectionMinimale()) + " cm\u00b2.</P>";
                        if (Math.max(sectionMax, sectionMin) < eluPoutresClas.getSectionMinimale()) {
                            resultEL = String.valueOf(resultEL) + "<p>" + espace4 + "Mais si on est loin de la flexion simple, cette valeur peut \u00eatre r\u00e9duite.</P>";
                        }
                        resultEL = String.valueOf(resultEL) + "<p></p>";
                    } else {
                        resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Au moins un cas de charge ne permet pas de d\u00e9finir une section d'acier.</B></P><P></P>";
                    }
                } else if (sectionSupMax != -1.0 && sectionInfMax != -1.0 && armatSupMax != -1.0 && armatInfMax != -1.0) {
                    double armatMax = Math.max(armatSupMax - sectionInfMax, armatInfMax - sectionSupMax);
                    switch (codeSection) {
                        case 0: {
                            resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier en amont retenue de " + sectionInfMax + " cm\u00b2 et section d'acier en aval retenue de " + sectionSupMax + " cm\u00b2 avec des armatures r\u00e9parties de " + armatMax + " cm\u00b2.</B></P><P></P>";
                            break;
                        }
                        case 1: {
                            resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier sup\u00e9rieure retenue de " + sectionSupMax + " cm\u00b2 et section d'acier inf\u00e9rieure retenue de " + sectionInfMax + " cm\u00b2 avec des armatures r\u00e9parties de " + armatMax + " cm\u00b2.</B></P><P></P>";
                            break;
                        }
                        case 2: {
                            resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Section d'acier inf\u00e9rieure retenue de " + sectionSupMax + " cm\u00b2 et section d'acier sup\u00e9rieure retenue de " + sectionInfMax + " cm\u00b2 avec des armatures r\u00e9parties de " + armatMax + " cm\u00b2.</B></P><P></P>";
                        }
                    }
                } else {
                    resultEL = String.valueOf(resultEL) + "<P><B>" + espace4 + "Au moins un cas de charge ne permet pas de d\u00e9finir une section d'acier.</B></P><P></P>";
                }
                ++k;
            }
        }
        return resultEL;
    }

    private static String afficheActionsSI(PlanDeCoupe planDeCoupe, ELUReduction eluReduction, int codeSection, String tabulation) {
        String resultActions = "";
        resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action G1 : force de " + FormatDonnee.FormatDouble(eluReduction.getActionG1().getIntensiteV()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionG1().getMomentV()) + " kN.m.</P>";
        if (codeSection == 1) {
            if (!eluReduction.getLeCDC().isDejaugeage()) {
                resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action G21/G'31, sol humide : force de " + FormatDonnee.FormatDouble(eluReduction.getActionG21G31().getIntensiteVHumide()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionG21G31().getMomentVHumide()) + " kN.m.</P>";
            }
            if (planDeCoupe.getOptions().getTypeCalculSE() != 202) {
                resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action G21/G'31, sol satur\u00e9 : force de " + FormatDonnee.FormatDouble(eluReduction.getActionG21G31().getIntensiteVSature()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionG21G31().getMomentVSature()) + " kN.m.</P>";
            }
        }
        if (codeSection != 2) {
            if (!eluReduction.getLeCDC().isDejaugeage()) {
                resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action G22/G'32, sol humide : force de " + FormatDonnee.FormatDouble(eluReduction.getActionG22G32().getIntensiteVHumide()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionG22G32().getMomentVHumide()) + " kN.m.</P>";
            }
            if (planDeCoupe.getOptions().getTypeCalculSE() != 202) {
                resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action G22/G'32, sol satur\u00e9 : force de " + FormatDonnee.FormatDouble(eluReduction.getActionG22G32().getIntensiteVSature()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionG22G32().getMomentVSature()) + " kN.m.</P>";
            }
        }
        if (codeSection != 2) {
            resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action Q11/FA11 : force de " + FormatDonnee.FormatDouble(eluReduction.getActionQ11().getIntensiteV()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionQ11().getMomentV()) + " kN.m.</P>";
        }
        if (codeSection == 1) {
            resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action Q12/FA12 : force de " + FormatDonnee.FormatDouble(eluReduction.getActionQ12().getIntensiteV()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionQ12().getMomentV()) + " kN.m.</P>";
        }
        if (codeSection == 0) {
            resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action Q13/FA13 : force de " + FormatDonnee.FormatDouble(eluReduction.getActionQ13().getIntensiteV()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionQ13().getMomentV()) + " kN.m.</P>";
        }
        if (codeSection == 1) {
            resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action V': force de " + FormatDonnee.FormatDouble(eluReduction.getActionF().getIntensiteR()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionF().getMomentV()) + " kN.m.</P>";
        }
        if (codeSection != 0) {
            resultActions = String.valueOf(resultActions) + "<P>" + tabulation + "Action G'33: force de " + FormatDonnee.FormatDouble(eluReduction.getActionG33().getIntensiteV()) + " kN et moment de " + FormatDonnee.FormatDouble(eluReduction.getActionG33().getMomentV()) + " kN.m.</P>";
        }
        return resultActions;
    }

    private static String afficheEluOuEls(PlanDeCoupe planDeCoupe, ELUFrottement eluFrot, ELSFrottement elsFrot) {
        String resultsEL = "";
        String espace4 = "&nbsp;&nbsp;&nbsp;&nbsp;";
        String rien = "   ---";
        if (planDeCoupe.getOptions().getTypeCalculSE() == 202) {
            resultsEL = String.valueOf(resultsEL) + "<TABLE border cellspacing=\"0\" cellpadding=\"2\">";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD></TD><TD align=\"center\"><B>ELU</B></TD><TD align=\"center\"><B>ELS</B></TD></TR>";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">Force de frottement (kN)</TD><TD>" + FormatDonnee.FormatDouble(eluFrot.getForceHumide()) + "</TD>";
            resultsEL = elsFrot == null ? String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>" : String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getForceHumide()) + "</TD></TR>";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">Moment de la force de frottement (kN.m)</TD><TD>" + FormatDonnee.FormatDouble(eluFrot.getMomentForceHumide()) + "</TD>";
            resultsEL = elsFrot == null ? String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>" : String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getMomentForceHumide()) + "</TD></TR>";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">R\u00e9sultante verticale (kN)</TD><TD>" + FormatDonnee.FormatDouble(eluFrot.getResultanteHumide()) + "</TD>";
            resultsEL = elsFrot == null ? String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>" : String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getResultanteHumide()) + "</TD></TR>";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">Moment de la r\u00e9sultante verticale (kN.m)</TD><TD>" + FormatDonnee.FormatDouble(eluFrot.getMomentResultanteHumide()) + "</TD>";
            resultsEL = elsFrot == null ? String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>" : String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getMomentResultanteHumide()) + "</TD></TR>";
            resultsEL = String.valueOf(resultsEL) + "</TABLE>";
        } else {
            resultsEL = String.valueOf(resultsEL) + "<center><TABLE border=\"1\" cellspacing=\"1\" cellpadding=\"1\">";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD></TD><TD align=\"center\" colspan=\"2\"><B>ELU</B></TD><TD align=\"center\" colspan=\"2\"><B>ELS</B></TD></TR>";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD></TD><TD align=\"center\">humide</TD><TD align=\"center\">satur\u00e9</TD><TD align=\"center\">humide</TD><TD align=\"center\">satur\u00e9</TD></TR>";
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">Force de frottement (kN)</TD><TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getForceHumide()) + "</TD>";
            resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getForceSature()) + "</TD>";
            if (elsFrot == null) {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>";
            } else {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getForceHumide()) + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getForceSature()) + "</TD></TR>";
            }
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">Moment de la force de frottement (kN.m)</TD><TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getMomentForceHumide()) + "</TD>";
            resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getMomentForceSature()) + "</TD>";
            if (elsFrot == null) {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>";
            } else {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getMomentForceHumide()) + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getMomentForceSature()) + "</TD></TR>";
            }
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">R\u00e9sultante verticale (kN)</TD><TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getResultanteHumide()) + "</TD>";
            resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getResultanteSature()) + "</TD>";
            if (elsFrot == null) {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>";
            } else {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getResultanteHumide()) + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getResultanteSature()) + "</TD></TR>";
            }
            resultsEL = String.valueOf(resultsEL) + "<TR><TD align=\"center\">Moment de la r\u00e9sultante verticale (kN.m)</TD><TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getMomentResultanteHumide()) + "</TD>";
            resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluFrot.getMomentResultanteSature()) + "</TD>";
            if (elsFrot == null) {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + rien + "</TD></TR>";
            } else {
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getMomentResultanteHumide()) + "</TD>";
                resultsEL = String.valueOf(resultsEL) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsFrot.getMomentResultanteSature()) + "</TD></TR>";
            }
            resultsEL = String.valueOf(resultsEL) + "</TABLE></center>";
        }
        return resultsEL;
    }

    private static String afficheElementsReduc(PlanDeCoupe planDeCoupe, ELUReduction eluReduc, ELSReduction elsReduc) {
        String resultsElem = "";
        String espace4 = "&nbsp;&nbsp;&nbsp;&nbsp;";
        String rien = "   ---";
        if (planDeCoupe.getOptions().getTypeCalculSE() == 202) {
            resultsElem = String.valueOf(resultsElem) + "<TABLE border cellspacing=\"0\" cellpadding=\"2\">";
            resultsElem = String.valueOf(resultsElem) + "<TR><TD></TD><TD align=\"center\"><B>ELU</B></TD><TD align=\"center\"><B>ELS</B></TD></TR>";
            resultsElem = String.valueOf(resultsElem) + "<TR><TD align=\"center\">N (kN)</TD><TD>" + FormatDonnee.FormatDouble(eluReduc.getEffortNormalHumide()) + "</TD>";
            resultsElem = elsReduc == null ? String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD></TR>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getEffortNormalHumide()) + "</TD></TR>";
            resultsElem = String.valueOf(resultsElem) + "<TR><TD align=\"center\">T (kN)</TD><TD>" + FormatDonnee.FormatDouble(eluReduc.getEffortTranchantHumide()) + "</TD>";
            resultsElem = elsReduc == null ? String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD></TR>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getEffortTranchantHumide()) + "</TD></TR>";
            resultsElem = String.valueOf(resultsElem) + "<TR><TD align=\"center\">M (kN.m)</TD><TD>" + FormatDonnee.FormatDouble(eluReduc.getMomentEffortHumide()) + "</TD>";
            resultsElem = elsReduc == null ? String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD></TR>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getMomentEffortHumide()) + "</TD></TR>";
            resultsElem = String.valueOf(resultsElem) + "</TABLE>";
        } else {
            resultsElem = String.valueOf(resultsElem) + "<center><TABLE border=\"1\" cellspacing=\"1\" cellpadding=\"1\">";
            resultsElem = String.valueOf(resultsElem) + "<TR><TD rowspan=\"2\"></TD><TD align=\"center\" colspan=\"2\"><B>ELU</B></TD><TD align=\"center\" colspan=\"2\"><B>ELS</B></TD></TR>";
            resultsElem = String.valueOf(resultsElem) + "<TR><TD align=\"center\">humide</TD><TD align=\"center\">satur\u00e9</TD><TD align=\"center\">humide</TD><TD align=\"center\">satur\u00e9</TD></TR>";
            resultsElem = String.valueOf(resultsElem) + "<TR><TD align=\"center\">N (kN)</TD>";
            resultsElem = !eluReduc.getLeCDC().isDejaugeage() ? String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluReduc.getEffortNormalHumide()) + "</TD>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
            resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluReduc.getEffortNormalSature()) + "</TD>";
            if (elsReduc == null) {
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD></TR>";
            } else {
                resultsElem = !eluReduc.getLeCDC().isDejaugeage() ? String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getEffortNormalHumide()) + "</TD>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getEffortNormalSature()) + "</TD></TR>";
            }
            resultsElem = String.valueOf(resultsElem) + "<TR><TD align=\"center\">T (kN)</TD>";
            resultsElem = !eluReduc.getLeCDC().isDejaugeage() ? String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluReduc.getEffortTranchantHumide()) + "</TD>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
            resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluReduc.getEffortTranchantSature()) + "</TD>";
            if (elsReduc == null) {
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD></TR>";
            } else {
                resultsElem = !eluReduc.getLeCDC().isDejaugeage() ? String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getEffortTranchantHumide()) + "</TD>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getEffortTranchantSature()) + "</TD></TR>";
            }
            resultsElem = String.valueOf(resultsElem) + "<TR><TD align=\"center\">M (kN.m)</TD>";
            resultsElem = !eluReduc.getLeCDC().isDejaugeage() ? String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluReduc.getMomentEffortHumide()) + "</TD>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
            resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(eluReduc.getMomentEffortSature()) + "</TD>";
            if (elsReduc == null) {
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD></TR>";
            } else {
                resultsElem = !eluReduc.getLeCDC().isDejaugeage() ? String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getMomentEffortHumide()) + "</TD>" : String.valueOf(resultsElem) + "<TD align=\"center\">" + rien + "</TD>";
                resultsElem = String.valueOf(resultsElem) + "<TD align=\"center\">" + FormatDonnee.FormatDouble(elsReduc.getMomentEffortSature()) + "</TD></TR>";
            }
            resultsElem = String.valueOf(resultsElem) + "</TABLE></center>";
        }
        return resultsElem;
    }

    private static String afficheCommentairesSI(Hashtable listeResultats, String tabulation) {
        String result = "";
        result = (Integer)listeResultats.get("Methode") == 0 ? String.valueOf(result) + "<P>" + tabulation + "M\u00e9thode de calcul utilis\u00e9e: poutres classiques</P>" : String.valueOf(result) + "<P>" + tabulation + "M\u00e9thode de calcul utilis\u00e9e: poutres consoles</P>";
        String listeA = "x" + listeResultats.get("TypeResultat").toString();
        int index = listeA.indexOf("<P>");
        while (index != -1 && index < listeA.length()) {
            index = (listeA = String.valueOf(listeA.substring(0, index + 3)) + tabulation + listeA.substring(index + 3, listeA.length())).substring(index + 3, listeA.length()).indexOf("<P>") != -1 ? listeA.substring(index + 3, listeA.length()).indexOf("<P>") + listeA.substring(0, index + 3).length() : -1;
        }
        listeA = listeA.substring(1, listeA.length());
        result = String.valueOf(result) + listeA;
        return result;
    }

    private void jbInit() throws Exception {
    }
}

