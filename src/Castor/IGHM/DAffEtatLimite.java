/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.CastorMain;
import Castor.ES.PrintFrame;
import Castor.GestionAffichage.DecoderResultats;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.util.TreeMap;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JScrollPane;

public class DAffEtatLimite
extends JDialog {
    private TreeMap lesRes;
    private CasDeCharge leCDC;
    private CastorMain parent;
    JScrollPane scrollPane = new JScrollPane();
    JLabel JLabelTexte = new JLabel();

    public DAffEtatLimite(Frame parent, boolean modal) {
        super(parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = (CastorMain)parent;
    }

    private void jbInit() throws Exception {
        this.getContentPane().setLayout(new GridBagLayout());
        this.JLabelTexte.setVerticalAlignment(1);
        this.getContentPane().add((Component)this.scrollPane, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 1, 1));
        this.scrollPane.setMaximumSize(new Dimension(450, 300));
        this.scrollPane.setMinimumSize(new Dimension(450, 300));
        this.scrollPane.setPreferredSize(new Dimension(450, 300));
        this.scrollPane.getViewport().add((Component)this.JLabelTexte, null);
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(450, 300));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
    }

    private int recupEtatLimite() {
        String EL = this.getTitle();
        int i = 0;
        if (EL.equals("ELUMobSol")) {
            i = 3;
        }
        if (EL.equals("ELSMobSol")) {
            i = 1;
        }
        if (EL.equals("ELSDecompSol")) {
            i = 0;
        }
        if (EL.equals("ELUGlissement")) {
            i = 2;
        }
        if (EL.equals("ELURenversement")) {
            i = 4;
        }
        return i;
    }

    private void BExpertActionPerformed(ActionEvent evt) {
        String informations = DecoderResultats.DecodageExpert(this.leCDC, this.lesRes, this.recupEtatLimite());
        this.setText("<HTML><p></p><BLOCKQUOTE style=\"MARGIN-LEFT: 10px \"><p>" + informations + "</p></BLOCKQUOTE></HTML>");
    }

    private void BDetaillesActionPerformed(ActionEvent evt) {
        String informations = DecoderResultats.DecodageDetaille(this.leCDC, this.lesRes, this.recupEtatLimite());
        this.setText("<HTML><p></p><BLOCKQUOTE style=\"MARGIN-LEFT: 10px \"><p>" + informations + "</p></BLOCKQUOTE></HTML>");
    }

    private void BSynthActionPerformed(ActionEvent evt) {
    }

    private void BQuitterActionPerformed(ActionEvent evt) {
        this.setVisible(false);
    }

    private void BImprimerActionPerformed(ActionEvent evt) {
        PrintFrame.printComp(this.JLabelTexte, null, null, null, this.parent);
        this.repaint();
    }

    public void setText(String n) {
        String infos = "<HTML><table><TR><TD width=\"25%\"><IMG SRC='" + this.parent.getLogo() + "' width='50'></TD>";
        infos = String.valueOf(infos) + "<TD align=\"center\" width=\"85%\"><p><B>Projet : </B>" + this.parent.getProjet().getNom() + "</P>";
        infos = String.valueOf(infos) + "<p><b>V\u00e9rification de la stabilit\u00e9 externe</p>";
        infos = String.valueOf(infos) + "<p><b>D\u00e9tail d'un \u00e9tat limite</p></TD></TR></table>";
        infos = String.valueOf(infos) + "<P></P>" + n + "</html>";
        this.JLabelTexte.setText(infos);
    }

    public void setTitre(String n) {
        this.setTitle(n);
    }

    public TreeMap getLesRes() {
        return this.lesRes;
    }

    public void setLesRes(TreeMap lesRes) {
        this.lesRes = lesRes;
    }

    public void setLeCDC(CasDeCharge leCDC) {
        this.leCDC = leCDC;
    }

    public void windowClose(WindowEvent evt) {
        this.dispose();
    }
}

