/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.CastorMain;
import Castor.IGHM.BilanDonneesTableModel;
import Castor.IGHM.DCasDeCharge;
import Castor.IGHM.TableSorter;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PDonnees
extends JPanel {
    private TableSorter Model;
    private CastorMain parent;
    private DCasDeCharge DCDC;
    private JScrollPane jScrollPane1;
    private JScrollPane jScrollPane2;
    private JTable TableCDCs;
    private JLabel jLabelDonnees;
    private JLabel jLabelBilanCDC;

    public PDonnees(BilanDonneesTableModel model, CastorMain parent, DCasDeCharge dcdc) {
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        if (model != null) {
            this.Model = new TableSorter(model);
            this.Model.addTableModelListener(this.TableCDCs);
            this.Model.addMouseListenerToHeaderInTable(this.TableCDCs);
            this.TableCDCs.setModel(this.Model);
            this.TableCDCs.setSelectionMode(0);
        }
        this.parent = parent;
        this.DCDC = dcdc;
    }

    private void jbInit() {
        this.jScrollPane1 = new JScrollPane();
        this.jLabelDonnees = new JLabel();
        this.jScrollPane2 = new JScrollPane();
        this.TableCDCs = new JTable();
        this.jLabelBilanCDC = new JLabel();
        this.setLayout(new GridBagLayout());
        this.setMinimumSize(new Dimension(5, 5));
        this.setPreferredSize(new Dimension(5, 5));
        this.jScrollPane1.setVerticalScrollBarPolicy(20);
        this.jScrollPane1.setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jScrollPane1.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jScrollPane1.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jLabelDonnees.setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jLabelDonnees.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jLabelDonnees.setVerticalAlignment(1);
        this.jScrollPane1.setViewportView(this.jLabelDonnees);
        this.jLabelBilanCDC.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelBilanCDC.setText("Bilan des cas de charge");
        this.jScrollPane2.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.add((Component)this.jScrollPane1, new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 10, 2, new Insets(0, 0, 0, 0), 0, 250));
        this.jScrollPane2.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.jScrollPane2.setVerticalScrollBarPolicy(20);
        this.TableCDCs.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"", "", "", ""}));
        this.TableCDCs.addFocusListener(new FocusAdapter(){

            public void focusLost(FocusEvent evt) {
                PDonnees.this.TableCDCsFocusLost(evt);
            }
        });
        this.TableCDCs.addMouseListener(new MouseAdapter(){

            public void mouseClicked(MouseEvent evt) {
                PDonnees.this.TableCDCsMouseClicked(evt);
            }
        });
        this.jScrollPane2.setViewportView(this.TableCDCs);
        this.add((Component)this.jScrollPane2, new GridBagConstraints(0, 3, 1, 1, 0.0, 1.0, 10, 3, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)this.jLabelBilanCDC, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
    }

    private void TableCDCsMouseClicked(MouseEvent evt) {
        if (evt.getClickCount() == 2 && evt.getButton() == 1 && this.TableCDCs.getSelectedColumn() == 0) {
            String nom = (String)this.TableCDCs.getValueAt(this.TableCDCs.getSelectedRow(), 0);
            CasDeCharge CDC = this.parent.getLePDC().getCdc(nom);
            this.DCDC.setOptions(this.parent.getLePDC().getOptions());
            this.DCDC.setCDC(CDC);
            this.DCDC.setFenOrigine(0);
            this.DCDC.setModification(true);
            this.DCDC.setVisible(true);
        }
    }

    private void TableCDCsFocusLost(FocusEvent evt) {
    }

    public void setDonnees(String s) {
        this.jLabelDonnees.setText(s);
    }

    public JLabel getJLabelDonnees() {
        return this.jLabelDonnees;
    }

    public JTable getTableCDCs() {
        return this.TableCDCs;
    }

    public String getDonnees() {
        return this.jLabelDonnees.getText();
    }

    public JLabel getDonneesImpression() {
        JLabel donnees = new JLabel();
        donnees = this.jLabelDonnees;
        String don = this.jLabelDonnees.getText();
        int nbColonne = this.TableCDCs.getColumnCount();
        int nbLigne = this.TableCDCs.getRowCount();
        if (nbLigne != 0) {
            don = don.substring(0, don.indexOf("</HTML>"));
            don = String.valueOf(don) + "<p><B>Tableau r\u00e9capitulatif des donn\u00e9es g\u00e9otechniques utilis\u00e9es pour chaque cas de charge : </B></P><p></p>";
            don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"0\">";
            don = String.valueOf(don) + "<TR>";
            int k = 0;
            while (k < nbColonne) {
                don = String.valueOf(don) + "<TD align=\"center\">" + this.TableCDCs.getColumnName(k) + " </TD>";
                ++k;
            }
            don = String.valueOf(don) + "</TR>";
            int i = 0;
            while (i < nbLigne) {
                don = String.valueOf(don) + "<TR>";
                int j = 0;
                while (j < nbColonne) {
                    don = String.valueOf(don) + "<TD align=\"center\">" + this.TableCDCs.getValueAt(i, j) + "</TD>";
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

