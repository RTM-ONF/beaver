/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.CastorMain;
import Castor.GestionAffichage.DecoderResultats;
import Castor.IGHM.DAffEtatLimite;
import Castor.IGHM.DCasDeCharge;
import Castor.IGHM.StabIntTableModel;
import Castor.IGHM.TableSorter;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseEvent;
import java.util.TreeMap;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class PResultatsSI
extends JPanel {
    public static final int SYNTH = 0;
    public static final int DETAIL = 1;
    public static final int EXP = 2;
    private int typeRes = 0;
    private CastorMain parent;
    private JTable TableResVoile;
    private JScrollPane SPTexte;
    private JScrollPane SPSectionsVoile;
    private JLabel TPInfos;
    private DAffEtatLimite DAEL;
    private DCasDeCharge DCDC;
    private JLabel jLabelSectionsVoile1 = new JLabel();
    private JScrollPane SPSections1;
    private JLabel jLabelSectionsVoile2 = new JLabel();
    private JLabel jLabelSectionsVoile3 = new JLabel();
    private JLabel jLabelSectionsBavolet = new JLabel();
    private JScrollPane SPSectionsBavolet = new JScrollPane();
    private JLabel jLabelSectionsTalon = new JLabel();
    private JScrollPane SPSectionsTalon = new JScrollPane();
    private JLabel jLabelSectionsTalon1 = new JLabel();
    private JTable TableResTalon;
    private JTable TableResBavolet;

    public PResultatsSI(StabIntTableModel ModelVoile, StabIntTableModel ModelBavolet, StabIntTableModel ModelTalon, CastorMain CS) {
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = CS;
        this.DCDC = new DCasDeCharge(this.parent, false, null, null, null);
        this.DAEL = new DAffEtatLimite((Frame)this.parent, false);
        TableSorter modelVoile = new TableSorter(ModelVoile);
        modelVoile.addTableModelListener(this.TableResVoile);
        modelVoile.addMouseListenerToHeaderInTable(this.TableResVoile);
        this.TableResVoile.setModel(modelVoile);
        this.TableResVoile.setSelectionMode(0);
        TableColumn column = this.TableResVoile.getColumnModel().getColumn(2);
        column.setPreferredWidth(200);
        TableSorter modelTalon = new TableSorter(ModelTalon);
        modelTalon.addTableModelListener(this.TableResTalon);
        modelTalon.addMouseListenerToHeaderInTable(this.TableResTalon);
        this.TableResTalon.setModel(modelTalon);
        this.TableResTalon.setSelectionMode(0);
        column = this.TableResTalon.getColumnModel().getColumn(2);
        column.setPreferredWidth(200);
        TableSorter modelBavolet = new TableSorter(ModelBavolet);
        modelBavolet.addTableModelListener(this.TableResBavolet);
        modelBavolet.addMouseListenerToHeaderInTable(this.TableResBavolet);
        this.TableResBavolet.setModel(modelBavolet);
        this.TableResBavolet.setSelectionMode(0);
        column = this.TableResBavolet.getColumnModel().getColumn(2);
        column.setPreferredWidth(200);
    }

    private void jbInit() {
        this.TPInfos = new JLabel();
        this.SPTexte = new JScrollPane();
        this.SPSectionsVoile = new JScrollPane();
        this.TableResVoile = new JTable();
        JLabel jLabelSectionsVoile = new JLabel();
        this.SPSections1 = new JScrollPane();
        this.TableResTalon = new JTable();
        this.TableResBavolet = new JTable();
        this.TableResTalon.getTableHeader().setReorderingAllowed(false);
        this.TableResBavolet.getTableHeader().setReorderingAllowed(false);
        this.TableResVoile.getTableHeader().setReorderingAllowed(false);
        jLabelSectionsVoile.setFont(new Font("MS Sans Serif", 1, 12));
        jLabelSectionsVoile.setRequestFocusEnabled(true);
        jLabelSectionsVoile.setText("voile");
        this.setLayout(new GridBagLayout());
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        this.setMinimumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        this.setPreferredSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        this.SPTexte.setVerticalScrollBarPolicy(20);
        this.SPTexte.setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPTexte.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPTexte.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPSectionsVoile.setVerticalScrollBarPolicy(20);
        this.SPSectionsVoile.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPSectionsVoile.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.TableResVoile.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"", "", "", ""}));
        this.SPSections1.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPSections1.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPSections1.setVerticalScrollBarPolicy(20);
        this.jLabelSectionsBavolet.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelSectionsBavolet.setToolTipText("");
        this.jLabelSectionsBavolet.setText("bavolet");
        this.SPSectionsBavolet.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPSectionsBavolet.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jLabelSectionsTalon.setText(" talon");
        this.jLabelSectionsTalon.setFont(new Font("MS Sans Serif", 1, 11));
        this.SPSectionsTalon.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPSectionsTalon.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jLabelSectionsTalon1.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelSectionsTalon1.setText("          ");
        this.TableResTalon.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"", "", "", ""}));
        this.TableResBavolet.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"", "", "", ""}));
        this.TPInfos.setMaximumSize(new Dimension(0, 0));
        this.TPInfos.setMinimumSize(new Dimension(0, 0));
        this.TPInfos.setVerticalAlignment(1);
        this.add((Component)this.SPTexte, new GridBagConstraints(1, 0, 1, 1, 1.0, 1.0, 10, 2, new Insets(0, 0, 0, 0), 0, 50));
        this.add((Component)this.SPSectionsVoile, new GridBagConstraints(1, 2, 1, 1, 1.0, 1.0, 10, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)jLabelSectionsVoile, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)this.jLabelSectionsBavolet, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)this.SPSectionsBavolet, new GridBagConstraints(1, 4, 1, 1, 1.0, 1.0, 10, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.SPSectionsBavolet.getViewport().add((Component)this.TableResBavolet, null);
        this.add((Component)this.jLabelSectionsTalon, new GridBagConstraints(1, 5, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.SPTexte.setViewportView(this.TPInfos);
        this.SPSectionsVoile.setViewportView(this.TableResVoile);
        this.add((Component)this.SPSectionsTalon, new GridBagConstraints(1, 6, 1, 1, 1.0, 1.0, 10, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.SPSectionsTalon.getViewport().add((Component)this.TableResTalon, null);
        this.add((Component)this.jLabelSectionsTalon1, new GridBagConstraints(1, 7, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
    }

    private void TableResMouseClicked(MouseEvent evt) {
        if (evt.getClickCount() == 2 && evt.getButton() == 1) {
            if (this.TableResVoile.getValueAt(this.TableResVoile.getSelectedRow(), this.TableResVoile.getSelectedColumn()) instanceof ImageIcon) {
                String nomCDC = (String)this.TableResVoile.getValueAt(this.TableResVoile.getSelectedRow(), 0);
                StabiliteExterne SE = (StabiliteExterne)this.parent.getLePDC().getLesSE().elementAt(this.parent.getLePDC().getPosCDC(nomCDC));
                TreeMap lResDet = new TreeMap();
                String EL = "";
                int i = 0;
                switch (this.TableResVoile.getSelectedColumn()) {
                    case 2: {
                        lResDet = SE.getResDetailleELUMobSol();
                        EL = "ELUMobSol";
                        i = 3;
                        break;
                    }
                    case 3: {
                        lResDet = SE.getResDetailleELSMobSol();
                        EL = "ELSMobSol";
                        i = 1;
                        break;
                    }
                    case 4: {
                        lResDet = SE.getResDetailleELUGlissement();
                        EL = "ELUGlissement";
                        i = 2;
                        break;
                    }
                    case 5: {
                        lResDet = SE.getResDetailleELSDecompSol();
                        EL = "ELSDecompSol";
                        i = 0;
                        break;
                    }
                    case 6: {
                        lResDet = SE.getResDetailleELURenversement();
                        EL = "ELURenversement";
                        i = 4;
                    }
                }
                try {
                    String nom = (String)this.TableResVoile.getValueAt(this.TableResVoile.getSelectedRow(), 0);
                    CasDeCharge CDC = this.parent.getLePDC().getCdc(nom);
                    String informations = DecoderResultats.DecodageExpert(CDC, lResDet, i);
                    this.DAEL.setText(informations);
                    this.DAEL.setLeCDC(CDC);
                    this.DAEL.setLesRes(lResDet);
                    this.DAEL.setLeCDC(CDC);
                    this.DAEL.setTitre(EL);
                    this.DAEL.setVisible(true);
                }
                catch (NullPointerException e) {
                    String nom = (String)this.TableResVoile.getValueAt(this.TableResVoile.getSelectedRow(), 0);
                    CasDeCharge CDC = this.parent.getLePDC().getCdc(nom);
                    String s = CDC.getSituation() == 2 ? "Accidentelle" : "En cours de construction :\n         une lave a \u00e9t\u00e9 d\u00e9finie!";
                    JOptionPane.showMessageDialog(this, "Pas de calcul des ELS en situation " + s, "Information", 2);
                }
            } else if (this.TableResVoile.getSelectedColumn() == 0) {
                String nom = (String)this.TableResVoile.getValueAt(this.TableResVoile.getSelectedRow(), 0);
                CasDeCharge CDC = this.parent.getLePDC().getCdc(nom);
                this.DCDC.setOptions(this.parent.getLePDC().getOptions());
                this.DCDC.setCDC(CDC);
                this.DCDC.setVisible(true);
            }
        }
    }

    public void setDonnees(String s) {
        this.TPInfos.setText(s);
    }

    public int getTypeRes() {
        return this.typeRes;
    }

    public void setTypeRes(int typeRes) {
        this.typeRes = typeRes;
    }

    public void agrandirHauteurLignes(boolean agrandir) {
        if (agrandir) {
            this.TableResVoile.setRowHeight(70);
            this.TableResBavolet.setRowHeight(70);
            this.TableResTalon.setRowHeight(70);
        } else {
            this.TableResVoile.setRowHeight(35);
            this.TableResBavolet.setRowHeight(35);
            this.TableResTalon.setRowHeight(35);
        }
    }

    public JLabel getTPInfos() {
        return this.TPInfos;
    }

    public JTable getTableResBavolet() {
        return this.TableResBavolet;
    }

    public JTable getTableResTalon() {
        return this.TableResTalon;
    }

    public JTable getTableResVoile() {
        return this.TableResVoile;
    }

    public JLabel getDonneesImpression() {
        int j;
        int i;
        int k;
        int nbLigne;
        int nbColonne;
        JLabel donnees = new JLabel();
        donnees = this.getTPInfos();
        String don = this.getTPInfos().getText();
        if (this.getTableResVoile() != null) {
            nbColonne = this.getTableResVoile().getColumnCount();
            nbLigne = this.getTableResVoile().getRowCount();
            if (nbLigne != 0) {
                don = don.substring(0, don.indexOf("</HTML>"));
                don = String.valueOf(don) + "<p></p><p><B>Tableau r\u00e9capitulatif des sections calcul\u00e9es dans le voile : </B></P><p></p>";
                don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"0\"><font size=\"-1\">";
                don = String.valueOf(don) + "<TR>";
                k = 0;
                while (k < nbColonne) {
                    don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableResVoile().getColumnName(k) + " </TD>";
                    ++k;
                }
                don = String.valueOf(don) + "</TR>";
                i = 0;
                while (i < nbLigne) {
                    don = String.valueOf(don) + "<TR>";
                    j = 0;
                    while (j < nbColonne) {
                        don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableResVoile().getValueAt(i, j) + "</TD>";
                        ++j;
                    }
                    don = String.valueOf(don) + "</TR>";
                    ++i;
                }
                don = String.valueOf(don) + "</font></table>";
            }
        }
        if (this.getTableResBavolet() != null) {
            nbColonne = this.getTableResBavolet().getColumnCount();
            nbLigne = this.getTableResBavolet().getRowCount();
            if (nbLigne != 0) {
                don = String.valueOf(don) + "<p></p><p><B>Tableau r\u00e9capitulatif des sections calcul\u00e9es dans le bavolet : </B></P><p></p>";
                don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"2\">";
                don = String.valueOf(don) + "<TR>";
                k = 0;
                while (k < nbColonne) {
                    don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableResBavolet().getColumnName(k) + " </TD>";
                    ++k;
                }
                don = String.valueOf(don) + "</TR>";
                i = 0;
                while (i < nbLigne) {
                    don = String.valueOf(don) + "<TR>";
                    j = 0;
                    while (j < nbColonne) {
                        don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableResBavolet().getValueAt(i, j) + "</TD>";
                        ++j;
                    }
                    don = String.valueOf(don) + "</TR>";
                    ++i;
                }
                don = String.valueOf(don) + "</table>";
            }
        }
        if (this.getTableResTalon() != null) {
            nbColonne = this.getTableResTalon().getColumnCount();
            nbLigne = this.getTableResTalon().getRowCount();
            if (nbLigne != 0) {
                don = String.valueOf(don) + "<p></p><p><B>Tableau r\u00e9capitulatif des sections calcul\u00e9es dans le talon : </B></P><p></p>";
                don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"2\">";
                don = String.valueOf(don) + "<TR>";
                k = 0;
                while (k < nbColonne) {
                    don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableResTalon().getColumnName(k) + " </TD>";
                    ++k;
                }
                don = String.valueOf(don) + "</TR>";
                i = 0;
                while (i < nbLigne) {
                    don = String.valueOf(don) + "<TR>";
                    j = 0;
                    while (j < nbColonne) {
                        don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableResTalon().getValueAt(i, j) + "</TD>";
                        ++j;
                    }
                    don = String.valueOf(don) + "</TR>";
                    ++i;
                }
                don = String.valueOf(don) + "</table>";
            }
        }
        don = String.valueOf(don) + "</HTML>";
        donnees.setText(don);
        return donnees;
    }
}

