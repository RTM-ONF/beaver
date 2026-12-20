/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import Castor.CastorMain;
import Castor.ES.ExampleFileFilter;
import java.beans.XMLEncoder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class EcritureFichier {
    static String dir = "";
    static String nomProjet = "";
    static String nomFichier = "";
    private static ExampleFileFilter filtreCB;
    private static JFileChooser SauvFichier;

    private static void faireFiltreCB() {
        filtreCB = new ExampleFileFilter();
        filtreCB.addExtension("cb");
        filtreCB.setDescription("Projet Barto");
    }

    public static void sauver(boolean isEnregSous, CastorMain parent) {
        dir = parent.getDir();
        nomProjet = parent.getProjet().getNom();
        nomFichier = parent.getNomFichier();
        if (isEnregSous) {
            EcritureFichier.faireFiltreCB();
            SauvFichier = new JFileChooser(dir);
            SauvFichier.setFileFilter(filtreCB);
            SauvFichier.setDialogTitle("Enregistrer sous");
            if (nomFichier.compareTo("") == 0) {
                SauvFichier.setSelectedFile(new File(nomProjet));
            } else {
                SauvFichier.setSelectedFile(new File(nomFichier));
            }
            int choix = SauvFichier.showSaveDialog(parent);
            if (choix == 0) {
                String nouveauNom = SauvFichier.getSelectedFile().getName();
                dir = String.valueOf(SauvFichier.getSelectedFile().getParent()) + "\\";
                if (!nouveauNom.endsWith(".cb")) {
                    nouveauNom = String.valueOf(nouveauNom) + ".cb";
                }
                if (nouveauNom.compareTo(nomFichier) == 0) {
                    EcritureFichier.ecrireFichier(parent, dir, nouveauNom);
                } else if (!EcritureFichier.isEcrasement(nouveauNom, nomFichier, dir)) {
                    EcritureFichier.ecrireFichier(parent, dir, nouveauNom);
                } else {
                    int choixFen = JOptionPane.showConfirmDialog(parent, "Attention ce fichier existe d\u00e9j\u00e0, voulez-vous l'\u00e9craser?", "Erreur de sauvegarde", 2);
                    if (choixFen == 0) {
                        parent.setNomFichier(nouveauNom);
                        EcritureFichier.ecrireFichier(parent, dir, nouveauNom);
                    } else {
                        return;
                    }
                }
                parent.setNomFichier(nouveauNom);
                parent.setDir(dir);
            }
        } else if (nomFichier.compareTo("") == 0) {
            EcritureFichier.sauver(true, parent);
        } else {
            EcritureFichier.ecrireFichier(parent, dir, nomFichier);
        }
    }

    private static void ecrireFichier(CastorMain parent, String dir, String nom) throws NullPointerException {
        try {
            XMLEncoder e = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(String.valueOf(dir) + nom)));
            parent.getProjet().writeObject(e);
            e.close();
            parent.setProjetSauv(true);
        }
        catch (NullPointerException exc) {
            JOptionPane.showMessageDialog(parent, "Erreur de sauvegarde", "Erreur", 0);
            exc.printStackTrace();
        }
        catch (Exception exc) {
            JOptionPane.showMessageDialog(parent, "Erreur de sauvegarde", "Erreur", 0);
            exc.printStackTrace();
        }
    }

    private static boolean isEcrasement(String nomAEcrire, String nomAncien, String directory) {
        File dir = new File(directory);
        File[] lesFichiers = dir.listFiles();
        int i = 0;
        while (i < lesFichiers.length) {
            if (nomAEcrire.equals(lesFichiers[i].getName()) && nomAEcrire.compareTo(nomAncien) != 0) {
                return true;
            }
            ++i;
        }
        return false;
    }
}

