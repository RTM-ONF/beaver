/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import java.awt.Color;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.EtchedBorder;

public class DOptionsDonneesGeotechniques
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private OptionsDeCalcul options;
    private CastorMain parent;
    private boolean FondationsCommunes = true;
    private ButtonGroup BGMateriau;
    private JLabel jLabelTitreFondation;
    private JRadioButton RBCDCMDiff;
    private JLabel jLabelTitreMRemblai;
    private JRadioButton RBCDCFDiff;
    private JPanel PanelFondation;
    private JPanel Panel;
    private JRadioButton RBCDCFCommun;
    private JButton BAnnuler;
    private JRadioButton RBCDCMCommun;
    private ButtonGroup BGFondation;
    private JPanel PanelMateriau;
    private JButton BValider;

    public DOptionsDonneesGeotechniques(Frame parent, boolean modal) {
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
        this.BGFondation = new ButtonGroup();
        this.BGMateriau = new ButtonGroup();
        this.Panel = new JPanel();
        this.PanelFondation = new JPanel();
        this.jLabelTitreFondation = new JLabel();
        this.RBCDCFCommun = new JRadioButton();
        this.RBCDCFDiff = new JRadioButton();
        this.PanelMateriau = new JPanel();
        this.jLabelTitreMRemblai = new JLabel();
        this.RBCDCMCommun = new JRadioButton();
        this.RBCDCMDiff = new JRadioButton();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.getContentPane().setLayout(new GridBagLayout());
        this.setTitle("Donn\u00e9es g\u00e9otechniques > Options");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DOptionsDonneesGeotechniques.this.closeDialog(evt);
            }
        });
        this.Panel.setLayout(new GridBagLayout());
        this.PanelFondation.setLayout(new GridBagLayout());
        this.PanelFondation.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.PanelFondation.setMaximumSize(new Dimension(421, 185));
        this.PanelFondation.setMinimumSize(new Dimension(421, 185));
        this.PanelFondation.setPreferredSize(new Dimension(421, 185));
        this.jLabelTitreFondation.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelTitreFondation.setText("Fondation");
        this.Panel.setMaximumSize(new Dimension(421, 369));
        this.Panel.setMinimumSize(new Dimension(421, 369));
        this.Panel.setPreferredSize(new Dimension(421, 369));
        this.PanelMateriau.setMaximumSize(new Dimension(421, 185));
        this.PanelMateriau.setMinimumSize(new Dimension(421, 185));
        this.PanelMateriau.setPreferredSize(new Dimension(421, 185));
        this.RBCDCFCommun.setFont(new Font("MS Sans Serif", 1, 11));
        this.RBCDCFCommun.setSelected(true);
        this.RBCDCFCommun.setText("Donn\u00e9es communes \u00e0 tous les cas de charge");
        this.RBCDCFCommun.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DOptionsDonneesGeotechniques.this.RBCDCFCommun_actionPerformed(e);
            }
        });
        this.RBCDCMCommun.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DOptionsDonneesGeotechniques.this.RBCDCMCommun_actionPerformed(e);
            }
        });
        this.BGFondation.add(this.RBCDCFCommun);
        this.PanelFondation.add((Component)this.RBCDCFDiff, new GridBagConstraints(-1, 5, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 30, 1));
        this.PanelFondation.add((Component)this.RBCDCFCommun, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 30, 1));
        this.PanelFondation.add((Component)this.jLabelTitreFondation, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 15, 0), 1, 1));
        this.RBCDCFDiff.setFont(new Font("MS Sans Serif", 1, 11));
        this.RBCDCFDiff.setText("Donn\u00e9es variables d'un cas de charge \u00e0 l'autre");
        this.BGFondation.add(this.RBCDCFDiff);
        this.PanelMateriau.setLayout(new GridBagLayout());
        this.PanelMateriau.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.jLabelTitreMRemblai.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelTitreMRemblai.setText("Mat\u00e9riau de remblai");
        this.RBCDCMCommun.setFont(new Font("MS Sans Serif", 1, 11));
        this.RBCDCMCommun.setSelected(true);
        this.RBCDCMCommun.setText("Donn\u00e9es communes \u00e0 tous les cas de charge");
        this.BGMateriau.add(this.RBCDCMCommun);
        this.RBCDCMDiff.setFont(new Font("MS Sans Serif", 1, 11));
        this.RBCDCMDiff.setText("Donn\u00e9es variables d'un cas de charge \u00e0 l'autre");
        this.BGMateriau.add(this.RBCDCMDiff);
        this.PanelMateriau.add((Component)this.RBCDCMDiff, new GridBagConstraints(0, 10, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 30, 1));
        this.PanelMateriau.add((Component)this.RBCDCMCommun, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 30, 1));
        this.PanelMateriau.add((Component)this.jLabelTitreMRemblai, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 15, 0), 1, 1));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 13, 0, new Insets(0, 0, 0, 50), 0, 0));
        this.Panel.add((Component)this.BValider, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 50, 0, 0), 8, 1));
        this.Panel.add((Component)this.PanelFondation, new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0, 11, 0, new Insets(0, 0, 0, 0), -81, -54));
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setMnemonic('V');
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsDonneesGeotechniques.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setMnemonic('A');
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptionsDonneesGeotechniques.this.BAnnulerActionPerformed(evt);
            }
        });
        this.Panel.add((Component)this.PanelMateriau, new GridBagConstraints(0, 1, 3, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), -81, -53));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), -56, -13));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(400, 380));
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
            this.parent.affichageAide("DGeotOpt");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    void RBCDCFCommun_actionPerformed(ActionEvent e) {
        if (this.options.getDonneesFondations() == 301) {
            int choix = 0;
            if (!this.parent.getLePDC().getLesCDC().isEmpty()) {
                CasDeCharge leCDC = this.parent.getLePDC().getCDCIndice(0);
                choix = JOptionPane.showConfirmDialog(this, "<html>Ce choix peut modifier les fondations des cas de charge d\u00e9finis.<P>La fondation commune devient '" + leCDC.getLaFondation().getNom() + "' d\u00e9finie pour le cas de charge '" + leCDC.getNom() + "'.</P><P>Voulez-vous continuer ?</P><html>", "Options > Fondations communes", 0, 2);
            }
            if (choix == 1) {
                this.RBCDCFDiff.setSelected(true);
            } else {
                this.RBCDCFCommun.setSelected(true);
            }
        }
    }

    void RBCDCMCommun_actionPerformed(ActionEvent e) {
        if (this.options.getDonneesMRemblai() == 301) {
            int indiceCDC;
            int choix = 0;
            if (!this.parent.getLePDC().getLesCDC().isEmpty() && (indiceCDC = PlanDeCoupe.cdcNonCoursConstr(this.parent.getLePDC())) != -1) {
                MRemblai mat = this.parent.getLePDC().getCDCIndice(indiceCDC).getLeSol();
                choix = JOptionPane.showConfirmDialog(this, "<html>Ce choix peut modifier les mat\u00e9riaux de remblai des cas de charge d\u00e9finis.<P>Le remblai commun devient '" + mat.getNom() + "' d\u00e9fini pour le cas de charge '" + this.parent.getLePDC().getCDCIndice(indiceCDC).getNom() + "'.</P><P>Voulez-vous continuer ?</P><html>", "Options > Mat\u00e9riaux de remblai communs", 0, 2);
            }
            if (choix == 1) {
                this.RBCDCMDiff.setSelected(true);
            } else {
                this.RBCDCMCommun.setSelected(true);
            }
        }
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        boolean modification = false;
        if (this.RBCDCFCommun.isSelected() && this.options.getDonneesFondations() == 301) {
            modification = true;
            this.options.setDonneesFondations(300);
            if (!this.parent.getLePDC().getLesCDC().isEmpty()) {
                PlanDeCoupe.modifFondation(this.parent.getLePDC(), 0);
            }
        }
        if (this.RBCDCFDiff.isSelected() && this.options.getDonneesFondations() == 300) {
            this.options.setDonneesFondations(301);
            modification = true;
        }
        if (this.RBCDCMCommun.isSelected() && this.options.getDonneesMRemblai() == 301) {
            this.options.setDonneesMRemblai(300);
            modification = true;
            int indiceCDC = PlanDeCoupe.cdcNonCoursConstr(this.parent.getLePDC());
            if (indiceCDC != -1) {
                PlanDeCoupe.modifRemblai(this.parent.getLePDC(), indiceCDC);
            }
        }
        if (this.RBCDCMDiff.isSelected() && this.options.getDonneesMRemblai() == 300) {
            this.options.setDonneesMRemblai(301);
            modification = true;
        }
        if (modification) {
            this.parent.getLePDC().setOptions(this.options);
            this.parent.getLePDC().miseAJourSaisie();
            this.parent.autoriserResultats();
            this.parent.setProjetSauv(false);
            this.parent.MiseAJourBilanDonnees();
        }
        this.setVisible(false);
        this.dispose();
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.RBCDCFCommun.setSelected(true);
        this.RBCDCMCommun.setSelected(true);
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
            this.Panel.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    private void mettreAJourChamps() {
        if (this.options.getDonneesFondations() == 300) {
            this.RBCDCFCommun.setSelected(true);
        } else {
            this.RBCDCFDiff.setSelected(true);
        }
        if (this.options.getDonneesMRemblai() == 300) {
            this.RBCDCMCommun.setSelected(true);
        } else {
            this.RBCDCMDiff.setSelected(true);
        }
    }
}

