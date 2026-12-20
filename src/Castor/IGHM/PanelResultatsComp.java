/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import Castor.GestionAffichage.DecoderResultats;
import Castor.IGHM.CompStructTableModel;
import Castor.IGHM.DAffEtatLimite;
import java.awt.Color;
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
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PanelResultatsComp
extends JPanel {
    private CastorMain parent;
    private JScrollPane SP1;
    private JScrollPane SP2;
    private JLabel TPInfos;
    private JTable TableRes;
    private JLabel jLabelVerifEL;
    private DAffEtatLimite DAEL;

    public PanelResultatsComp(CompStructTableModel Model, CastorMain castorMain) {
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = castorMain;
        this.DAEL = new DAffEtatLimite((Frame)this.parent, false);
        this.TableRes.setSelectionMode(0);
        this.TableRes.setAutoCreateColumnsFromModel(true);
        this.TableRes.setModel(Model);
    }

    private void jbInit() {
        this.jLabelVerifEL = new JLabel();
        this.SP1 = new JScrollPane();
        this.SP2 = new JScrollPane();
        this.TPInfos = new JLabel();
        this.TableRes = new JTable();
        this.TableRes.getTableHeader().setReorderingAllowed(false);
        this.setLayout(new GridBagLayout());
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        this.setMinimumSize(new Dimension(5, 5));
        this.setPreferredSize(new Dimension(5, 5));
        this.SP1.setVerticalScrollBarPolicy(20);
        this.SP1.setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SP1.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SP1.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SP2.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.SP2.setVerticalScrollBarPolicy(20);
        this.SP2.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.TableRes.setModel(new DefaultTableModel(new Object[][]{new Object[8], new Object[8]}, new String[]{"", "", "", "", "", "", "", ""}));
        this.TableRes.addMouseListener(new MouseAdapter(){

            public void mouseClicked(MouseEvent evt) {
                PanelResultatsComp.this.TableResMouseClicked(evt);
            }
        });
        this.jLabelVerifEL.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelVerifEL.setText("V\u00e9rification des \u00e9tats limites");
        this.add((Component)this.SP1, new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 11, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.SP1.setViewportView(this.TPInfos);
        this.add((Component)this.SP2, new GridBagConstraints(0, 2, 0, 0, 1.0, 1.0, 15, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.add((Component)this.jLabelVerifEL, new GridBagConstraints(0, 1, 0, 1, 0.0, 0.0, 10, 3, new Insets(0, 0, 0, 0), 0, 0));
        this.SP2.setViewportView(this.TableRes);
    }

    private void TableResMouseClicked(MouseEvent evt) {
        Object Im;
        if (evt.getClickCount() == 2 && evt.getButton() == 1 && (Im = this.TableRes.getValueAt(this.TableRes.getSelectedRow(), this.TableRes.getSelectedColumn())) instanceof ImageIcon) {
            String nomCDC = (String)this.TableRes.getValueAt(this.TableRes.getSelectedRow(), 1);
            CasDeCharge CDC = this.parent.getLePDC().getCdc(nomCDC);
            int indiceLigne = this.TableRes.getSelectedRow();
            int nbCDC = this.parent.getLePDC().getLesCDC().size();
            int debut = 3 * (nbCDC - 1);
            boolean trouve = false;
            while (debut >= 0 && !trouve) {
                if (debut == indiceLigne) {
                    trouve = true;
                }
                debut -= 3;
            }
            StabiliteExterne SE = new StabiliteExterne();
            if (trouve) {
                SE = (StabiliteExterne)this.parent.getLePDC().getLesSE().elementAt(this.parent.getLePDC().getPosCDC(nomCDC));
            } else {
                PlanDeCoupe coupe = (PlanDeCoupe)this.parent.getProjet().getLesCoupesComparees().get(this.parent.getLePDC().getNom());
                SE = (StabiliteExterne)coupe.getLesSE().elementAt(coupe.getPosCDC(nomCDC));
            }
            TreeMap lResDet = new TreeMap();
            String EL = "";
            int i = 0;
            int de = this.TableRes.getSelectedColumn();
            switch (this.TableRes.getSelectedColumn()) {
                case 3: {
                    lResDet = SE.getResDetailleELUMobSol();
                    EL = "ELUMobSol";
                    i = 3;
                    break;
                }
                case 4: {
                    lResDet = SE.getResDetailleELSMobSol();
                    EL = "ELSMobSol";
                    i = 1;
                    break;
                }
                case 5: {
                    lResDet = SE.getResDetailleELUGlissement();
                    EL = "ELUGlissement";
                    i = 2;
                    break;
                }
                case 6: {
                    lResDet = SE.getResDetailleELSDecompSol();
                    EL = "ELSDecompSol";
                    i = 0;
                    break;
                }
                case 7: {
                    lResDet = SE.getResDetailleELURenversement();
                    EL = "ELURenversement";
                    i = 4;
                }
            }
            try {
                String informations = DecoderResultats.DecodageExpert(CDC, lResDet, i);
                this.DAEL.setText(informations);
                this.DAEL.setLeCDC(CDC);
                this.DAEL.setLesRes(lResDet);
                this.DAEL.setTitre(EL);
                this.DAEL.setVisible(true);
            }
            catch (NullPointerException e) {
                String s = CDC.getSituation() == 2 ? "accidentelle" : "en cours de construction.<P>Une lave a \u00e9t\u00e9 d\u00e9finie.</P>";
                s = String.valueOf(s) + "</html>";
                JOptionPane.showMessageDialog(this, "<html>Pas de calcul des ELS en situation " + s, "Information", 2);
            }
        }
    }

    public void setDonnees(String s) {
        this.TPInfos.setText(s);
    }

    public JTable getTableRes() {
        return this.TableRes;
    }

    public JLabel getTPInfos() {
        return this.TPInfos;
    }

    public JLabel getDonneesImpression() {
        JLabel donnees = new JLabel();
        String don = this.getTPInfos().getText();
        int nbColonne = this.getTableRes().getColumnCount();
        int nbLigne = this.getTableRes().getRowCount();
        if (nbLigne != 0) {
            don = don.substring(0, don.indexOf("</HTML>"));
            don = String.valueOf(don) + "<p><b>Tableau r\u00e9capitulatif des donn\u00e9es g\u00e9otechniques utilis\u00e9es pour chaque cas de charge : </b></P><P></P>";
            don = String.valueOf(don) + "<table border cellspacing=\"0\" cellpadding=\"0\">";
            don = String.valueOf(don) + "<TR>";
            int k = 0;
            while (k < nbColonne) {
                don = String.valueOf(don) + "<TD align=\"center\">" + this.getTableRes().getColumnName(k) + " </TD>";
                ++k;
            }
            don = String.valueOf(don) + "</TR>";
            int i = 0;
            while (i < nbLigne) {
                don = String.valueOf(don) + "<TR>";
                int j = 0;
                while (j < nbColonne) {
                    don = this.getTableRes().getValueAt(i, j).toString().endsWith(".GIF") ? String.valueOf(don) + "<TD align=\"center\"><IMG SRC='" + this.getTableRes().getValueAt(i, j) + "' width='10' height='10'></TD>" : String.valueOf(don) + "<TD align=\"center\">" + this.getTableRes().getValueAt(i, j) + "</TD>";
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

