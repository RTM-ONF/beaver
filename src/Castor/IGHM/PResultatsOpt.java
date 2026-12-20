/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Actions.SE.G1_PoidPropre;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import Castor.ES.FormatDonnee;
import Castor.GestionAffichage.GestionDate;
import Castor.IGHM.OptimisationTableModel;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class PResultatsOpt
extends JPanel {
    private CastorMain parent;
    private JScrollPane SPDonnees;
    private JScrollPane SPTableResult;
    private JTable TableResOpt;
    private JLabel jLabelDonnees;
    private JLabel jLabelBilanCDC;

    public PResultatsOpt(OptimisationTableModel model, CastorMain parent) {
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.TableResOpt.setModel(model);
        this.TableResOpt.setSelectionMode(0);
        this.TableResOpt.setAutoCreateColumnsFromModel(true);
        TableColumn column = this.TableResOpt.getColumnModel().getColumn(0);
        column.setPreferredWidth(250);
        this.parent = parent;
    }

    private void jbInit() {
        this.SPDonnees = new JScrollPane();
        this.jLabelDonnees = new JLabel();
        this.SPTableResult = new JScrollPane();
        this.TableResOpt = new JTable();
        this.jLabelBilanCDC = new JLabel();
        this.TableResOpt.getTableHeader().setReorderingAllowed(false);
        this.TableResOpt.setRowSelectionAllowed(false);
        this.jLabelDonnees.setText("Les donn\u00e9es g\u00e9n\u00e9rales concernant ce projet sont disponibles en cliquant sur le bouton \"Donn\u00e9es\"");
        this.jLabelBilanCDC.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelBilanCDC.setText("R\u00e9sultats de l'optimisation");
        this.setLayout(new GridBagLayout());
        this.setMinimumSize(new Dimension(5, 5));
        this.setPreferredSize(new Dimension(5, 5));
        this.SPDonnees.setVerticalScrollBarPolicy(20);
        this.SPDonnees.setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPDonnees.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPDonnees.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jLabelDonnees.setVerticalAlignment(1);
        this.SPTableResult.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPTableResult.setVerticalScrollBarPolicy(20);
        this.SPTableResult.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.TableResOpt.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"", "", "", ""}));
        this.TableResOpt.addFocusListener(new FocusAdapter(){

            public void focusLost(FocusEvent evt) {
                PResultatsOpt.this.TableResOptFocusLost(evt);
            }
        });
        this.TableResOpt.addMouseListener(new MouseAdapter(){

            public void mouseClicked(MouseEvent evt) {
                PResultatsOpt.this.TableResOptMouseClicked(evt);
            }
        });
        this.add((Component)this.SPTableResult, new GridBagConstraints(0, 2, 1, 1, 1.0, 1.0, 10, 1, new Insets(10, 0, 0, 0), 0, 0));
        this.add((Component)this.jLabelBilanCDC, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)this.SPDonnees, new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 12, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.SPDonnees.setViewportView(this.jLabelDonnees);
        this.SPTableResult.setViewportView(this.TableResOpt);
    }

    private void TableResOptMouseClicked(MouseEvent evt) {
        if (evt.getClickCount() == 2 && evt.getButton() == 1) {
            this.setCursor(new Cursor(3));
            CoupeAutostablePoids CAP = null;
            if (this.parent.getLePDC() instanceof CoupeAutostablePoids) {
                CAP = new CoupeAutostablePoids();
            }
            ((PlanDeCoupe)CAP).setValues(this.parent.getLePDC().getValues());
            if (this.TableResOpt.getRowCount() == 1) {
                if (this.TableResOpt.getSelectedColumn() > 0) {
                    String param1 = this.TableResOpt.getColumnName(0);
                    double valParam1 = new Double(this.TableResOpt.getColumnName(this.TableResOpt.getSelectedColumn()));
                    this.miseAJourParam(CAP, param1, valParam1);
                }
            } else if (this.TableResOpt.getSelectedColumn() > 0) {
                String param2 = this.recupNomParam1(this.TableResOpt.getColumnName(0), 2);
                String param1 = this.recupNomParam1(this.TableResOpt.getColumnName(0), 1);
                double valParam1 = new Double(this.TableResOpt.getColumnName(this.TableResOpt.getSelectedColumn()));
                double valParam2 = new Double((String)this.TableResOpt.getValueAt(this.TableResOpt.getSelectedRow(), 0));
                this.miseAJourParam(CAP, param1, valParam1);
                this.miseAJourParam(CAP, param2, valParam2);
            }
            CAP.setLesSE(new Vector());
            TreeMap t = new TreeMap(CAP.getLesCDC());
            Vector CDCs = new Vector(t.values());
            Vector cl\u00e9s = new Vector(t.keySet());
            int i = 0;
            while (i < CDCs.size()) {
                CasDeCharge c = new CasDeCharge();
                c.setValues(((CasDeCharge)CDCs.elementAt(i)).getValues());
                t.put(cl\u00e9s.elementAt(i), c);
                ++i;
            }
            CAP.setLesCDC(t);
            String p1 = this.recupNomParam1(this.TableResOpt.getColumnName(0), 1);
            String val1 = this.TableResOpt.getColumnName(this.TableResOpt.getSelectedColumn());
            String p2 = "";
            String val2 = "";
            if (this.TableResOpt.getRowCount() != 1) {
                p2 = this.recupNomParam1(this.TableResOpt.getColumnName(0), 2);
                val2 = (String)this.TableResOpt.getValueAt(this.TableResOpt.getSelectedRow(), 0);
            }
            String nom = String.valueOf(this.parent.getLePDC().getNom()) + "_compar\u00e9_" + p1 + "=" + val1;
            if (!p2.equals("")) {
                nom = String.valueOf(nom) + "_" + p2 + "=" + val2;
            }
            int i2 = 0;
            while (i2 < this.parent.getProjet().size()) {
                if (nom.equals(this.parent.getProjet().elementAt(i2).getNom())) {
                    nom = String.valueOf(nom) + "_bis";
                    i2 = 0;
                }
                ++i2;
            }
            CAP.setNom(nom);
            CAP.setDateSaisie(GestionDate.affDate());
            CAP.setStabOpt(false);
            CAP.setStabExtCalc(false);
            CAP.setStabComp(false);
            CAP.setStabIntCalc(false);
            CAP.setAffichageEnCours(1);
            this.parent.ajouterPDC(CAP);
            this.setCursor(new Cursor(0));
        }
        if (evt.getButton() == 3) {
            Point p = evt.getPoint();
            int colonne = this.TableResOpt.columnAtPoint(p);
            int ligne = this.TableResOpt.rowAtPoint(p);
            CoupeAutostablePoids CAP = null;
            if (this.parent.getLePDC() instanceof CoupeAutostablePoids) {
                CAP = new CoupeAutostablePoids();
            }
            ((PlanDeCoupe)CAP).setValues(this.parent.getLePDC().getValues());
            if (this.TableResOpt.getRowCount() == 1) {
                if (colonne > 0) {
                    String param1 = this.TableResOpt.getColumnName(0);
                    double valParam1 = new Double(this.TableResOpt.getColumnName(colonne));
                    this.miseAJourParam(CAP, param1, valParam1);
                }
            } else if (colonne > 0) {
                String param2 = this.recupNomParam1(this.TableResOpt.getColumnName(0), 2);
                String param1 = this.recupNomParam1(this.TableResOpt.getColumnName(0), 1);
                double valParam1 = new Double(this.TableResOpt.getColumnName(colonne));
                double valParam2 = new Double((String)this.TableResOpt.getValueAt(ligne, 0));
                this.miseAJourParam(CAP, param1, valParam1);
                this.miseAJourParam(CAP, param2, valParam2);
            }
            CAP.setLesSE(new Vector());
            G1_PoidPropre gp = new G1_PoidPropre(CAP, null);
            if (colonne > 0) {
                String message = "G1 Poids Propre: " + FormatDonnee.FormatDouble(gp.getG1_PoidPropre()) + " kN";
                JOptionPane.showMessageDialog(this, message, "Information", 1);
            }
        }
    }

    private String recupNomParam1(String element, int numero) {
        String result = "";
        switch (numero) {
            case 1: {
                result = element.substring(element.indexOf("\\") + 1);
                break;
            }
            case 2: {
                result = element.substring(0, element.indexOf("\\"));
                break;
            }
        }
        result = result.trim();
        return result;
    }

    private void miseAJourParam(PlanDeCoupe coupe, String param, double valeur) {
        if (param.equals("Hauteur totale (H)")) {
            coupe.setHautTotale(valeur);
        }
        if (param.equals("Largeur au Sommet (BSUP)")) {
            coupe.setEpaisVoile(valeur);
        }
        if (param.equals("Epaisseur Semelle (E)")) {
            coupe.setEpaisSemelle(valeur);
        }
        if (param.equals("Fruit Amont (FRAM)")) {
            coupe.setFruitAmont(valeur);
        }
        if (param.equals("Fruit Aval (FRAV)")) {
            coupe.setFruitAval(valeur);
        }
        if (param.equals("Longueur Talon (BTAL)")) {
            coupe.setLongTalon(valeur);
        }
        if (param.equals("Longueur bavolet (BAV)")) {
            coupe.setLongBavolet(valeur);
        }
        if (param.equals("Hauteur b\u00e8che (HB)")) {
            coupe.setHautBeche(valeur);
        }
        if (param.equals("Longueur cuvette (LC)")) {
            coupe.setLongCuvette(valeur);
        }
        if (param.equals("Epaisseur Cuvette (EC)")) {
            coupe.setEpaisCuvette(valeur);
        }
        if (param.equals("Epaisseur b\u00e8che (EB)")) {
            coupe.setEpaisBeche(valeur);
        }
    }

    private void TableResOptFocusLost(FocusEvent evt) {
    }

    public void setTitre(String nom) {
        this.jLabelDonnees.setText(nom);
    }

    public void setDonnees(String s) {
        this.jLabelDonnees.setText(s);
    }

    public JTable getTableResOpt() {
        return this.TableResOpt;
    }

    public JLabel getJLabelDonnees() {
        return this.jLabelDonnees;
    }

    public JLabel getDonneesImpression() {
        JLabel donnees = new JLabel();
        donnees = this.getJLabelDonnees();
        String don = this.getJLabelDonnees().getText();
        int nbColonne = this.getTableResOpt().getColumnCount();
        int nbLigne = this.getTableResOpt().getRowCount();
        if (nbLigne != 0) {
            don = don.substring(0, don.indexOf("</HTML>"));
            don = String.valueOf(don) + "<p><B>Tableau r\u00e9capitulatif des donn\u00e9es g\u00e9otechniques utilis\u00e9es pour chaque cas de charge : </B></P><P></P>";
            don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"2\">";
            don = String.valueOf(don) + "<TR>";
            int k = 0;
            while (k < nbColonne) {
                don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableResOpt().getColumnName(k) + " </TD>";
                ++k;
            }
            don = String.valueOf(don) + "</TR>";
            int i = 0;
            while (i < nbLigne) {
                don = String.valueOf(don) + "<TR>";
                int j = 0;
                while (j < nbColonne) {
                    don = this.getTableResOpt().getValueAt(i, j).toString().endsWith(".GIF") ? String.valueOf(don) + "<TD align=\"center\"><IMG SRC='" + this.getTableResOpt().getValueAt(i, j) + "' width='10' height='10'></TD>" : String.valueOf(don) + "<TD align=\"center\">" + this.getTableResOpt().getValueAt(i, j) + "</TD>";
                    ++j;
                }
                don = String.valueOf(don) + "</TR>";
                ++i;
            }
            don = String.valueOf(don) + "</table></html>";
        }
        donnees.setText(don);
        return donnees;
    }
}

