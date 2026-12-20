/*
 * Decompiled with CFR 0.152.
 */
package Castor.GestionAffichage;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Actions.SI.StabiliteInterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import Castor.ES.FormatDonnee;
import Castor.GestionAffichage.DecoderResultats;
import Castor.IGHM.BilanDonneesTableModel;
import Castor.IGHM.DOptimisation;
import Castor.IGHM.ListeCDCTableModel;
import Castor.IGHM.MonComparateurDeChaines;
import Castor.IGHM.ResSimpTableModelActions;
import Castor.IGHM.ResSimpTableModelEL;
import Castor.IGHM.StabIntTableModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.ImageIcon;

public class GestionModelsJTables {
    public static void setModelCDC(CastorMain parent, ListeCDCTableModel CDCTableModel) {
        PlanDeCoupe pdc = parent.getLePDC();
        ArrayList<Object[]> Lignes = new ArrayList<Object[]>();
        TreeMap lesCDC = pdc.getLesCDC();
        Vector v = new Vector(lesCDC.values());
        Collections.sort(v, new MonComparateurDeChaines());
        Iterator it = v.iterator();
        int i = 0;
        while (it.hasNext()) {
            String s;
            CasDeCharge cdc = (CasDeCharge)it.next();
            switch (cdc.getSituation()) {
                case 0: {
                    s = "Durable";
                    break;
                }
                case 1: {
                    s = "Transitoire";
                    break;
                }
                case 2: {
                    s = "Accidentelle";
                    break;
                }
                case 3: {
                    s = "En cours de construction";
                    break;
                }
                default: {
                    s = "Erreur";
                }
            }
            String nomMRemb = "Aucun";
            if (!s.equals("En cours de construction")) {
                nomMRemb = cdc.getLeSol().getNom();
            }
            Object[] L = new Object[]{cdc.getNom(), s, cdc.getLaFondation().getNom(), nomMRemb};
            Lignes.add(i, L);
            ++i;
        }
        Object[] LigneVide = new Object[]{"", "", "", ""};
        Lignes.add(pdc.cdcCount(), LigneVide);
        CDCTableModel.setLignes(Lignes);
    }

    public static void setModelBilanDonnees(CastorMain parent, BilanDonneesTableModel BDTableModel) {
        PlanDeCoupe pdc = parent.getLePDC();
        ArrayList<Object[]> Lignes = new ArrayList<Object[]>();
        TreeMap lesCDC = new TreeMap();
        if (!pdc.getLesCDC().isEmpty()) {
            lesCDC = pdc.getLesCDC();
        }
        Vector v = new Vector(lesCDC.values());
        Collections.sort(v, new MonComparateurDeChaines());
        Iterator it = v.iterator();
        int i = 0;
        while (it.hasNext()) {
            String s;
            CasDeCharge cdc = (CasDeCharge)it.next();
            switch (cdc.getSituation()) {
                case 0: {
                    s = "Durable";
                    break;
                }
                case 1: {
                    s = "Transitoire";
                    break;
                }
                case 2: {
                    s = "Accidentelle";
                    break;
                }
                case 3: {
                    s = "En cours de construction";
                    break;
                }
                default: {
                    s = "Erreur";
                }
            }
            String nomMRemb = "Aucun";
            if (!s.equals("En cours de construction")) {
                nomMRemb = cdc.getLeSol().getNom();
            }
            Object[] L = new Object[]{cdc.getNom(), s, cdc.getLaFondation().getNom(), nomMRemb};
            Lignes.add(i, L);
            ++i;
        }
        BDTableModel.setLignes(Lignes);
    }

    public static void setModelResOpt(CastorMain parent, TreeMap lesInfos, int NbOptimisations, ImageIcon Croix, ImageIcon Check, ImageIcon nonAppli) {
        Vector lesVerifs = new Vector();
        try {
            lesVerifs = (Vector)lesInfos.get("lesVerifs");
        }
        catch (NullPointerException e) {
            lesVerifs.add(new Integer(2));
            lesVerifs.add(new Integer(2));
            lesVerifs.add(new Integer(2));
            lesVerifs.add(new Integer(2));
            lesVerifs.add(new Integer(2));
        }
        String Param1 = (String)lesInfos.get("Param1");
        String Param2 = (String)lesInfos.get("Param2");
        ArrayList<Object[]> lesRes = new ArrayList<Object[]>();
        String[] titre = new String[]{"", "", "", "", "", ""};
        if (lesVerifs.size() == DOptimisation.getNbOptimisations()) {
            double max;
            double min;
            Object[] L = new Object[]{"Stabilit\u00e9 de l'ouvrage", "", "", "", "", ""};
            String paramOptimise = Param1;
            if (paramOptimise.equals("Aucun")) {
                paramOptimise = Param2;
                min = new Double((String)lesInfos.get("MinParam2"));
                max = new Double((String)lesInfos.get("MaxParam2"));
            } else {
                min = new Double((String)lesInfos.get("MinParam1"));
                max = new Double((String)lesInfos.get("MaxParam1"));
            }
            titre[0] = paramOptimise;
            double delta = (max - min) / (double)(NbOptimisations - 1);
            int i = 0;
            while (i < DOptimisation.getNbOptimisations()) {
                String nomPDC = "PDC" + (i + 1);
                Object o = new Object();
                switch ((Integer)lesVerifs.elementAt(i)) {
                    case 0: {
                        o = Check;
                        break;
                    }
                    case 1: {
                        o = Croix;
                        break;
                    }
                    case 2: {
                        o = nonAppli;
                        break;
                    }
                }
                L[i + 1] = o;
                titre[i + 1] = new Double(FormatDonnee.FormatDouble(min + (double)i * delta)).toString();
                ++i;
            }
            lesRes.add(L);
        } else {
            String paramOptimise1 = Param1;
            double min1 = new Double((String)lesInfos.get("MinParam1"));
            double max1 = new Double((String)lesInfos.get("MaxParam1"));
            double delta1 = (max1 - min1) / (double)(DOptimisation.getNbOptimisations() - 1);
            String paramOptimise2 = Param2;
            double min2 = new Double((String)lesInfos.get("MinParam2"));
            double max2 = new Double((String)lesInfos.get("MaxParam2"));
            double delta2 = (max2 - min2) / (double)(DOptimisation.getNbOptimisations() - 1);
            titre[0] = String.valueOf(paramOptimise2) + "    \\    " + paramOptimise1;
            int j = 0;
            while (j < DOptimisation.getNbOptimisations()) {
                Object[] L = new Object[]{"", "", "", "", "", ""};
                L[0] = new Double(FormatDonnee.FormatDouble(min2 + (double)j * delta2)).toString();
                int i = 0;
                while (i < DOptimisation.getNbOptimisations()) {
                    int pos = i * DOptimisation.getNbOptimisations() + j;
                    Object o = new Object();
                    switch ((Integer)lesVerifs.elementAt(pos)) {
                        case 0: {
                            o = Check;
                            break;
                        }
                        case 1: {
                            o = Croix;
                            break;
                        }
                        case 2: {
                            o = nonAppli;
                            break;
                        }
                    }
                    titre[i + 1] = new Double(FormatDonnee.FormatDouble(min1 + (double)i * delta1)).toString();
                    L[i + 1] = o;
                    ++i;
                }
                lesRes.add(L);
                ++j;
            }
        }
        parent.faireModelOpt(lesRes, titre);
        parent.getLePDC().setStabOpt(true);
        parent.getLePDC().setResOpt(lesInfos);
        parent.autoriserResultats();
    }

    public static void setModelResSI(CastorMain parent, boolean synth\u00e9tique, StabIntTableModel SITableModelVoile, StabIntTableModel SITableModelTalon, StabIntTableModel SITableModelBavolet, ImageIcon NA) {
        String[] columnNames;
        if (synth\u00e9tique) {
            columnNames = new String[]{"Section de coupe (Ordonn\u00e9e en m)", "Cas de charge", "Section(s) d'acier (cm\u00b2)"};
            SITableModelVoile.setColumnNames(columnNames);
            String[] columnNames2 = new String[]{"Section de coupe (Abscisse en m)", "Cas de charge", "Section(s) d'acier (cm\u00b2)"};
            SITableModelBavolet.setColumnNames(columnNames2);
            SITableModelTalon.setColumnNames(columnNames2);
            SITableModelVoile.setColumnCount(3);
            SITableModelBavolet.setColumnCount(3);
            SITableModelTalon.setColumnCount(3);
        } else {
            columnNames = new String[]{"Section de coupe (m)", "Cas de charge", "Commentaire de fonctionnement", "Commentaire de r\u00e9sultat", "Section(s) d'acier (cm\u00b2)"};
            SITableModelVoile.setColumnNames(columnNames);
            SITableModelBavolet.setColumnNames(columnNames);
            SITableModelTalon.setColumnNames(columnNames);
            SITableModelVoile.setColumnCount(5);
            SITableModelBavolet.setColumnCount(5);
            SITableModelTalon.setColumnCount(5);
        }
        ArrayList LignesTalon = new ArrayList();
        ArrayList LignesBavolet = new ArrayList();
        ArrayList LignesVoile = new ArrayList();
        PlanDeCoupe planDeCoupe = parent.getLePDC();
        Vector lesSI = planDeCoupe.getLesSI();
        Vector vec = new Vector(planDeCoupe.getLesCDC().keySet());
        int nbCdc = planDeCoupe.getLesCDC().size();
        int currentCDC = 0;
        while (currentCDC < nbCdc) {
            StabiliteInterne stabInterne = (StabiliteInterne)lesSI.elementAt(currentCDC);
            String nom = (String)vec.elementAt(currentCDC);
            CasDeCharge cdc = planDeCoupe.getCdc(nom);
            TreeMap rda = stabInterne.getLeResDetailleActions();
            TreeMap voile = (TreeMap)rda.get("0");
            TreeMap talon = (TreeMap)rda.get("1");
            TreeMap bavolet = (TreeMap)rda.get("2");
            if (synth\u00e9tique) {
                GestionModelsJTables.faireLignesSISynth(voile, LignesVoile, cdc.getNom(), NA);
                GestionModelsJTables.faireLignesSISynth(talon, LignesTalon, cdc.getNom(), NA);
                GestionModelsJTables.faireLignesSISynth(bavolet, LignesBavolet, cdc.getNom(), NA);
            } else {
                GestionModelsJTables.faireLignesSIExpert(voile, LignesVoile, cdc.getNom(), NA);
                GestionModelsJTables.faireLignesSIExpert(talon, LignesTalon, cdc.getNom(), NA);
                GestionModelsJTables.faireLignesSIExpert(bavolet, LignesBavolet, cdc.getNom(), NA);
            }
            ++currentCDC;
        }
        SITableModelTalon.setLignes(LignesTalon);
        SITableModelBavolet.setLignes(LignesBavolet);
        SITableModelVoile.setLignes(LignesVoile);
    }

    public static void setModelResSimpActions(CastorMain parent, ResSimpTableModelActions RSTableModel2) {
        PlanDeCoupe pdc = parent.getLePDC();
        ArrayList<Object[]> Lignes = new ArrayList<Object[]>();
        Vector lesSE = pdc.getLesSE();
        Vector vec = new Vector(pdc.getLesCDC().keySet());
        int nbCdc = pdc.getLesCDC().size();
        int currentCDC = 0;
        while (currentCDC < nbCdc) {
            if (!lesSE.isEmpty()) {
                String s;
                StabiliteExterne stabExterne = (StabiliteExterne)lesSE.elementAt(currentCDC);
                String nom = (String)vec.elementAt(currentCDC);
                CasDeCharge c = pdc.getCdc(nom);
                TreeMap res = stabExterne.getLeResDetailleActions();
                Vector<String> noms = new Vector<String>(res.keySet());
                if (c.getSituation() == 2) {
                    int parcours = 0;
                    while (parcours < noms.size()) {
                        if (((String)noms.elementAt(parcours)).charAt(0) == 'Q') {
                            s = "FA" + ((String)noms.elementAt(parcours)).substring(1);
                            noms.remove(parcours);
                            noms.add(parcours, s);
                        }
                        ++parcours;
                    }
                } else if (c.getSituation() == 3 && !c.isTypeEcoulement()) {
                    int parcours = 0;
                    while (parcours < noms.size()) {
                        if (((String)noms.elementAt(parcours)).charAt(0) == 'Q') {
                            s = "FA" + ((String)noms.elementAt(parcours)).substring(1);
                            noms.remove(parcours);
                            noms.add(parcours, s);
                        }
                        ++parcours;
                    }
                }
                Vector valeurs = new Vector(res.values());
                Object[] descripteur = new Object[]{"<HTML><B>" + nom + "</B></HTML>", "", "", "", "", "", ""};
                Lignes.add(descripteur);
                int j = 0;
                while (j < valeurs.size()) {
                    String action = (String)noms.elementAt(j);
                    Object[] L = new Object[]{action, DecoderResultats.verifValiditeTableau(((Vector)valeurs.elementAt(j)).elementAt(1)), DecoderResultats.verifValiditeTableau(((Vector)valeurs.elementAt(j)).elementAt(2)), DecoderResultats.verifValiditeTableau(((Vector)valeurs.elementAt(j)).elementAt(3)), DecoderResultats.verifValiditeTableau(((Vector)valeurs.elementAt(j)).elementAt(4)), DecoderResultats.verifValiditeTableau(((Vector)valeurs.elementAt(j)).elementAt(5)), DecoderResultats.verifValiditeTableau(((Vector)valeurs.elementAt(j)).elementAt(6))};
                    Lignes.add(L);
                    ++j;
                }
                Object[] separateur = new Object[]{"", "", "", "", "", "", ""};
                Lignes.add(separateur);
            }
            RSTableModel2.setLignes(Lignes);
            ++currentCDC;
        }
    }

    public static void setModelResSimpEL(CastorMain parent, boolean synthetique, ResSimpTableModelEL RSTableModel, ImageIcon Croix, ImageIcon Check, ImageIcon NA) {
        String[] ColNames;
        PlanDeCoupe pdc = parent.getLePDC();
        ArrayList<Object[]> Lignes = new ArrayList<Object[]>();
        TreeMap lesCDC = pdc.getLesCDC();
        Vector v = new Vector(lesCDC.values());
        Collections.sort(v, new MonComparateurDeChaines());
        Iterator it = v.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object[] LigneAAjouter;
            Object[] L;
            String[] colNames;
            Serializable ELSDecompSol2;
            Serializable ELSMobSol2;
            String s;
            CasDeCharge cdc = (CasDeCharge)it.next();
            switch (cdc.getSituation()) {
                case 0: {
                    s = "Durable";
                    break;
                }
                case 1: {
                    s = "Transitoire";
                    break;
                }
                case 2: {
                    s = "Accidentelle";
                    break;
                }
                case 3: {
                    s = "En cours de construction";
                    break;
                }
                default: {
                    s = "Erreur";
                }
            }
            Serializable ELUMobSol2 = new Boolean(cdc.isVerifELUMobSol());
            ELUMobSol2 = ELUMobSol2 == false ? Croix : Check;
            Serializable ELUGlissement2 = new Boolean(cdc.isVerifELUGlissement());
            ELUGlissement2 = ELUGlissement2 == false ? Croix : Check;
            Serializable ELURenversement2 = new Boolean(cdc.isVerifELURenversement());
            ELURenversement2 = ELURenversement2 == false ? Croix : Check;
            if (cdc.getSituation() != 2 && cdc.getSituation() != 3) {
                ELSMobSol2 = new Boolean(cdc.isVerifELSMobSol());
                ELSMobSol2 = (Boolean)ELSMobSol2 == false ? Croix : Check;
                ELSDecompSol2 = new Boolean(cdc.isVerifELSDecompSol());
                ELSDecompSol2 = parent.getLePDC().getOptions().getTypeCalculSE() == 202 ? NA : (!((Boolean)ELSDecompSol2).booleanValue() ? Croix : Check);
            } else if (cdc.getSituation() == 3 && cdc.isTypeEcoulement()) {
                ELSMobSol2 = new Boolean(cdc.isVerifELSMobSol());
                ELSMobSol2 = (Boolean)ELSMobSol2 == false ? Croix : Check;
                ELSDecompSol2 = new Boolean(cdc.isVerifELSDecompSol());
                ELSDecompSol2 = parent.getLePDC().getOptions().getTypeCalculSE() == 202 ? NA : (!((Boolean)ELSDecompSol2).booleanValue() ? Croix : Check);
            } else {
                ELSMobSol2 = NA;
                ELSDecompSol2 = NA;
            }
            if (!synthetique && !cdc.isDejaugeage() && cdc.getHautAtAmont() != 0.0 && cdc.getSituation() != 3) {
                colNames = new String[]{RSTableModel.getColumnNames()[0], RSTableModel.getColumnNames()[1], RSTableModel.getColumnNames()[2], RSTableModel.getColumnNames()[3], RSTableModel.getColumnNames()[4], RSTableModel.getColumnNames()[5], RSTableModel.getColumnNames()[6], "Choix de th\u00e9orie de pouss\u00e9e"};
                RSTableModel.setColumnCount(8);
                RSTableModel.setColumnNames(colNames);
                LigneAAjouter = L = new Object[]{cdc.getNom(), s, ELUMobSol2, ELSMobSol2, ELUGlissement2, ELSDecompSol2, ELURenversement2, cdc.getChoixTheoriePoussee()};
            } else {
                colNames = new String[]{RSTableModel.getColumnNames()[0], RSTableModel.getColumnNames()[1], RSTableModel.getColumnNames()[2], RSTableModel.getColumnNames()[3], RSTableModel.getColumnNames()[4], RSTableModel.getColumnNames()[5], RSTableModel.getColumnNames()[6]};
                RSTableModel.setColumnCount(7);
                RSTableModel.setColumnNames(colNames);
                LigneAAjouter = L = new Object[]{cdc.getNom(), s, ELUMobSol2, ELSMobSol2, ELUGlissement2, ELSDecompSol2, ELURenversement2};
            }
            Lignes.add(i, LigneAAjouter);
            ++i;
        }
        RSTableModel.setLignes(Lignes);
        if (parent.getLePDC().getOptions().getTypeCalculSE() == 202) {
            ColNames = RSTableModel.getColumnNames();
            ColNames[2] = "Eq. au Poin\u00e7onnement du Sol";
            ColNames[3] = "Eq. de Portance Sol";
            ColNames[4] = "Eq. au Glissement";
            ColNames[5] = "------";
            ColNames[6] = "Eq. au Renversement";
            RSTableModel.setColumnNames(ColNames);
            int j = 0;
            while (j < RSTableModel.getRowCount()) {
                RSTableModel.setValueAt("           ----------", j, 5);
                ++j;
            }
        } else {
            ColNames = RSTableModel.getColumnNames();
            ColNames[2] = "ELU Mob. sol";
            ColNames[3] = "ELS Mob. sol";
            ColNames[4] = "ELU Glissement";
            ColNames[5] = "ELS Decomp. sol";
            ColNames[6] = "ELU Renversement";
            RSTableModel.setColumnNames(ColNames);
        }
    }

    private static void faireLignesSISynth(TreeMap liste, ArrayList Lignes, String nomCDC, ImageIcon NA) {
        if (liste != null) {
            Vector Sections = new Vector(liste.keySet());
            Vector Elements = new Vector(liste.values());
            int i = 0;
            while (i < Sections.size()) {
                Hashtable sectionX = (Hashtable)Elements.elementAt(i);
                String sectionAcier = "";
                if (new Double(sectionX.get("Section2").toString()) != -1.0 && new Double(sectionX.get("Section1").toString()) != -1.0) {
                    sectionAcier = new Integer(sectionX.get("Methode").toString()) == 0 ? (new Double(sectionX.get("Section2").toString()) == 0.0 ? "<html><P align=\"center\">" + sectionX.get("Section1") + "</P></html" : (new Double(sectionX.get("Section1").toString()) == 0.0 ? "<html><P align=\"center\">" + sectionX.get("Section2") + "</P></html" : "<html><P align=\"center\">" + sectionX.get("Section1") + "</P><P align=\"center\">" + sectionX.get("Section2") + "</P></html")) : (new Double(sectionX.get("Section1").toString()) == 0.0 ? "<html><P align=\"center\">" + sectionX.get("Section2") + "</P><P align=\"center\">" + sectionX.get("Armatures") + "</P></html" : "<html><P align=\"center\">" + sectionX.get("Section1") + "</P><P align=\"center\">" + sectionX.get("Armatures") + "</P></html");
                }
                String AffichageSectionAcier = sectionAcier;
                Object[] Ligne = new Object[]{new Double(FormatDonnee.FormatDouble((Double)Sections.elementAt(i))).toString(), nomCDC, AffichageSectionAcier};
                Lignes.add(Ligne);
                ++i;
            }
        }
    }

    private static void faireLignesSIExpert(TreeMap t, ArrayList Lignes, String nomCDC, ImageIcon NA) {
        String CommentaireFonctionnement = "";
        String CommentaireResultat = "";
        if (t != null) {
            Vector Sections = new Vector(t.keySet());
            Vector Elements = new Vector(t.values());
            int i = 0;
            while (i < Sections.size()) {
                Hashtable Section2 = (Hashtable)Elements.elementAt(i);
                String sectionAcier = "";
                if (new Double(Section2.get("Section2").toString()) != -1.0 && new Double(Section2.get("Section1").toString()) != -1.0) {
                    sectionAcier = new Integer(Section2.get("Methode").toString()) == 0 ? (new Double(Section2.get("Section2").toString()) == 0.0 ? "<html><P align=\"center\">" + Section2.get("Section1") + "</P></html" : (new Double(Section2.get("Section1").toString()) == 0.0 ? "<html><P align=\"center\">" + Section2.get("Section2") + "</P></html" : "<html><P align=\"center\">" + Section2.get("Section1") + "</P><P align=\"center\">" + Section2.get("Section2") + "</P></html")) : (new Double(Section2.get("Section1").toString()) == 0.0 ? "<html><P align=\"center\">" + Section2.get("Section2") + "</P><P align=\"center\">" + Section2.get("Armatures") + "</P></html" : "<html><P align=\"center\">" + Section2.get("Section1") + "</P><P align=\"center\">" + Section2.get("Armatures") + "</P></html");
                }
                String AffichageSectionAcier = sectionAcier;
                CommentaireFonctionnement = "<HTML>" + (String)Section2.get("TypeResultat") + "</HTML>";
                CommentaireResultat = "<HTML>" + (String)Section2.get("CommentaireSection") + "</HTML>";
                Object[] Ligne = new Object[]{new Double(FormatDonnee.FormatDouble((Double)Sections.elementAt(i))).toString(), nomCDC, CommentaireFonctionnement, CommentaireResultat, AffichageSectionAcier};
                Lignes.add(Ligne);
                ++i;
            }
        }
    }
}

