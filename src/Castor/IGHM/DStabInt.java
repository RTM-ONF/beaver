/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CoupeAutostablePoids;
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
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class DStabInt
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private CastorMain parent;
    private double hauteurOuvrage;
    double epaisSemelle;
    double VoileMax;
    double TalonMax;
    private boolean quitParValider = false;
    private JSplitPane jSplitPane1;
    private JPanel panel;
    private JLabel jLabelTalon;
    private JLabel jLabelDx;
    private JCheckBox CB1;
    private JButton BAnnuler;
    private JLabel jLabelUniteDy;
    private JCheckBox CB5;
    private JPanel PanelTalon;
    private JTextField FieldSection8;
    private JCheckBox CB2;
    private JPanel PanelDroit;
    private JLabel jLabelDefinitionDesSections;
    private JLabel jLabelVoile;
    private JCheckBox CB6;
    private JCheckBox CB8;
    private JButton BValider;
    private JCheckBox CB7;
    private JPanel PanelVoile;
    private JTextField FieldSection4;
    private JCheckBox CB3;
    private JLabel jLabelUniteDx;
    private JCheckBox CB4;
    private JLabel jLabelDy;
    private JLabel jLabelSection;
    private JPanel PanelGauche;
    private JLabel jLabelImg;

    public DStabInt(Frame parent, boolean modal) {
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
        this.panel = new JPanel();
        this.PanelTalon = new JPanel();
        this.PanelDroit = new JPanel();
        this.PanelVoile = new JPanel();
        this.PanelGauche = new JPanel();
        this.jSplitPane1 = new JSplitPane();
        this.jLabelTalon = new JLabel();
        this.jLabelDx = new JLabel();
        this.CB1 = new JCheckBox();
        this.jLabelUniteDy = new JLabel();
        this.CB5 = new JCheckBox();
        this.FieldSection8 = new JTextField();
        this.CB2 = new JCheckBox();
        this.jLabelDefinitionDesSections = new JLabel();
        this.jLabelVoile = new JLabel();
        this.CB6 = new JCheckBox();
        this.CB8 = new JCheckBox();
        this.CB7 = new JCheckBox();
        this.FieldSection4 = new JTextField();
        this.CB3 = new JCheckBox();
        this.jLabelUniteDx = new JLabel();
        this.CB4 = new JCheckBox();
        this.jLabelDy = new JLabel();
        this.jLabelSection = new JLabel();
        this.jLabelImg = new JLabel();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.setTitle("Stabilit\u00e9 interne > D\u00e9finition des sections de coupe");
        this.getContentPane().setLayout(new GridBagLayout());
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DStabInt.this.closeDialog(evt);
            }
        });
        this.panel.setLayout(new GridBagLayout());
        this.PanelTalon.setLayout(new GridBagLayout());
        this.PanelDroit.setLayout(new GridBagLayout());
        this.PanelVoile.setLayout(new GridBagLayout());
        this.jSplitPane1.setOrientation(1);
        this.jSplitPane1.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.jSplitPane1.setMaximumSize(new Dimension(530, 493));
        this.jSplitPane1.setMinimumSize(new Dimension(530, 493));
        this.jSplitPane1.setPreferredSize(new Dimension(530, 493));
        this.jSplitPane1.setRightComponent(this.PanelDroit);
        this.jSplitPane1.setDividerLocation(300);
        this.jSplitPane1.setLeftComponent(null);
        this.CB1.setMaximumSize(new Dimension(190, 23));
        this.CB1.setMinimumSize(new Dimension(190, 23));
        this.CB1.setPreferredSize(new Dimension(190, 23));
        this.jSplitPane1.add((Component)this.PanelGauche, "top");
        this.jSplitPane1.add((Component)this.PanelDroit, "bottom");
        this.jLabelTalon.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelTalon.setText("Bavolet / Talon");
        this.jLabelDx.setText("dx=");
        this.jLabelUniteDy.setText("m");
        this.CB1.setText("Section 1 (1/2 de la hauteur)");
        this.CB1.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CBActionPerformed(evt);
            }
        });
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.BAnnulerActionPerformed(evt);
            }
        });
        this.CB5.setText("Section 5 (base du bavolet)");
        this.CB5.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CBActionPerformed(evt);
            }
        });
        this.FieldSection8.setMaximumSize(new Dimension(100, 21));
        this.FieldSection8.setMinimumSize(new Dimension(100, 21));
        this.FieldSection8.setPreferredSize(new Dimension(100, 21));
        this.CB2.setText("Section 2 (1/3 de la hauteur)");
        this.CB2.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CBActionPerformed(evt);
            }
        });
        this.jLabelDefinitionDesSections.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelDefinitionDesSections.setText("D\u00e9finition des sections");
        this.jLabelVoile.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelVoile.setText("Voile");
        this.CB6.setText("Section 6 (encastrement du talon)");
        this.CB6.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CBActionPerformed(evt);
            }
        });
        this.CB8.setText("Section 8 (optionnelle)");
        this.CB8.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CBActionPerformed(evt);
            }
        });
        this.CB8.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CB8ActionPerformed(evt);
            }
        });
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.BValiderActionPerformed(evt);
            }
        });
        this.CB7.setText("Section 7 (1/2 de la longueur)");
        this.CB7.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CBActionPerformed(evt);
            }
        });
        this.FieldSection4.setMaximumSize(new Dimension(100, 21));
        this.FieldSection4.setMinimumSize(new Dimension(100, 21));
        this.FieldSection4.setPreferredSize(new Dimension(100, 21));
        this.CB3.setText("Section 3 (base)");
        this.CB3.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DStabInt.this.CBActionPerformed(evt);
            }
        });
        this.jLabelUniteDx.setText("m");
        this.CB4.setText("Section 4 (optionnelle)");
        this.CB4.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DStabInt.this.CB4_actionPerformed(e);
            }
        });
        this.jLabelDy.setText("dy=");
        this.jLabelSection.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelSection.setMaximumSize(new Dimension(129, 16));
        this.jLabelSection.setMinimumSize(new Dimension(129, 16));
        this.jLabelSection.setPreferredSize(new Dimension(129, 16));
        this.jLabelSection.setHorizontalAlignment(0);
        this.jLabelSection.setIconTextGap(4);
        this.jLabelSection.setText("Sections courantes");
        this.PanelGauche.setLayout(new GridBagLayout());
        this.jLabelImg.setMaximumSize(new Dimension(250, 240));
        this.jLabelImg.setMinimumSize(new Dimension(250, 240));
        this.jLabelImg.setPreferredSize(new Dimension(250, 240));
        this.jLabelImg.setHorizontalAlignment(0);
        this.jLabelImg.setHorizontalTextPosition(0);
        this.jLabelImg.setIcon(new ImageIcon(this.getClass().getResource(CastorMain.IMAGE_STAB_INT)));
        this.PanelVoile.setBorder(BorderFactory.createEtchedBorder());
        this.PanelVoile.setMaximumSize(new Dimension(185, 158));
        this.PanelVoile.setMinimumSize(new Dimension(185, 158));
        this.PanelVoile.setPreferredSize(new Dimension(185, 158));
        this.PanelTalon.setBorder(BorderFactory.createEtchedBorder());
        this.PanelTalon.setMaximumSize(new Dimension(185, 158));
        this.PanelTalon.setMinimumSize(new Dimension(185, 158));
        this.PanelTalon.setPreferredSize(new Dimension(185, 158));
        this.PanelDroit.add((Component)this.PanelVoile, new GridBagConstraints(0, 1, 2, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), 50, 10));
        this.PanelVoile.add((Component)this.CB1, new GridBagConstraints(0, 1, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.PanelVoile.add((Component)this.CB2, new GridBagConstraints(0, 2, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.PanelVoile.add((Component)this.CB3, new GridBagConstraints(0, 3, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.PanelVoile.add((Component)this.jLabelUniteDy, new GridBagConstraints(2, 5, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 5, 10), 0, 0));
        this.PanelVoile.add((Component)this.CB4, new GridBagConstraints(0, 4, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 20, 0));
        this.PanelVoile.add((Component)this.jLabelDy, new GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 30, 5, 5), 0, 0));
        this.PanelVoile.add((Component)this.jLabelVoile, new GridBagConstraints(0, 0, 3, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.PanelVoile.add((Component)this.FieldSection4, new GridBagConstraints(1, 5, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 5, 10), 0, 0));
        this.PanelDroit.add((Component)this.PanelTalon, new GridBagConstraints(0, 2, 2, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), 50, 10));
        this.PanelTalon.add((Component)this.CB6, new GridBagConstraints(0, 2, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.PanelTalon.add((Component)this.CB7, new GridBagConstraints(0, 3, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.PanelTalon.add((Component)this.jLabelDx, new GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 30, 5, 5), 0, 0));
        this.PanelTalon.add((Component)this.jLabelUniteDx, new GridBagConstraints(2, 5, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 5, 10), 0, 0));
        this.PanelTalon.add((Component)this.jLabelTalon, new GridBagConstraints(0, 0, 3, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.PanelTalon.add((Component)this.CB8, new GridBagConstraints(0, 4, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 20, 0));
        this.PanelTalon.add((Component)this.FieldSection8, new GridBagConstraints(1, 5, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 5, 10), 0, 0));
        this.PanelTalon.add((Component)this.CB5, new GridBagConstraints(0, 1, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.PanelDroit.add((Component)this.jLabelDefinitionDesSections, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 13, 2, new Insets(6, 92, 33, -30), 0, 0));
        this.PanelDroit.add((Component)this.BValider, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 9, 16, 31), 0, 0));
        this.PanelDroit.add((Component)this.BAnnuler, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 1, 16, 50), 0, 0));
        this.PanelGauche.add((Component)this.jLabelSection, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 15, 0, new Insets(13, 0, 28, 0), 0, 0));
        this.PanelGauche.add((Component)this.jLabelImg, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 12, 0, new Insets(-27, 0, 27, 0), 50, 192));
        this.panel.add((Component)this.jSplitPane1, new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 10, 2, new Insets(0, 0, 0, 0), 59, 0));
        this.getContentPane().add((Component)this.panel, new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 10, 0, new Insets(0, 0, 0, 0), 39, -8));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(642, 550));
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
        ke.getKeyCode();
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void CB8ActionPerformed(ActionEvent evt) {
        this.FieldSection8.setText("");
        if (this.CB8.isSelected()) {
            this.FieldSection8.setEditable(true);
        } else {
            this.FieldSection8.setEditable(false);
        }
    }

    private void CB4_actionPerformed(ActionEvent e) {
        if (this.CB4.isSelected()) {
            this.FieldSection4.setEditable(true);
        } else {
            this.FieldSection4.setEditable(false);
        }
        this.FieldSection4.setText("");
    }

    private void CBActionPerformed(ActionEvent evt) {
        if (!(this.CB1.isSelected() || this.CB2.isSelected() || this.CB3.isSelected() || this.CB4.isSelected() || this.CB5.isSelected() || this.CB6.isSelected() || this.CB7.isSelected() || this.CB8.isSelected())) {
            this.BValider.setEnabled(false);
        } else {
            this.BValider.setEnabled(true);
        }
    }

    private void checkValiditeChampsTalonBavolet() {
        PlanDeCoupe laCoupe = null;
        if (this.parent.getLePDC() instanceof CoupeAutostablePoids) {
            laCoupe = (CoupeAutostablePoids)this.parent.getLePDC();
        }
        if (laCoupe.getLongBavolet() == 0.0) {
            this.CB5.setSelected(false);
            this.CB5.setEnabled(false);
        } else {
            this.CB5.setSelected(true);
            this.CB5.setEnabled(true);
        }
        if (laCoupe.getLongTalon() == 0.0) {
            this.CB6.setSelected(false);
            this.CB6.setEnabled(false);
            this.CB7.setSelected(false);
            this.CB7.setEnabled(false);
            this.CB8.setSelected(false);
            this.CB8.setEnabled(false);
            this.FieldSection8.setEditable(false);
        } else {
            this.CB6.setSelected(true);
            this.CB6.setEnabled(true);
            this.CB7.setSelected(true);
            this.CB7.setEnabled(true);
            this.CB8.setEnabled(true);
        }
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            Vector<Double> Voile = new Vector<Double>();
            Vector<Double> Bavolet = new Vector<Double>();
            Vector<Double> Talon = new Vector<Double>();
            if (this.CB5.isSelected()) {
                Bavolet.add(new Double(0.0));
            }
            if (this.CB3.isSelected()) {
                Voile.add(new Double(0.0));
            }
            if (this.CB2.isSelected()) {
                Voile.add(new Double(this.VoileMax / 3.0));
            }
            if (this.CB1.isSelected()) {
                Voile.add(new Double(this.VoileMax / 2.0));
            }
            if (this.CB6.isSelected()) {
                Talon.add(new Double(0.0));
            }
            if (this.CB7.isSelected()) {
                Talon.add(new Double(this.TalonMax / 2.0));
            }
            if (this.CB4.isSelected()) {
                Voile.add(new Double(this.FieldSection4.getText()));
            }
            if (this.CB8.isSelected()) {
                Talon.add(new Double(this.FieldSection8.getText()));
            }
            this.parent.getLePDC().setSectionsBavolet(Bavolet);
            this.parent.getLePDC().setSectionsTalon(Talon);
            this.parent.getLePDC().setSectionsVoile(Voile);
            this.quitParValider = true;
            this.setVisible(false);
            this.parent.setProjetSauv(false);
            this.dispose();
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.quitParValider = false;
        this.setVisible(false);
        this.dispose();
    }

    private boolean champsBons() {
        double d;
        boolean bon = true;
        int calculationcode = this.parent.getLePDC().getOptions().getTypeCalculSI();
        int typernf = this.parent.getLePDC().getLeAcier().getEtatSurface();
        if (bon && calculationcode == 401 && typernf == 0) {
            bon = false;
            JOptionPane.showMessageDialog(this, "Le calcul selon l'EUROCODE 2 n\u00e9cessite des aciers de type HA", "Erreur", 0);
        }
        if (bon && this.CB4.isSelected()) {
            try {
                d = Double.parseDouble(this.FieldSection4.getText());
                if (d < 0.0 || d > this.VoileMax) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La section 4 doit \u00eatre comprise entre 0 m et " + this.VoileMax + " m (=H-E)", "Erreur", 0);
                    this.FieldSection4.requestFocus();
                    this.FieldSection4.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur pour la section 4.", "Erreur", 0);
                bon = false;
                this.FieldSection4.requestFocus();
                this.FieldSection4.selectAll();
            }
        }
        if (bon && this.CB8.isSelected()) {
            try {
                d = Double.parseDouble(this.FieldSection8.getText());
                if (d < 0.0 || d > this.TalonMax) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La section 8 doit \u00eatre comprise entre 0 m et " + this.TalonMax + " m (=BTAL)", "Erreur", 0);
                    this.FieldSection8.requestFocus();
                    this.FieldSection8.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur pour la section 8.", "Erreur", 0);
                bon = false;
                this.FieldSection8.requestFocus();
                this.FieldSection8.selectAll();
            }
        }
        return bon;
    }

    public void setVisible(boolean b) {
        if (b) {
            this.initFenetre();
            this.PanelDroit.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    private void initFenetre() {
        this.hauteurOuvrage = this.parent.getLePDC().getHautTotale();
        this.epaisSemelle = this.parent.getLePDC().getEpaisSemelle();
        this.VoileMax = this.hauteurOuvrage - this.epaisSemelle;
        this.TalonMax = this.parent.getLePDC().getLongTalon();
        this.CB1.setSelected(true);
        this.CB2.setSelected(true);
        this.CB3.setSelected(true);
        this.CB6.setSelected(true);
        this.CB7.setSelected(true);
        this.CB4.setEnabled(true);
        this.CB4.setSelected(false);
        this.FieldSection4.setText("");
        this.FieldSection4.setEditable(false);
        this.CB8.setEnabled(true);
        this.CB8.setSelected(false);
        this.FieldSection8.setText("");
        this.FieldSection8.setEditable(false);
        this.checkValiditeChampsTalonBavolet();
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public boolean isOK() {
        return this.quitParValider;
    }
}

