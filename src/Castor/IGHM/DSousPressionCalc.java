/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.SousPression;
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
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class DSousPressionCalc
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private DCasDeCharge parent;
    private boolean OK;
    SousPression sousPression = new SousPression();
    private int methode;
    private double coeffSP = 0.0;
    private double hauteurAval = 0.0;
    private double nivEauAval = 0.0;
    private JLabel jlabelUniteHAtAval;
    private JTextField fieldHAtAval;
    private JTextField fieldNivEau;
    private JRadioButton radioButMethode1;
    private JLabel jlabelCoeffSP;
    private JLabel jlabelMethodeCalcul;
    private JTextField fieldCoeffSP;
    private ButtonGroup butGroupMethode;
    private JLabel jlabelNivEauAval;
    private JPanel panel;
    private JButton boutonAnnuler;
    private JRadioButton radioButMethode2;
    private JButton boutonValider;
    private JLabel jlabeluniteNivEauAval;
    private JLabel jlabelHAtAval;

    public DSousPressionCalc(DCasDeCharge parent, boolean modal) {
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
        this.panel = new JPanel();
        this.butGroupMethode = new ButtonGroup();
        this.jlabelCoeffSP = new JLabel();
        this.jlabelNivEauAval = new JLabel();
        this.jlabelMethodeCalcul = new JLabel();
        this.radioButMethode1 = new JRadioButton();
        this.radioButMethode2 = new JRadioButton();
        this.fieldCoeffSP = new JTextField();
        this.fieldNivEau = new JTextField();
        this.jlabelUniteHAtAval = new JLabel();
        this.jlabelHAtAval = new JLabel();
        this.fieldHAtAval = new JTextField();
        this.jlabeluniteNivEauAval = new JLabel();
        this.boutonValider = new JButton();
        this.boutonAnnuler = new JButton();
        this.setTitle("Calcul des sous-pressions");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DSousPressionCalc.this.closeDialog(evt);
            }
        });
        this.panel.setLayout(new GridBagLayout());
        this.jlabelCoeffSP.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelCoeffSP.setText("Coefficient de sous-pression");
        this.panel.setMaximumSize(new Dimension(380, 240));
        this.panel.setMinimumSize(new Dimension(380, 240));
        this.panel.setPreferredSize(new Dimension(380, 240));
        this.jlabelNivEauAval.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelNivEauAval.setText("Hauteur d'eau \u00e0 l'aval");
        this.jlabelMethodeCalcul.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelMethodeCalcul.setText("M\u00e9thode");
        this.radioButMethode1.setFont(new Font("MS Sans Serif", 1, 11));
        this.radioButMethode1.setSelected(true);
        this.radioButMethode1.setText("1");
        this.radioButMethode1.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DSousPressionCalc.this.RBMethode1ActionPerformed(evt);
            }
        });
        this.fieldCoeffSP.setMinimumSize(new Dimension(100, 21));
        this.fieldCoeffSP.setPreferredSize(new Dimension(100, 21));
        this.fieldNivEau.setMinimumSize(new Dimension(100, 21));
        this.fieldNivEau.setPreferredSize(new Dimension(100, 21));
        this.fieldHAtAval.setMinimumSize(new Dimension(100, 21));
        this.fieldHAtAval.setPreferredSize(new Dimension(100, 21));
        this.butGroupMethode.add(this.radioButMethode1);
        this.radioButMethode2.setFont(new Font("MS Sans Serif", 1, 11));
        this.radioButMethode2.setText("2");
        this.radioButMethode2.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DSousPressionCalc.this.RBMethode2ActionPerformed(evt);
            }
        });
        this.butGroupMethode.add(this.radioButMethode2);
        this.jlabelUniteHAtAval.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUniteHAtAval.setText("m");
        this.boutonValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.boutonValider.setText("Valider");
        this.boutonValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DSousPressionCalc.this.BValiderActionPerformed(evt);
            }
        });
        this.boutonAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.boutonAnnuler.setText("Annuler");
        this.boutonAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DSousPressionCalc.this.BAnnulerActionPerformed(evt);
            }
        });
        this.jlabelHAtAval.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelHAtAval.setText("Hauteur de l'atterrissement \u00e0 l'aval");
        this.jlabeluniteNivEauAval.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabeluniteNivEauAval.setText("m");
        this.panel.add((Component)this.jlabelHAtAval, new GridBagConstraints(0, 4, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 20, 47), 0, 0));
        this.panel.add((Component)this.jlabeluniteNivEauAval, new GridBagConstraints(4, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 5), 0, 0));
        this.panel.add((Component)this.jlabelNivEauAval, new GridBagConstraints(0, 3, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panel.add((Component)this.fieldNivEau, new GridBagConstraints(3, 3, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.fieldNivEau.setEditable(false);
        this.panel.add((Component)this.fieldHAtAval, new GridBagConstraints(3, 4, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 20, 0), 0, 0));
        this.fieldHAtAval.setEditable(false);
        this.panel.add((Component)this.jlabelUniteHAtAval, new GridBagConstraints(4, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 10, 5), 0, 0));
        this.panel.add((Component)this.jlabelMethodeCalcul, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panel.add((Component)this.radioButMethode1, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.panel.add((Component)this.radioButMethode2, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(2, 5, 5, 0), 0, 0));
        this.panel.add((Component)this.jlabelCoeffSP, new GridBagConstraints(0, 0, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panel.add((Component)this.fieldCoeffSP, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.panel.add((Component)this.boutonAnnuler, new GridBagConstraints(3, 5, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, -15, 0, 0), 0, 0));
        this.panel.add((Component)this.boutonValider, new GridBagConstraints(1, 5, 1, 1, 0.0, 0.0, 13, 0, new Insets(0, 20, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.panel, "Center");
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(380, 240));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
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
            if (this.radioButMethode2.isSelected()) {
                this.hauteurAval = new Double(this.fieldHAtAval.getText());
                this.nivEauAval = new Double(this.fieldNivEau.getText());
                this.sousPression.setHauteurAval(this.hauteurAval);
                this.sousPression.setNivEauAval(this.nivEauAval);
                this.methode = 2;
                this.sousPression.setMethode(2);
            } else {
                this.methode = 1;
                this.sousPression.setMethode(1);
            }
            this.coeffSP = Double.parseDouble(this.fieldCoeffSP.getText());
            this.sousPression.setCoeffSP(this.coeffSP);
            this.sousPression.calculerSousPressions(this.coeffSP, this.parent.getCasDeCharge().getHautAtAmont(), this.sousPression.getHauteurAval(), this.parent.getCasDeCharge().getHautEcoul(), this.sousPression.getNivEauAval(), this.sousPression.getMethode());
            this.parent.getCasDeCharge().setSousPression(this.sousPression);
            this.OK = true;
            this.setVisible(false);
            this.dispose();
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.setVisible(false);
        this.dispose();
    }

    private void RBMethode1ActionPerformed(ActionEvent evt) {
        this.initMethode1();
    }

    private void RBMethode2ActionPerformed(ActionEvent evt) {
        this.initMethode2();
    }

    private void initMethode1() {
        this.fieldHAtAval.setEditable(false);
        this.fieldHAtAval.setText("");
        this.fieldNivEau.setEditable(false);
        this.fieldNivEau.setText("");
    }

    private void initMethode2() {
        this.fieldHAtAval.setEditable(true);
        this.fieldNivEau.setEditable(true);
        if (this.sousPression.getHauteurAval() > this.sousPression.getMinHauteurAval()) {
            this.fieldHAtAval.setText(Double.toString(this.sousPression.getHauteurAval()));
        } else {
            this.fieldHAtAval.setText(Double.toString(this.sousPression.getMinHauteurAval()));
        }
        if (this.sousPression.getNivEauAval() > this.sousPression.getMinNivEauAval()) {
            this.fieldNivEau.setText(Double.toString(this.sousPression.getNivEauAval()));
        } else {
            this.fieldNivEau.setText(Double.toString(this.sousPression.getMinNivEauAval()));
        }
    }

    private boolean champsBons() {
        boolean bon = true;
        if (bon) {
            try {
                double coeff = Double.parseDouble(this.fieldCoeffSP.getText());
                if (coeff < this.sousPression.getMinCoeffSP() || coeff > this.sousPression.getMaxCoeffSP()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "Le coefficient de sous-pression doit \u00eatre compris entre " + this.sousPression.getMinCoeffSP() + " et " + this.sousPression.getMaxCoeffSP(), "Erreur", 0);
                    this.fieldCoeffSP.requestFocusInWindow();
                    this.fieldCoeffSP.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de coefficient de sous-pression.", "Erreur", 0);
                bon = false;
                this.fieldCoeffSP.requestFocusInWindow();
                this.fieldCoeffSP.selectAll();
            }
        }
        double eauAval = 0.0;
        double hautAttAval = 0.0;
        if (bon && this.radioButMethode2.isSelected()) {
            try {
                eauAval = Double.parseDouble(this.fieldNivEau.getText());
                if (eauAval < this.sousPression.getMinNivEauAval() || eauAval > this.sousPression.getMaxNivEauAval()) {
                    JOptionPane.showMessageDialog(this, "La hauteur d'eau \u00e0 l'aval doit \u00eatre comprise entre " + this.sousPression.getMinNivEauAval() + " m et " + this.sousPression.getMaxNivEauAval() + " m.", "Erreur", 0);
                    bon = false;
                    this.fieldNivEau.requestFocusInWindow();
                    this.fieldNivEau.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'hauteur d'eau \u00e0 l'aval.", "Erreur", 0);
                bon = false;
                this.fieldNivEau.requestFocusInWindow();
                this.fieldNivEau.selectAll();
            }
        }
        if (bon && this.radioButMethode2.isSelected()) {
            try {
                hautAttAval = Double.parseDouble(this.fieldHAtAval.getText());
                if (hautAttAval < this.sousPression.getMinHauteurAval() || hautAttAval > this.sousPression.getMaxHauteurAval()) {
                    JOptionPane.showMessageDialog(this, "La hauteur d'atterrissement \u00e0 l'aval doit \u00eatre comprise entre " + this.sousPression.getMinHauteurAval() + " m et " + this.sousPression.getMaxHauteurAval() + " m.", "Erreur", 0);
                    bon = false;
                    this.fieldHAtAval.requestFocusInWindow();
                    this.fieldHAtAval.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'hauteur d'atterrissement \u00e0 l'aval.", "Erreur", 0);
                bon = false;
                this.fieldHAtAval.requestFocusInWindow();
                this.fieldHAtAval.selectAll();
            }
        }
        if (bon && this.radioButMethode2.isSelected()) {
            if (eauAval > this.parent.getCastorMain().getLePDC().getHautTotale()) {
                JOptionPane.showMessageDialog(this, "Attention, le niveau de l'eau \u00e0 l'aval d\u00e9passe la hauteur du barrage.", "Erreur d'hauteur d'eau \u00e0 l'aval", 1);
            }
            if (eauAval + hautAttAval > this.parent.getCastorMain().getLePDC().getHautTotale()) {
                JOptionPane.showMessageDialog(this, "Attention, l'atterrissement et le niveau de l'eau \u00e0 l'aval d\u00e9passe la hauteur du barrage.", "Erreur d'hauteur d'eau \u00e0 l'aval", 1);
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
            this.methode = this.parent.getCasDeCharge().getSousPression().getMethode();
            if (this.methode == 1) {
                this.initMethode1();
                this.radioButMethode1.setSelected(true);
            } else {
                this.initMethode2();
                this.radioButMethode2.setSelected(true);
            }
            this.fieldCoeffSP.setText(Double.toString(this.sousPression.getCoeffSP()));
            this.fieldCoeffSP.setEditable(true);
            this.panel.getRootPane().setDefaultButton(this.boutonValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    public boolean isOK() {
        return this.OK;
    }

    public int getMethode() {
        return this.methode;
    }
}

