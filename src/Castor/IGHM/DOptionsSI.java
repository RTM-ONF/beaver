/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.CastorMain;
import Castor.IGHM.DOptionsSI_RBEurocode_actionAdapter;
import java.awt.Component;
import java.awt.DefaultKeyboardFocusManager;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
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

public class DOptionsSI
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private OptionsDeCalcul options;
    private CastorMain parent;
    private JPanel Panel;
    private ButtonGroup BGCalcul;
    private JLabel jLabelChoixTypeCalcul;
    private JRadioButton RBBael;
    private JRadioButton RBEurocode;
    private JButton BValider;
    private JButton BAnnuler;

    public DOptionsSI(Frame parent, boolean modal) {
        super(parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = (CastorMain)parent;
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.jLabelChoixTypeCalcul = new JLabel();
        this.BGCalcul = new ButtonGroup();
        this.RBBael = new JRadioButton();
        this.RBEurocode = new JRadioButton();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.getContentPane().setLayout(new GridBagLayout());
        this.Panel.setLayout(new GridBagLayout());
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DOptionsSI.this.closeDialog(evt);
            }
        });
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsSI.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsSI.this.BAnnulerActionPerformed(evt);
            }
        });
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = 11;
        this.RBBael.setAlignmentY(0.0f);
        this.RBBael.setActionCommand("BAEL");
        this.RBEurocode.setAlignmentY(0.0f);
        this.RBEurocode.setDebugGraphicsOptions(0);
        this.RBEurocode.addActionListener(new DOptionsSI_RBEurocode_actionAdapter(this));
        this.BValider.setMaximumSize(new Dimension(79, 25));
        this.BValider.setMinimumSize(new Dimension(79, 25));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(-1, -1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new Insets(0, 60, 0, 0);
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(14, 60, 0, 69);
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new Insets(7, 60, 0, 0);
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new Insets(17, 20, 18, 48);
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(17, 110, 18, 23);
        this.getContentPane().add((Component)this.RBEurocode, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.RBBael, new GridBagConstraints(1, 1, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.jLabelChoixTypeCalcul, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 18, 0, new Insets(7, 0, 17, 0), 0, 0));
        this.getContentPane().add((Component)this.BValider, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(10, 30, 0, -15), 0, 0));
        this.getContentPane().add((Component)this.BAnnuler, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(10, -15, 0, 30), 0, 0));
        this.pack();
        this.setTitle("Stabilit\u00e9 interne");
        this.jLabelChoixTypeCalcul.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelChoixTypeCalcul.setText("Type de calcul");
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setMnemonic('V');
        this.BValider.setText("Valider");
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setMnemonic('A');
        this.BAnnuler.setText("Annuler");
        this.RBBael.setText("BAEL");
        this.BGCalcul.add(this.RBBael);
        this.RBBael.setHorizontalTextPosition(4);
        this.RBEurocode.setText("EUROCODE");
        this.BGCalcul.add(this.RBEurocode);
        this.RBEurocode.setHorizontalTextPosition(4);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(258, 194));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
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
            this.parent.affichageAide("OptionsSI");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.RBBael.isSelected()) {
            this.options.setTypeCalculSI(400);
        } else {
            this.options.setTypeCalculSI(401);
        }
        this.parent.getLePDC().setOptions(this.options);
        this.parent.setProjetSauv(false);
        this.setVisible(false);
        this.dispose();
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.setVisible(false);
        this.dispose();
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setVisible(boolean b) {
        if (b) {
            this.options = this.parent.getLePDC().getOptions() != null ? this.parent.getLePDC().getOptions() : new OptionsDeCalcul();
            this.mettreAJourChamps();
            this.RBEurocode.setEnabled(true);
            this.Panel.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    private void mettreAJourChamps() {
        if (this.options.getTypeCalculSI() == 400) {
            this.RBBael.setSelected(true);
        } else {
            this.RBEurocode.setSelected(true);
        }
    }

    public void RBEurocode_actionPerformed(ActionEvent e) {
    }
}

