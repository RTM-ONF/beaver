/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import Castor.Calcul.Donnees.Acier;
import Castor.Calcul.Donnees.Beton;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import Castor.ES.ExampleFileFilter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class Export {
    public static String ExporterCDC(CasDeCharge leCDC) {
        String res = String.valueOf(leCDC.getNom()) + "\n";
        int situ = leCDC.getSituation();
        String situation = "";
        switch (situ) {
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
                situation = "En cours de construction";
            }
        }
        res = String.valueOf(res) + "Situation;" + situation + "\n";
        res = String.valueOf(res) + "\nDonn\u00e9es de l'atterrissement \u00e0 l'amont\n";
        res = String.valueOf(res) + "Hauteur de l'atterrissement \u00e0 l'Amont;" + leCDC.getHautAtAmont() + ";m\n";
        res = String.valueOf(res) + "Pente de l'atterrissement \u00e0 l'Amont;" + leCDC.getPenteAtAmont() + ";m/m\n";
        boolean dejau = leCDC.isDejaugeage();
        String dejaugeage = dejau ? "oui" : "non";
        res = String.valueOf(res) + "Dejaugeage;" + dejaugeage + ";\n";
        res = String.valueOf(res) + "\nDonn\u00e9es de la fondation\n";
        Fondation f = leCDC.getLaFondation();
        res = String.valueOf(res) + "Nom;" + f.getNom() + ";\n";
        res = String.valueOf(res) + "Contrainte de rupture du sol;" + f.getSigmaRupture() + ";MPa\n";
        res = String.valueOf(res) + "Angle de frottement sol fondation(phiA);" + f.getAngleFrot() + ";Degr\u00e9s\n";
        if (leCDC.getSituation() != 3) {
            res = String.valueOf(res) + "\nDonn\u00e9es du mat\u00e9riau de remblai\n";
            MRemblai m = leCDC.getLeSol();
            res = String.valueOf(res) + "Nom;" + m.getNom() + ";\n";
            res = String.valueOf(res) + "Angle de frottement interne(phi);" + m.getPhi() + ";Degr\u00e9s\n";
            res = String.valueOf(res) + "Angle de frottement sol parement(delta);" + m.getDeltaSolParem() + ";Degr\u00e9s\n";
            res = String.valueOf(res) + "Poids volumique(gamma);" + m.getGamma() + ";kN/m3\n";
            res = String.valueOf(res) + "Poids volumique sol satur\u00e9(gammaSat);" + m.getGammaSat() + ";kN/m3\n";
        } else {
            res = String.valueOf(res) + "\nPas de mat\u00e9riau de remblai en situation en cours de construction\n";
        }
        res = String.valueOf(res) + "\nDonn\u00e9es de l'\u00e9coulement\n";
        boolean TypeEcoul = leCDC.isTypeEcoulement();
        String TypeEcoulement = TypeEcoul ? (leCDC.getSituation() != 3 ? "Eau" : "Boue") : "Lave";
        res = String.valueOf(res) + "Ecoulement;" + TypeEcoulement + "\n";
        res = String.valueOf(res) + "Hauteur de l'\u00e9coulement;" + leCDC.getHautEcoul() + ";m\n";
        res = String.valueOf(res) + "Poids volumique de l'\u00e9coulement;" + leCDC.getPoidsVolEcoul() + ";kN/m3\n";
        if (!TypeEcoul) {
            res = String.valueOf(res) + "Coefficient de choc;" + leCDC.getCoeffChoc() + "\n";
        }
        res = String.valueOf(res) + "\nDonn\u00e9es des sous-pressions\n";
        boolean SPDefs = leCDC.isSousPressionDefinie();
        String SPDefinies = SPDefs ? "oui" : "non";
        res = String.valueOf(res) + "Sous-pressions d\u00e9finies;" + SPDefinies + "\n";
        if (SPDefs) {
            res = String.valueOf(res) + "Sous-pression \u00e0 l'amont;" + leCDC.getSousPression().getPressionAmont() + ";kPa\n";
            res = String.valueOf(res) + "Sous-pression \u00e0 l'aval;" + leCDC.getSousPression().getPressionAval() + ";kPa\n";
        }
        return res;
    }

    public static void Exporter(CastorMain parent, String s) {
        PlanDeCoupe pdc = parent.getLePDC();
        String res = "";
        res = String.valueOf(res) + "Param\u00e8tre;Valeur;Unit\u00e9\n";
        res = String.valueOf(res) + "Donn\u00e9es G\u00e9om\u00e9triques\n";
        Hashtable h = pdc.getValues();
        int structureCoupe = new Integer(h.get("Type structure").toString());
        res = structureCoupe == 0 ? String.valueOf(res) + "Type de structure;autostable\n" : String.valueOf(res) + "Type de structure;poids\n";
        res = String.valueOf(res) + "Hauteur totale;" + h.get("Hauteur totale") + ";m\n";
        res = String.valueOf(res) + "Largeur au sommet;" + h.get("Epaisseur voile") + ";m\n";
        if (structureCoupe == 1) {
            res = String.valueOf(res) + "Fruit \u00e0 lamont;" + h.get("Fruit Amont") + ";m/m\n";
            res = String.valueOf(res) + "Fruit \u00e0 l'aval;" + h.get("Fruit Aval") + ";m/m\n";
        }
        res = String.valueOf(res) + "Longueur du talon;" + h.get("Longueur talon") + ";m\n";
        res = String.valueOf(res) + "Epaisseur de semelle;" + h.get("Epaisseur semelle") + ";m\n";
        res = String.valueOf(res) + "Longueur du bavolet;" + h.get("Longueur bavolet") + ";m\n";
        res = String.valueOf(res) + "Epaisseur de b\u00e8che;" + h.get("Epaisseur b\u00e8che") + ";m\n";
        res = String.valueOf(res) + "Hauteur de b\u00e8che;" + h.get("Hauteur b\u00e8che") + ";m\n";
        res = String.valueOf(res) + "Longueur de cuvette;" + h.get("Longueur cuvette") + ";m\n";
        res = String.valueOf(res) + "Epaisseur de cuvette;" + h.get("Epaisseur cuvette") + ";m\n";
        if (new Double(h.get("Longueur cuvette").toString()) != 0.0 || new Double(h.get("Epaisseur cuvette").toString()) != 0.0) {
            boolean cuv = (Boolean)h.get("Type cuvette");
            String TC = cuv ? "trap\u00e9zoidale" : "rectangulaire";
            res = String.valueOf(res) + "Type de cuvette;" + TC + "\n";
        }
        res = String.valueOf(res) + "\nDonn\u00e9es Mat\u00e9riaux du b\u00e9ton\n";
        h = ((Beton)pdc.getValues().get("Beton")).getValues();
        res = String.valueOf(res) + "Poids volumique;" + h.get("Poids volumique") + ";kN/m3\n";
        res = String.valueOf(res) + "Fc28;" + h.get("Fc28") + ";MPa\n";
        int typeFissu = (Integer)h.get("Type fissuration");
        if (typeFissu == Beton.PREJUDICIABLE) {
            res = String.valueOf(res) + "Type de fissuration;Pr\u00e9judiciable\n";
        }
        if (typeFissu == Beton.TRESPREJUDICIABLE) {
            res = String.valueOf(res) + "Type de fissuration;Tr\u00e8s pr\u00e9judiciable\n";
        }
        res = String.valueOf(res) + "\nDonn\u00e9es Mat\u00e9riaux de l'acier\n";
        h = ((Acier)pdc.getValues().get("Acier")).getValues();
        res = String.valueOf(res) + "Poids volumique;" + h.get("Poids volumique") + ";kN/m3\n";
        res = String.valueOf(res) + "Elasticit\u00e9 fer;" + h.get("Elasticit\u00e9 fer") + ";MPa\n";
        int Carac = (Integer)h.get("Etat de surface");
        String Caract\u00e9ristique = "";
        switch (Carac) {
            case 0: {
                Caract\u00e9ristique = "Rond lisse";
                break;
            }
            case 1: {
                Caract\u00e9ristique = "Haute adh\u00e9rence";
            }
        }
        res = String.valueOf(res) + "Caracteristique;" + Caract\u00e9ristique + "\n";
        if (!parent.getProjet().getLesFondations().isEmpty() || !parent.getProjet().getLesMateriauxDeRemblai().isEmpty()) {
            Vector v;
            res = String.valueOf(res) + "\nDonn\u00e9es g\u00e9otechniques\n";
            if (!parent.getProjet().getLesFondations().isEmpty()) {
                TreeMap lesFondations = parent.getProjet().getLesFondations();
                v = new Vector(lesFondations.values());
                for (Fondation fondationCourante : v) {
                    res = String.valueOf(res) + "\nFondation " + fondationCourante.getNom() + "\n";
                    res = String.valueOf(res) + "Contrainte de rupture du sol;" + fondationCourante.getSigmaRupture() + ";MPa\n";
                    res = String.valueOf(res) + "Phi A;" + fondationCourante.getAngleFrot() + ";degr\u00e9s\n";
                }
            }
            if (!parent.getProjet().getLesMateriauxDeRemblai().isEmpty()) {
                TreeMap lesMateriaux = parent.getProjet().getLesMateriauxDeRemblai();
                v = new Vector(lesMateriaux.values());
                for (MRemblai materiauCourant : v) {
                    res = String.valueOf(res) + "\nMat\u00e9riau de remblai " + materiauCourant.getNom() + "\n";
                    res = String.valueOf(res) + "Angle de frottement interne;" + materiauCourant.getPhi() + ";degr\u00e9s\n";
                    res = String.valueOf(res) + "Angle de frottement sol/parement;" + materiauCourant.getDefautDeltaSolParem() + ";degr\u00e9s\n";
                    res = String.valueOf(res) + "Poids volumique humide;" + materiauCourant.getGamma() + ";kN/m3\n";
                    res = String.valueOf(res) + "Poids volumique sature;" + materiauCourant.getGammaSat() + ";kN/m3\n";
                }
            }
        }
        Export.Sauver(parent, s, res);
    }

    public static void Sauver(CastorMain parent, String s, String res) {
        JFileChooser FC = new JFileChooser(s);
        FC.setFileFilter(new ExampleFileFilter("txt", "Fichiers texte"));
        String nomFichier = String.valueOf(parent.getProjet().getNom()) + ".txt";
        FC.setSelectedFile(new File(nomFichier));
        FC.showSaveDialog(parent);
        int choix = FC.showSaveDialog(parent);
        if (choix == 0 && FC.getSelectedFile() != null) {
            nomFichier = FC.getSelectedFile().getName();
            if (!nomFichier.endsWith(".txt")) {
                nomFichier = String.valueOf(nomFichier) + ".txt";
            }
            String dir = String.valueOf(FC.getSelectedFile().getParent()) + "\\";
            if (!nomFichier.equals("")) {
                try {
                    FileWriter w = new FileWriter(String.valueOf(dir) + nomFichier);
                    w.write(res);
                    ((Writer)w).close();
                }
                catch (IOException e) {
                    JOptionPane.showMessageDialog(parent, e.getMessage(), "Erreur", 0);
                }
            }
        }
    }
}

