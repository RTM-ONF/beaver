/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.SousPression;
import Castor.ES.FormatDonnee;
import Castor.IGHM.DCasDeCharge;
import java.awt.Component;
import java.awt.DefaultKeyboardFocusManager;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.KeyEventDispatcher;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DSousPressionSaisie
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private DCasDeCharge parent;
    private boolean OK;
    SousPression sp = new SousPression();
    private JLabel jLabelUniteSPAmont;
    private JLabel jLabelPAmont;
    private JLabel jLabelUniteSPAval;
    private JLabel jLabelPAval;
    private JPanel Panel;
    private JButton BAnnuler;
    private JTextField FieldAmont;
    private JButton BValider;
    private JTextField FieldAval;

    public DSousPressionSaisie(DCasDeCharge parent, boolean modal) {
        super((Dialog)parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = parent;
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.jLabelPAmont = new JLabel();
        this.jLabelPAval = new JLabel();
        this.FieldAmont = new JTextField();
        this.FieldAval = new JTextField();
        this.jLabelUniteSPAval = new JLabel();
        this.jLabelUniteSPAmont = new JLabel();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.setTitle("Saisie manuelle des sous-pressions");
        this.jLabelPAmont.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelPAmont.setText("Pression \u00e0 l'Amont");
        this.jLabelPAval.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelPAval.setText("Pression \u00e0 l'Aval");
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Annuler");
        this.jLabelUniteSPAval.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelUniteSPAval.setText("kPa");
        this.jLabelUniteSPAmont.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelUniteSPAmont.setText("kPa");
        this.FieldAmont.setMinimumSize(new Dimension(100, 21));
        this.FieldAmont.setPreferredSize(new Dimension(100, 21));
        this.FieldAval.setMinimumSize(new Dimension(100, 21));
        this.FieldAval.setPreferredSize(new Dimension(100, 21));
        this.Panel.setMaximumSize(new Dimension(380, 240));
        this.Panel.setMinimumSize(new Dimension(380, 240));
        this.Panel.setPreferredSize(new Dimension(380, 240));
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(380, 240));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.Panel.setLayout(new GridBagLayout());
        this.Panel.add((Component)this.jLabelPAmont, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.FieldAmont, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 10, 0, 10), 0, 0));
        this.Panel.add((Component)this.jLabelUniteSPAmont, new GridBagConstraints(2, 0, 2, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.jLabelPAval, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.FieldAval, new GridBagConstraints(1, 1, 2, 1, 0.0, 0.0, 10, 2, new Insets(0, 10, 0, 10), 0, 0));
        this.Panel.add((Component)this.jLabelUniteSPAval, new GridBagConstraints(3, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.BValider, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 14, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 14, 0, new Insets(31, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.Panel, "Center");
        this.pack();
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DSousPressionSaisie.this.closeDialog(evt);
            }
        });
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DSousPressionSaisie.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DSousPressionSaisie.this.BAnnulerActionPerformed(evt);
            }
        });
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
    }

    public boolean dispatchKeyEvent(KeyEvent ke) {
        if (this.isVisible() && ke.getID() == 402) {
            this.keyReleased(ke);
        }
        return false;
    }

    public void keyPressed(KeyEvent ke) {
    }

    public void keyReleased(KeyEvent ke) {
        if (ke.getKeyCode() == 27) {
            this.BAnnulerActionPerformed(null);
        }
        if (ke.getKeyCode() == 112) {
            this.parent.getCastorMain().affichageAide("CDC");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            this.sp.setPressionAmont(new Double(this.FieldAmont.getText()));
            this.sp.setPressionAval(new Double(this.FieldAval.getText()));
            this.parent.getCasDeCharge().setSousPression(this.sp);
            this.OK = true;
            this.setVisible(false);
            this.dispose();
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.setVisible(false);
        this.dispose();
    }

    private boolean champsBons() {
        double d;
        boolean bon = true;
        try {
            d = Double.parseDouble(this.FieldAmont.getText());
            if (d < this.sp.getMinPressionAmont() || d > this.sp.getMaxPressionAmont()) {
                JOptionPane.showMessageDialog(this, "La sous-pression \u00e0 l'amont doit \u00eatre comprise entre " + this.sp.getMinPressionAmont() + " kPa et " + this.sp.getMaxPressionAmont() + " kPa.", "Erreur", 0);
                bon = false;
                this.FieldAmont.requestFocusInWindow();
                this.FieldAmont.selectAll();
            }
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de sous-pression \u00e0 l'amont.", "Erreur", 0);
            bon = false;
            this.FieldAmont.requestFocusInWindow();
            this.FieldAmont.selectAll();
        }
        if (bon) {
            try {
                d = Double.parseDouble(this.FieldAval.getText());
                if (d < this.sp.getMinPressionAval() || d > this.sp.getMaxPressionAval()) {
                    JOptionPane.showMessageDialog(this, "La sous-pression \u00e0 l'aval doit \u00eatre comprise entre " + this.sp.getMinPressionAval() + " kPa et " + this.sp.getMaxPressionAval() + " kPa.", "Erreur", 0);
                    bon = false;
                    this.FieldAval.requestFocusInWindow();
                    this.FieldAval.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de sous-pression \u00e0 l'aval.", "Erreur", 0);
                bon = false;
                this.FieldAval.requestFocusInWindow();
                this.FieldAval.selectAll();
            }
        }
        return bon;
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setVisible(boolean b) {
        if (b) {
            this.OK = false;
            this.FieldAmont.setText(FormatDonnee.FormatString(Double.toString(this.sp.getPressionAmont())));
            this.FieldAval.setText(FormatDonnee.FormatString(Double.toString(this.sp.getPressionAval())));
            this.Panel.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    public boolean isOK() {
        return this.OK;
    }
}

