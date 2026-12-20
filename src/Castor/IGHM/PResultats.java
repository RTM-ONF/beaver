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
import Castor.IGHM.ResSimpTableModelActions;
import Castor.IGHM.ResSimpTableModelEL;
import Castor.IGHM.TableSorter;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.TreeMap;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PResultats
extends JPanel {
    public final int SYNTH = 0;
    public static final int DETAIL = 1;
    public static final int EXP = 2;
    private int typeRes = 0;
    private CastorMain parent;
    private JPanel panelDonnees;
    private JPanel panelEtatLimite;
    private JPanel panelActions;
    private JTable TableResEL;
    private JTable TableResActions;
    private JScrollPane SPTexte;
    private JScrollPane SPEtatLimite;
    private JScrollPane SPActions;
    private JLabel JLInfos;
    private DAffEtatLimite DAEL;
    private DCasDeCharge DCDC;

    public PResultats(ResSimpTableModelEL ModelEL, ResSimpTableModelActions ModelActions, CastorMain CS) {
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = CS;
        this.DCDC = new DCasDeCharge(this.parent, false, null, null, null);
        this.DAEL = new DAffEtatLimite((Frame)this.parent, false);
        TableSorter model = new TableSorter(ModelEL);
        this.TableResEL.setSelectionMode(0);
        model.addTableModelListener(this.TableResEL);
        model.addMouseListenerToHeaderInTable(this.TableResEL);
        this.TableResEL.setModel(model);
        this.TableResActions.setSelectionMode(0);
        this.TableResActions.setModel(ModelActions);
    }

    private void jbInit() {
        this.panelDonnees = new JPanel();
        this.panelEtatLimite = new JPanel();
        this.panelActions = new JPanel();
        this.JLInfos = new JLabel();
        this.SPTexte = new JScrollPane();
        this.SPEtatLimite = new JScrollPane();
        this.SPActions = new JScrollPane();
        this.TableResEL = new JTable();
        this.TableResActions = new JTable();
        JLabel jLabelVerifEL = new JLabel();
        JLabel jLabelActions = new JLabel();
        this.TableResActions.getTableHeader().setReorderingAllowed(false);
        this.TableResEL.getTableHeader().setReorderingAllowed(false);
        jLabelVerifEL.setFont(new Font("MS Sans Serif", 1, 12));
        jLabelVerifEL.setText("V\u00e9rification des \u00e9tats limites");
        jLabelActions.setFont(new Font("MS Sans Serif", 1, 12));
        jLabelActions.setText("Actions");
        this.setLayout(new GridBagLayout());
        this.setMinimumSize(new Dimension(5, 5));
        this.setPreferredSize(new Dimension(5, 5));
        this.SPTexte.setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPTexte.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPTexte.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPEtatLimite.setVerticalScrollBarPolicy(20);
        this.SPEtatLimite.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPEtatLimite.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPActions.setVerticalScrollBarPolicy(20);
        this.SPActions.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SPActions.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.TableResEL.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"", "", "", ""}));
        this.TableResActions.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"", "", "", ""}));
        this.TableResEL.addMouseListener(new MouseAdapter(){

            public void mouseClicked(MouseEvent evt) {
                PResultats.this.TableResMouseClicked(evt);
            }
        });
        this.JLInfos.setMaximumSize(new Dimension(0, 0));
        this.JLInfos.setMinimumSize(new Dimension(0, 0));
        this.JLInfos.setVerticalAlignment(1);
        this.add((Component)this.SPTexte, new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 11, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)this.SPEtatLimite, new GridBagConstraints(0, 2, 1, 1, 1.0, 1.0, 15, 2, new Insets(0, 0, 0, 0), 0, -27));
        this.add((Component)this.SPActions, new GridBagConstraints(0, 4, 1, 0, 1.0, 1.0, 15, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)jLabelVerifEL, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 15, 3, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)jLabelActions, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 15, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.SPTexte.setViewportView(this.JLInfos);
        this.SPEtatLimite.setViewportView(this.TableResEL);
        this.SPActions.setViewportView(this.TableResActions);
    }

    private void TableResMouseClicked(MouseEvent evt) {
        if (evt.getClickCount() == 2 && evt.getButton() == 1) {
            if (this.TableResEL.getValueAt(this.TableResEL.getSelectedRow(), this.TableResEL.getSelectedColumn()) instanceof ImageIcon) {
                String nomCDC = (String)this.TableResEL.getValueAt(this.TableResEL.getSelectedRow(), 0);
                StabiliteExterne SE = (StabiliteExterne)this.parent.getLePDC().getLesSE().elementAt(this.parent.getLePDC().getPosCDC(nomCDC));
                TreeMap lResDet = new TreeMap();
                String EL = "";
                int i = 0;
                switch (this.TableResEL.getSelectedColumn()) {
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
                    String nom = (String)this.TableResEL.getValueAt(this.TableResEL.getSelectedRow(), 0);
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
                    String nom = (String)this.TableResEL.getValueAt(this.TableResEL.getSelectedRow(), 0);
                    CasDeCharge CDC = this.parent.getLePDC().getCdc(nom);
                    String s = CDC.getSituation() == 2 ? "Accidentelle" : "En cours de construction :\n         une lave a \u00e9t\u00e9 d\u00e9finie!";
                    JOptionPane.showMessageDialog(this, "Pas de calcul des ELS en situation " + s, "Information", 2);
                }
            } else if (this.TableResEL.getSelectedColumn() == 0) {
                String nom = (String)this.TableResEL.getValueAt(this.TableResEL.getSelectedRow(), 0);
                CasDeCharge CDC = this.parent.getLePDC().getCdc(nom);
                this.DCDC.setOptions(this.parent.getLePDC().getOptions());
                this.DCDC.setCDC(CDC);
                this.DCDC.setVisible(true);
            }
        }
    }

    public void setDonnees(String s) {
        this.JLInfos.setText(s);
    }

    public int getTypeRes() {
        return this.typeRes;
    }

    public void setTypeRes(int typeRes) {
        this.typeRes = typeRes;
    }

    public JLabel getJLInfos() {
        return this.JLInfos;
    }

    public JTable getTableResEL() {
        return this.TableResEL;
    }

    public JTable getTableResActions() {
        return this.TableResActions;
    }

    public JLabel getDonneesImpression() {
        int j;
        int i;
        int k;
        JLabel donnees = new JLabel();
        donnees = this.JLInfos;
        String don = this.JLInfos.getText();
        if (this.TableResEL.getRowCount() != 0) {
            int nbColonne = this.TableResEL.getColumnCount();
            int nbLigne = this.TableResEL.getRowCount();
            don = don.substring(0, don.indexOf("</HTML>"));
            don = String.valueOf(don) + "<p></p><p><B>Tableau r\u00e9capitulatif des \u00e9tats limites : </B></P><p></p>";
            don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"2\">";
            don = String.valueOf(don) + "<TR>";
            k = 0;
            while (k < nbColonne) {
                don = String.valueOf(don) + "<TD align=\"center\">" + this.TableResEL.getColumnName(k) + "</TD>";
                ++k;
            }
            don = String.valueOf(don) + "</TR>";
            i = 0;
            while (i < nbLigne) {
                don = String.valueOf(don) + "<TR>";
                j = 0;
                while (j < nbColonne) {
                    don = this.TableResEL.getValueAt(i, j).toString().endsWith(".GIF") ? String.valueOf(don) + "<TD align=\"center\"><IMG SRC='" + this.TableResEL.getValueAt(i, j) + "' width='10' height='10'></TD>" : String.valueOf(don) + "<TD align=\"center\">" + this.TableResEL.getValueAt(i, j) + "</TD>";
                    ++j;
                }
                don = String.valueOf(don) + "</TR>";
                ++i;
            }
            don = String.valueOf(don) + "</table><P></P>";
        }
        if (this.TableResActions.getRowCount() != 0) {
            int nbColonneA = this.TableResActions.getColumnCount();
            int nbLigneA = this.TableResActions.getRowCount();
            don = String.valueOf(don) + "<p></p><p><B>Tableau r\u00e9capitulatif des actions : </B></P>";
            don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"2\">";
            don = String.valueOf(don) + "<TR>";
            k = 0;
            while (k < nbColonneA) {
                don = String.valueOf(don) + "<TD align=\"center\">" + this.TableResActions.getColumnName(k) + " </TD>";
                ++k;
            }
            don = String.valueOf(don) + "</TR>";
            i = 0;
            while (i < nbLigneA) {
                don = String.valueOf(don) + "<TR>";
                j = 0;
                while (j < nbColonneA) {
                    don = String.valueOf(don) + "<TD align=\"center\">" + this.TableResActions.getValueAt(i, j) + "</TD>";
                    ++j;
                }
                don = String.valueOf(don) + "</TR>";
                ++i;
            }
            don = String.valueOf(don) + "</table>";
        }
        don = String.valueOf(don) + "</BODY></html>";
        donnees.setText(don);
        return donnees;
    }
}

