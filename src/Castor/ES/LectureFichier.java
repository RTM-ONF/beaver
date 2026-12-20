/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Actions.SI.StabiliteInterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.Calcul.Projet;
import Castor.CastorMain;
import Castor.ES.ExampleFileFilter;
import java.beans.XMLDecoder;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class LectureFichier {
    private String dir = "";
    private CastorMain parent;
    private String nom = null;
    public static int BON = 0;
    public static int QUIT = 1;
    public static int BAD = 2;
    private XMLDecoder d;
    private Projet projet;
    private PlanDeCoupe pdc;
    private static ExampleFileFilter filtreCB;
    private static JFileChooser OuvFichier;

    private static void faireFiltreCB() {
        filtreCB = new ExampleFileFilter();
        filtreCB.addExtension("cb");
        filtreCB.setDescription("fichiers de projet Barto");
    }

    public int lire(CastorMain parent) {
        block22: {
            OuvFichier = new JFileChooser(parent.getDir());
            LectureFichier.faireFiltreCB();
            OuvFichier.setFileFilter(filtreCB);
            int choix = OuvFichier.showOpenDialog(parent);
            if (choix == 0) {
                parent.majMenusOuvre();
                parent.setProjetOpen(true);
                parent.setProjetSauv(true);
                this.nom = OuvFichier.getSelectedFile().getName();
                this.dir = OuvFichier.getSelectedFile().getParent();
                if (this.nom.endsWith(".cb")) {
                    try {
                        try {
                            parent.setNomFichier(this.nom);
                            parent.setDir(String.valueOf(this.dir) + "/");
                            this.d = new XMLDecoder(new BufferedInputStream(new FileInputStream(String.valueOf(this.dir) + "/" + this.nom)));
                            this.projet = new Projet();
                            this.projet.readObject(this.d);
                            parent.setProjet(this.projet);
                            Vector v = this.projet.getlesPlansDeCoupes();
                            int i = 0;
                            while (i < v.size()) {
                                this.pdc = (PlanDeCoupe)v.elementAt(i);
                                TreeMap lesCDCs = this.pdc.getLesCDC();
                                Vector CDCs = new Vector(lesCDCs.values());
                                if (CDCs.size() > 1) {
                                    Fondation f = ((CasDeCharge)CDCs.elementAt(0)).getLaFondation();
                                    MRemblai m = ((CasDeCharge)CDCs.elementAt(0)).getLeSol();
                                    int j = 1;
                                    while (j < CDCs.size()) {
                                        if (((CasDeCharge)CDCs.elementAt(j)).getLaFondation().getNom().equals("")) {
                                            ((CasDeCharge)lesCDCs.get(((CasDeCharge)CDCs.elementAt(j)).getNom())).setLaFondation(f);
                                        }
                                        if (((CasDeCharge)CDCs.elementAt(j)).getLeSol().getNom().equals("")) {
                                            ((CasDeCharge)lesCDCs.get(((CasDeCharge)CDCs.elementAt(j)).getNom())).setLeSol(m);
                                        }
                                        ++j;
                                    }
                                } else if (CDCs.size() == 1) {
                                    CasDeCharge c;
                                    PlanDeCoupe plan;
                                    if (((CasDeCharge)CDCs.elementAt(0)).getLaFondation().getNom().equals("")) {
                                        plan = (PlanDeCoupe)v.elementAt(0);
                                        c = (CasDeCharge)new Vector(plan.getLesCDC().values()).elementAt(0);
                                        Fondation f = c.getLaFondation();
                                        ((CasDeCharge)CDCs.elementAt(0)).setLaFondation(f);
                                    }
                                    if (((CasDeCharge)CDCs.elementAt(0)).getLaFondation().getNom().equals("")) {
                                        plan = (PlanDeCoupe)v.elementAt(0);
                                        c = (CasDeCharge)new Vector(plan.getLesCDC().values()).elementAt(0);
                                        MRemblai m = c.getLeSol();
                                        ((CasDeCharge)CDCs.elementAt(0)).setLeSol(m);
                                    }
                                }
                                parent.setProjet(this.projet);
                                if (this.pdc.isStabExtCalc()) {
                                    int parcours = 0;
                                    this.pdc.calculerStabExtPC();
                                    while (parcours < this.pdc.cdcCount()) {
                                        StabiliteExterne SE = (StabiliteExterne)this.pdc.getLesSE().elementAt(parcours);
                                        SE.miseAJourResDetaille();
                                        ++parcours;
                                    }
                                }
                                if (this.pdc.isStabIntCalc()) {
                                    int parcours = 0;
                                    Vector lesSI = this.pdc.getLesSI();
                                    this.pdc.calculerStabIntPC();
                                    while (parcours < this.pdc.cdcCount()) {
                                        StabiliteInterne SI = (StabiliteInterne)this.pdc.getLesSI().elementAt(parcours);
                                        TreeMap<String, TreeMap> leResDetailleActions = new TreeMap<String, TreeMap>();
                                        leResDetailleActions.put(new Integer(2).toString(), SI.getResDetailleBavolet());
                                        leResDetailleActions.put(new Integer(1).toString(), SI.getResDetailleTalon());
                                        leResDetailleActions.put(new Integer(0).toString(), SI.getResDetailleVoile());
                                        SI.setResDetailleActions(leResDetailleActions);
                                        ++parcours;
                                    }
                                }
                                this.projet.setElementAt(this.pdc, i);
                                parent.setProjet(this.projet);
                                String nom = this.pdc.getNom();
                                parent.addTab(nom);
                                ++i;
                            }
                            break block22;
                        }
                        catch (Exception e) {
                            JOptionPane.showMessageDialog(parent, "Le fichier indiqu\u00e9 est erronn\u00e9", "Erreur d'ouverture de fichier", 0);
                            e.printStackTrace();
                            parent.getTPane().removeAll();
                            int n = BAD;
                            if (this.d != null) {
                                this.d.close();
                            }
                            return n;
                        }
                    }
                    finally {
                        if (this.d != null) {
                            this.d.close();
                        }
                    }
                }
                return BAD;
            }
            return QUIT;
        }
        return BON;
    }
}

