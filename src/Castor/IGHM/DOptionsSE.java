/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.CastorMain;
import Castor.IGHM.DPosResultante;
import Castor.IGHM.DValidJustif;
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

public class DOptionsSE
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private OptionsDeCalcul options;
    private CastorMain parent;
    private boolean optionsModifiees = false;
    private JLabel jLabelChoixJustif;
    private JPanel Panel;
    private JRadioButton RBBar;
    private JButton BAnnuler;
    private JButton BValider;
    private ButtonGroup BGOption;
    private JRadioButton RBAdaptation;
    private JRadioButton RBFasc62;
    private DPosResultante DPR;
    private DValidJustif DVJ;
    JLabel jLabel1 = new JLabel();
    JLabel jLabel2 = new JLabel();

    public DOptionsSE(Frame parent, boolean modal, DPosResultante DPR) {
        super(parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = (CastorMain)parent;
        this.DPR = DPR;
        this.DVJ = new DValidJustif(this, true);
    }

    private void jbInit() {
        this.BGOption = new ButtonGroup();
        this.Panel = new JPanel();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.RBFasc62 = new JRadioButton();
        this.RBBar = new JRadioButton();
        this.RBAdaptation = new JRadioButton();
        this.jLabelChoixJustif = new JLabel();
        this.getContentPane().setLayout(new GridBagLayout());
        this.setTitle("Stabilit\u00e9 externe");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DOptionsSE.this.closeDialog(evt);
            }
        });
        this.Panel.setLayout(new GridBagLayout());
        this.Panel.setMaximumSize(new Dimension(200, 200));
        this.Panel.setMinimumSize(new Dimension(200, 200));
        this.Panel.setPreferredSize(new Dimension(200, 200));
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setMaximumSize(new Dimension(80, 25));
        this.BValider.setMinimumSize(new Dimension(80, 25));
        this.BValider.setPreferredSize(new Dimension(80, 25));
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsSE.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setMaximumSize(new Dimension(80, 25));
        this.BAnnuler.setMinimumSize(new Dimension(80, 25));
        this.BAnnuler.setPreferredSize(new Dimension(80, 25));
        this.BAnnuler.setMargin(new Insets(2, 14, 2, 14));
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsSE.this.BAnnulerActionPerformed(evt);
            }
        });
        this.RBFasc62.setSelected(true);
        this.RBFasc62.setText("Fasc 62");
        this.jLabel2.setFont(new Font("MS Sans Serif", 0, 9));
        this.jLabel2.setText("<HTML><p>Le choix doit \u00eatre coh\u00e9rent avec la valeur de <br>contrainte de rupture saisie (cf. manuel utilisateur)<p></html>");
        this.BGOption.add(this.RBFasc62);
        this.RBFasc62.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsSE.this.RBFasc62ActionPerformed(evt);
            }
        });
        this.RBBar.setText("Ex_Bapolex");
        this.BGOption.add(this.RBBar);
        this.RBBar.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsSE.this.RBBarActionPerformed(evt);
            }
        });
        this.RBAdaptation.setText("Fasc 62 adaptation torrents");
        this.BGOption.add(this.RBAdaptation);
        this.RBAdaptation.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsSE.this.RBAdaptationActionPerformed(evt);
            }
        });
        this.jLabelChoixJustif.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelChoixJustif.setText("Choix du type de justification");
        this.Panel.add((Component)this.jLabel1, new GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), -227, 54));
        this.Panel.add((Component)this.RBFasc62, new GridBagConstraints(0, 1, 3, 1, 0.0, 0.0, 16, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.Panel.add((Component)this.jLabelChoixJustif, new GridBagConstraints(0, 0, 3, 1, 0.0, 0.0, 17, 0, new Insets(1, 5, 9, 0), 0, 0));
        this.Panel.add((Component)this.RBBar, new GridBagConstraints(0, 3, 3, 1, 0.0, 0.0, 17, 0, new Insets(1, 5, 29, 0), 0, 0));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(2, 4, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, -5, 0, 5), 0, 0));
        this.Panel.add((Component)this.BValider, new GridBagConstraints(0, 4, 2, 1, 0.0, 0.0, 16, 0, new Insets(0, 15, 0, 47), 6, 0));
        this.Panel.add((Component)this.jLabel2, new GridBagConstraints(1, 5, 2, 1, 0.0, 0.0, 17, 0, new Insets(6, 3, 3, 0), 183, 18));
        this.Panel.add((Component)this.RBAdaptation, new GridBagConstraints(1, 2, 2, 1, 0.0, 0.0, 16, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(0, 0, 0, 0, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 80, 30));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(310, 249));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
    }

    public boolean dispatchKeyEvent(KeyEvent ke) {
        if (this.isVisible() && !this.DPR.isVisible() && !this.DVJ.isVisible() && ke.getID() == 402) {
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
            this.parent.affichageAide("OptSE");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.RBFasc62.isSelected() && this.options.getTypeCalculSE() != 200) {
            this.options.setTypeCalculSE(200);
            this.options.setRatioRequisSolComprimeFondation(0.0);
            this.optionsModifiees = true;
        }
        if (this.RBAdaptation.isSelected() && this.options.getTypeCalculSE() != 201) {
            this.options.setTypeCalculSE(201);
            this.optionsModifiees = true;
        }
        if (this.RBBar.isSelected() && this.options.getTypeCalculSE() != 202) {
            this.options.setTypeCalculSE(202);
            this.optionsModifiees = true;
        }
        this.parent.getLePDC().setOptions(this.options);
        this.parent.setProjetSauv(false);
        this.setVisible(false);
        this.DVJ.setVisible(true);
        this.dispose();
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.RBFasc62.setSelected(true);
        this.setVisible(false);
        this.dispose();
    }

    private void RBFasc62ActionPerformed(ActionEvent evt) {
        this.options.setTypeCalculSE(200);
    }

    private void RBAdaptationActionPerformed(ActionEvent evt) {
        this.options.setTypeCalculSE(201);
        this.DPR.setOptions(this.options);
        this.DPR.setVisible(true);
    }

    private void RBBarActionPerformed(ActionEvent evt) {
        this.options.setTypeCalculSE(202);
        this.DPR.setOptions(this.options);
        this.DPR.setVisible(true);
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setVisible(boolean b) {
        if (b) {
            this.options = this.parent.getLePDC().getOptions() != null ? this.parent.getLePDC().getOptions() : new OptionsDeCalcul();
            this.mettreAJourChamps();
            this.Panel.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    private void mettreAJourChamps() {
        if (this.options.getTypeCalculSE() == 200) {
            this.RBFasc62.setSelected(true);
        }
        if (this.options.getTypeCalculSE() == 201) {
            this.RBAdaptation.setSelected(true);
        }
        if (this.options.getTypeCalculSE() == 202) {
            this.RBBar.setSelected(true);
        }
    }

    public CastorMain getCastorMain() {
        return this.parent;
    }

    public boolean isOptionsModifiees() {
        return this.optionsModifiees;
    }
}

