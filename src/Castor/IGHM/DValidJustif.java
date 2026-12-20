/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.IGHM.DOptionsSE;
import Castor.IGHM.DPosResultante;
import java.awt.Color;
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
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.EtchedBorder;

public class DValidJustif
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private DOptionsSE parent;
    private ButtonGroup BGCalcul;
    private JRadioButton RBVerification;
    private JLabel jLabelChoixCalcul;
    private JPanel Panel;
    private JButton BAnnuler;
    private JRadioButton RBOptimisation;
    private JButton BValider;
    private DPosResultante DPosResultante;

    public DValidJustif(DOptionsSE parent, boolean modal) {
        super((Dialog)parent, modal);
        this.parent = parent;
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.Panel.getRootPane().setDefaultButton(this.BValider);
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.jLabelChoixCalcul = new JLabel();
        this.BGCalcul = new ButtonGroup();
        this.RBVerification = new JRadioButton();
        this.RBOptimisation = new JRadioButton();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.setTitle("Choix de calcul");
        this.jLabelChoixCalcul.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelChoixCalcul.setText("Quel calcul d\u00e9sirez-vous faire?");
        this.RBVerification.setFont(new Font("MS Sans Serif", 0, 12));
        this.RBVerification.setSelected(true);
        this.RBVerification.setText("V\u00e9rification de stabilit\u00e9 externe");
        this.BGCalcul.add(this.RBVerification);
        this.RBOptimisation.setFont(new Font("MS Sans Serif", 0, 12));
        this.RBOptimisation.setText("Optimisation");
        this.BGCalcul.add(this.RBOptimisation);
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Pas de calculs");
        this.Panel.setBorder(new EtchedBorder(0, Color.white, Color.black));
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(298, 229));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.getContentPane().setLayout(new GridBagLayout());
        this.Panel.setLayout(new GridBagLayout());
        this.Panel.add((Component)this.jLabelChoixCalcul, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), 0, 0));
        this.Panel.add((Component)this.RBVerification, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.RBOptimisation, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 20, 0), 0, 0));
        this.getContentPane().add((Component)this.BValider, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.getContentPane().add((Component)this.BAnnuler, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(1, 0, 0, 3, 0.0, 0.0, 10, 0, new Insets(0, 0, 10, 0), -1, 27));
        this.pack();
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DValidJustif.this.closeDialog(evt);
            }
        });
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DValidJustif.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DValidJustif.this.BAnnulerActionPerformed(evt);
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
            this.parent.getCastorMain().affichageAide("OptionsSE");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.RBVerification.isSelected()) {
            this.parent.getCastorMain().faireCalculsStabExt();
        } else {
            this.parent.getCastorMain().faireCalculsOpt();
        }
        this.parent.getCastorMain().setProjetSauv(false);
        this.parent.setVisible(false);
        this.setVisible(false);
        this.dispose();
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        if (this.parent.isOptionsModifiees()) {
            this.parent.getCastorMain().getLePDC().setStabExtCalc(false);
            this.parent.getCastorMain().getLePDC().setStabIntCalc(false);
            this.parent.getCastorMain().getLePDC().setStabOpt(false);
            this.parent.getCastorMain().getLePDC().setStabComp(false);
            this.parent.getCastorMain().autoriserCalculs();
            this.parent.getCastorMain().setProjetSauv(false);
        }
        this.setVisible(false);
        this.dispose();
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setVisible(boolean b) {
        if (b) {
            this.Panel.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }
}

