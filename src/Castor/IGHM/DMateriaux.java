/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.Acier;
import Castor.Calcul.Donnees.Beton;
import Castor.CastorMain;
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
import java.util.Hashtable;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class DMateriaux
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private Beton beton;
    private Acier acier;
    Hashtable hAcier;
    Hashtable hBeton;
    CastorMain parent;
    private JPanel panel;
    private JPanel panelBeton;
    private JPanel panelAcier;
    private JPanel panelEnrobage;
    private ButtonGroup butGroupEtatSurface;
    private ButtonGroup butGroupFissuration;
    private ButtonGroup buttonGroup1;
    private JButton butAnnuler;
    private JButton butValider;
    private JLabel jlabelBeton;
    private JLabel jlabelPVBeton;
    private JTextField fieldPVBeton;
    private JLabel jlabelUnitePVBeton;
    private JLabel jlabelFC28;
    private JTextField fieldFc28;
    private JLabel jlabelUniteFc28;
    private JLabel jlabelTypeFissuration;
    private JRadioButton radioButPrejudiciable;
    private JRadioButton radioButTrePrejudicia;
    private JLabel jlabelAcier;
    private JLabel jlabelElasticite;
    private JTextField fieldElasticite;
    private JLabel jlabelUniteElasticite;
    private JLabel jlabelPVAcier;
    private JLabel jlabelDiam;
    private JLabel jlabelEtatDeSurface;
    private JRadioButton radioButHauteAdher;
    private JRadioButton radioButRondLisse;
    private JRadioButton jRadioButton1;
    private JRadioButton jRadioButton2;
    private JRadioButton jRadioButton3;
    private JLabel jlabelEnrobage;
    private JTextField fieldEnrobage;
    private JLabel jlabelUniteEnrobage;
    private Vector listeInitMat;
    private Vector listeFinalMat;

    public DMateriaux(Frame parent, boolean modal) {
        super(parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.hAcier = new Hashtable();
        this.hBeton = new Hashtable();
        this.beton = new Beton();
        this.acier = new Acier();
        this.listeInitMat = new Vector();
        this.listeFinalMat = new Vector();
        this.parent = (CastorMain)parent;
    }

    private void jbInit() {
        this.panel = new JPanel();
        this.panelBeton = new JPanel();
        this.panelAcier = new JPanel();
        this.panelEnrobage = new JPanel();
        this.butGroupFissuration = new ButtonGroup();
        this.butGroupEtatSurface = new ButtonGroup();
        this.buttonGroup1 = new ButtonGroup();
        this.butValider = new JButton();
        this.butAnnuler = new JButton();
        this.jlabelBeton = new JLabel();
        this.jlabelPVBeton = new JLabel();
        this.fieldPVBeton = new JTextField();
        this.jlabelUnitePVBeton = new JLabel();
        this.jlabelFC28 = new JLabel();
        this.fieldFc28 = new JTextField();
        this.jlabelUniteFc28 = new JLabel();
        this.jlabelTypeFissuration = new JLabel();
        this.jlabelDiam = new JLabel();
        this.radioButPrejudiciable = new JRadioButton();
        this.radioButTrePrejudicia = new JRadioButton();
        this.jlabelAcier = new JLabel();
        this.jlabelElasticite = new JLabel();
        this.fieldElasticite = new JTextField();
        this.jlabelUniteElasticite = new JLabel();
        this.jlabelPVAcier = new JLabel();
        this.jlabelEtatDeSurface = new JLabel();
        this.radioButHauteAdher = new JRadioButton();
        this.radioButRondLisse = new JRadioButton();
        this.jRadioButton1 = new JRadioButton();
        this.jRadioButton2 = new JRadioButton();
        this.jRadioButton3 = new JRadioButton();
        this.jlabelEnrobage = new JLabel();
        this.fieldEnrobage = new JTextField();
        this.jlabelUniteEnrobage = new JLabel();
        this.getContentPane().setLayout(new GridBagLayout());
        this.setTitle("Mat\u00e9riaux");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DMateriaux.this.closeDialog(evt);
            }
        });
        this.panel.setLayout(new GridBagLayout());
        this.panel.setMinimumSize(new Dimension(545, 280));
        this.panel.setPreferredSize(new Dimension(545, 280));
        this.butValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.butValider.setMaximumSize(new Dimension(75, 25));
        this.butValider.setMinimumSize(new Dimension(75, 25));
        this.butValider.setPreferredSize(new Dimension(75, 25));
        this.butValider.setText("Valider");
        this.butValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DMateriaux.this.BValiderActionPerformed(evt);
            }
        });
        this.butAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.butAnnuler.setMaximumSize(new Dimension(75, 25));
        this.butAnnuler.setMinimumSize(new Dimension(75, 25));
        this.butAnnuler.setPreferredSize(new Dimension(75, 25));
        this.butAnnuler.setText("Annuler");
        this.butAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DMateriaux.this.BAnnulerActionPerformed(evt);
            }
        });
        this.jlabelPVBeton.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelPVBeton.setText("Poids Volumique");
        this.radioButPrejudiciable.setFont(new Font("MS Sans Serif", 1, 11));
        this.radioButPrejudiciable.setText("Pr\u00e9judiciable");
        this.radioButPrejudiciable.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DMateriaux.this.radioButPrejudiciable_actionPerformed(e);
            }
        });
        this.radioButPrejudiciable.setMaximumSize(new Dimension(100, 23));
        this.radioButPrejudiciable.setMinimumSize(new Dimension(100, 23));
        this.radioButPrejudiciable.setPreferredSize(new Dimension(100, 23));
        this.radioButTrePrejudicia.setFont(new Font("MS Sans Serif", 1, 11));
        this.radioButTrePrejudicia.setText("Tr\u00e8s pr\u00e9judiciable");
        this.radioButTrePrejudicia.setSelected(true);
        this.radioButTrePrejudicia.setMaximumSize(new Dimension(120, 23));
        this.radioButTrePrejudicia.setMinimumSize(new Dimension(120, 23));
        this.radioButTrePrejudicia.setPreferredSize(new Dimension(120, 23));
        this.jlabelFC28.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelFC28.setText("Fc 28 / fck");
        this.jlabelUniteFc28.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUniteFc28.setText("MPa");
        this.jlabelUnitePVBeton.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUnitePVBeton.setText("kN/m\u00b3");
        this.jlabelTypeFissuration.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelTypeFissuration.setMaximumSize(new Dimension(113, 15));
        this.jlabelTypeFissuration.setText("Type de fissuration :");
        this.jlabelBeton.setFont(new Font("MS Sans Serif", 1, 12));
        this.jlabelBeton.setMaximumSize(new Dimension(33, 16));
        this.jlabelBeton.setMinimumSize(new Dimension(33, 16));
        this.jlabelBeton.setPreferredSize(new Dimension(33, 16));
        this.jlabelBeton.setText("B\u00e9ton");
        this.jlabelDiam.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelDiam.setMaximumSize(new Dimension(100, 23));
        this.jlabelDiam.setMinimumSize(new Dimension(100, 23));
        this.jlabelDiam.setPreferredSize(new Dimension(100, 23));
        this.jlabelDiam.setText("Diam\u00e8tre");
        this.panelBeton.setLayout(new GridBagLayout());
        this.panelBeton.setBorder(BorderFactory.createEtchedBorder());
        this.panelBeton.setMaximumSize(new Dimension(268, 216));
        this.panelBeton.setMinimumSize(new Dimension(268, 216));
        this.panelBeton.setPreferredSize(new Dimension(268, 216));
        this.jlabelEtatDeSurface.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelEtatDeSurface.setText("Etat de surface :");
        this.radioButHauteAdher.setFont(new Font("MS Sans Serif", 1, 11));
        this.radioButHauteAdher.setMaximumSize(new Dimension(100, 23));
        this.radioButHauteAdher.setMinimumSize(new Dimension(100, 23));
        this.radioButHauteAdher.setPreferredSize(new Dimension(100, 23));
        this.radioButHauteAdher.setText("Haute adh\u00e9rence");
        this.radioButHauteAdher.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DMateriaux.this.radioButHauteAdher_actionPerformed(e);
            }
        });
        this.radioButRondLisse.setFont(new Font("MS Sans Serif", 1, 11));
        this.radioButRondLisse.setMaximumSize(new Dimension(100, 23));
        this.radioButRondLisse.setMinimumSize(new Dimension(100, 23));
        this.radioButRondLisse.setPreferredSize(new Dimension(100, 23));
        this.radioButRondLisse.setSelected(true);
        this.radioButRondLisse.setText("Rond lisse");
        this.radioButRondLisse.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DMateriaux.this.radioButRondLisse_actionPerformed(e);
            }
        });
        this.jlabelElasticite.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelElasticite.setHorizontalAlignment(10);
        this.jlabelElasticite.setText("Elasticit\u00e9 Fe");
        this.jlabelUniteElasticite.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUniteElasticite.setText("MPa");
        this.jlabelAcier.setFont(new Font("MS Sans Serif", 1, 12));
        this.jlabelAcier.setMaximumSize(new Dimension(33, 16));
        this.jlabelAcier.setMinimumSize(new Dimension(33, 16));
        this.jlabelAcier.setPreferredSize(new Dimension(33, 16));
        this.jlabelAcier.setText("Acier");
        this.fieldElasticite.setMaximumSize(new Dimension(6, 21));
        this.fieldElasticite.setMinimumSize(new Dimension(6, 21));
        this.fieldElasticite.setPreferredSize(new Dimension(6, 21));
        this.panelAcier.setLayout(new GridBagLayout());
        this.panelAcier.setBorder(BorderFactory.createEtchedBorder());
        this.panelAcier.setMaximumSize(new Dimension(268, 216));
        this.panelAcier.setMinimumSize(new Dimension(268, 216));
        this.panelAcier.setPreferredSize(new Dimension(268, 216));
        this.fieldPVBeton.setMaximumSize(new Dimension(6, 21));
        this.fieldPVBeton.setMinimumSize(new Dimension(6, 21));
        this.fieldPVBeton.setPreferredSize(new Dimension(6, 21));
        this.fieldFc28.setMaximumSize(new Dimension(6, 21));
        this.fieldFc28.setMinimumSize(new Dimension(6, 21));
        this.fieldFc28.setPreferredSize(new Dimension(6, 21));
        this.fieldFc28.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DMateriaux.this.FieldFc28_actionPerformed(e);
            }
        });
        this.panelEnrobage.setBorder(BorderFactory.createEtchedBorder());
        this.panelEnrobage.setMaximumSize(new Dimension(170, 40));
        this.panelEnrobage.setMinimumSize(new Dimension(170, 40));
        this.panelEnrobage.setPreferredSize(new Dimension(170, 40));
        this.panelEnrobage.setLayout(new GridBagLayout());
        this.jlabelEnrobage.setMaximumSize(new Dimension(120, 21));
        this.jlabelEnrobage.setMinimumSize(new Dimension(120, 21));
        this.jlabelEnrobage.setPreferredSize(new Dimension(120, 21));
        this.jlabelEnrobage.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelEnrobage.setText("Enrobage \u00e0 l'axe");
        this.fieldEnrobage.setMaximumSize(new Dimension(6, 21));
        this.fieldEnrobage.setMinimumSize(new Dimension(6, 21));
        this.fieldEnrobage.setPreferredSize(new Dimension(6, 21));
        this.jlabelUniteEnrobage.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUniteEnrobage.setText("cm");
        this.jRadioButton1.setFont(new Font("MS Sans Serif", 1, 11));
        this.jRadioButton2.setFont(new Font("MS Sans Serif", 1, 11));
        this.jRadioButton3.setFont(new Font("MS Sans Serif", 1, 11));
        this.jRadioButton1.setText("HA 16");
        this.jRadioButton2.setText("HA 25");
        this.jRadioButton3.setText("HA 32");
        this.panel.add((Component)this.butAnnuler, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 34, 14, 26), 5, 0));
        this.panel.add((Component)this.panelBeton, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(5, 8, 10, 0), 9, 9));
        this.panelBeton.add((Component)this.fieldPVBeton, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(30, 10, 0, 0), 70, 0));
        this.panelBeton.add((Component)this.jlabelUnitePVBeton, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(30, 10, 0, 0), 10, 0));
        this.panelBeton.add((Component)this.jlabelPVBeton, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(30, 15, 0, 0), 20, 0));
        this.panelBeton.add((Component)this.fieldFc28, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(2, 10, 0, 0), 70, 0));
        this.panelBeton.add((Component)this.jlabelUniteFc28, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 0), 10, 0));
        this.panelBeton.add((Component)this.jlabelFC28, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 15, 0, 0), 20, 0));
        this.panelBeton.add((Component)this.jlabelBeton, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 15, 0));
        this.panelBeton.add((Component)this.radioButTrePrejudicia, new GridBagConstraints(1, 5, 2, 1, 0.0, 0.0, 16, 0, new Insets(0, 0, 20, 0), 15, 0));
        this.panelBeton.add((Component)this.radioButPrejudiciable, new GridBagConstraints(1, 4, 2, 1, 0.0, 0.0, 16, 0, new Insets(0, 0, 0, 0), 4, 0));
        this.panelBeton.add((Component)this.jlabelTypeFissuration, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 16, 0, new Insets(20, 15, 1, 0), 0, 0));
        this.panel.add((Component)this.panelAcier, new GridBagConstraints(1, 0, 2, 1, 0.0, 0.0, 17, 0, new Insets(5, 2, 11, 0), 9, 9));
        this.panel.add((Component)this.butValider, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 13, 0, new Insets(0, 0, 14, 50), 0, 0));
        this.panel.add((Component)this.panelEnrobage, new GridBagConstraints(0, 1, 2, 1, 0.0, 0.0, 12, 0, new Insets(2, 20, 23, 0), 122, 11));
        this.getContentPane().add((Component)this.panel, new GridBagConstraints(0, 0, 0, 5, 0.0, 0.0, 10, 0, new Insets(0, 0, 8, 0), 20, 53));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(580, 380));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.butGroupFissuration.add(this.radioButTrePrejudicia);
        this.butGroupFissuration.add(this.radioButPrejudiciable);
        this.butGroupEtatSurface.add(this.radioButRondLisse);
        this.butGroupEtatSurface.add(this.radioButHauteAdher);
        this.buttonGroup1.add(this.jRadioButton1);
        this.buttonGroup1.add(this.jRadioButton2);
        this.buttonGroup1.add(this.jRadioButton3);
        this.panelAcier.add((Component)this.jlabelAcier, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 15, 0));
        this.panelAcier.add((Component)this.jlabelPVAcier, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(6, 15, 0, 0), 20, 15));
        this.panelAcier.add((Component)this.jlabelElasticite, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(15, 15, 0, 0), 20, 0));
        this.panelAcier.add((Component)this.jlabelEtatDeSurface, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(10, 15, 0, 0), 0, 0));
        this.panelAcier.add((Component)this.fieldElasticite, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(15, 10, 0, 0), 70, 0));
        this.panelAcier.add((Component)this.radioButRondLisse, new GridBagConstraints(1, 4, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panelAcier.add((Component)this.radioButHauteAdher, new GridBagConstraints(1, 5, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 20, 0));
        this.panelAcier.add((Component)this.jlabelUniteElasticite, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(15, 10, 0, 0), 15, 0));
        this.panelAcier.add((Component)this.jlabelDiam, new GridBagConstraints(0, 6, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 15, 0, 0), 0, 0));
        this.panelAcier.add((Component)this.jRadioButton1, new GridBagConstraints(0, 7, 1, 1, 0.0, 0.0, 17, 0, new Insets(5, 0, 0, 0), 0, 0));
        this.panelAcier.add((Component)this.jRadioButton2, new GridBagConstraints(1, 7, 1, 2, 0.0, 0.0, 17, 0, new Insets(5, 0, 0, 0), 0, 0));
        this.panelAcier.add((Component)this.jRadioButton3, new GridBagConstraints(2, 7, 1, 3, 0.0, 0.0, 17, 0, new Insets(5, 0, 0, 0), 0, 0));
        this.panelEnrobage.add((Component)this.fieldEnrobage, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 5), 70, 0));
        this.panelEnrobage.add((Component)this.jlabelEnrobage, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panelEnrobage.add((Component)this.jlabelUniteEnrobage, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 2, 18));
        this.buttonGroup1.add(this.jRadioButton1);
        this.buttonGroup1.add(this.jRadioButton2);
        this.buttonGroup1.add(this.jRadioButton3);
        if (this.radioButRondLisse.isSelected()) {
            this.jRadioButton1.setEnabled(false);
            this.jRadioButton2.setEnabled(false);
            this.jRadioButton3.setEnabled(false);
        } else {
            this.jRadioButton1.setEnabled(true);
            this.jRadioButton2.setEnabled(true);
            this.jRadioButton3.setEnabled(true);
        }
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
        if (ke.getKeyCode() == 9) {
            String s = "class javax.swing.JTextField";
            if (ke.getComponent().getClass().toString().equals(s)) {
                JTextField j = (JTextField)ke.getComponent();
                j.selectAll();
            }
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            this.recupDonnees(this.listeFinalMat);
            if (!this.comparDonnees(this.listeInitMat, this.listeFinalMat)) {
                this.parent.getLePDC().miseAJourSaisie();
                this.parent.autoriserResultats();
                this.parent.setProjetSauv(false);
                this.hBeton.put("Poids volumique", new Double(this.fieldPVBeton.getText()));
                this.hBeton.put("Fc28", new Double(this.fieldFc28.getText()));
                if (this.radioButPrejudiciable.isSelected()) {
                    this.hBeton.put("Type fissuration", new Integer(0));
                }
                if (this.radioButTrePrejudicia.isSelected()) {
                    this.hBeton.put("Type fissuration", new Integer(1));
                }
                this.beton.setValues(this.hBeton);
                this.hAcier.put("Elasticit\u00e9 fer", new Double(this.fieldElasticite.getText()));
                if (this.radioButHauteAdher.isSelected()) {
                    this.hAcier.put("Etat de surface", new Integer(1));
                }
                if (this.radioButRondLisse.isSelected()) {
                    this.hAcier.put("Etat de surface", new Integer(0));
                }
                if (this.jRadioButton1.isSelected()) {
                    this.hAcier.put("Diam\u00e8tre", new Integer(0));
                }
                if (this.jRadioButton2.isSelected()) {
                    this.hAcier.put("Diam\u00e8tre", new Integer(1));
                }
                if (this.jRadioButton3.isSelected()) {
                    this.hAcier.put("Diam\u00e8tre", new Integer(2));
                }
                this.hAcier.put("Enrobage", new Double(new Double(this.fieldEnrobage.getText()) / 100.0));
                this.acier.setValues(this.hAcier);
            }
            this.parent.getLePDC().setMatDefinis(true);
            this.parent.getLePDC().setBeton(this.beton);
            this.parent.getLePDC().setAcier(this.acier);
            this.parent.getLePDC().setAffichageEnCours(1);
            this.parent.MiseAJourBilanDonnees();
            this.setVisible(false);
            this.dispose();
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.fieldPVBeton.setText("");
        this.fieldFc28.setText("");
        this.fieldElasticite.setText("");
        this.fieldEnrobage.setText("");
        this.radioButRondLisse.setSelected(true);
        this.radioButPrejudiciable.setSelected(true);
        this.jRadioButton1.setSelected(true);
        this.setVisible(false);
        this.dispose();
    }

    private boolean champsBons() {
        double d;
        boolean bon = true;
        if (bon) {
            try {
                d = Double.parseDouble(this.fieldPVBeton.getText());
                if (d < this.beton.getMinPVBeton() || d > this.beton.getMaxPVBeton()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "Le poids volumique du b\u00e9ton doit \u00eatre compris entre " + this.beton.getMinPVBeton() + " kN/m3 et " + this.beton.getMaxPVBeton() + " kN/m3.", "Erreur", 0);
                    this.fieldPVBeton.requestFocus();
                    this.fieldPVBeton.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de poids volumique pour le b\u00e9ton.", "Erreur", 0);
                bon = false;
                this.fieldPVBeton.requestFocus();
                this.fieldPVBeton.selectAll();
            }
        }
        if (bon) {
            try {
                d = Double.parseDouble(this.fieldFc28.getText());
                if (d < this.beton.getMinfc28() || d > this.beton.getMaxfc28()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La r\u00e9sistance du b\u00e9ton en compression \u00e0 28 jours (Fc28 / fck) doit \u00eatre comprise entre " + this.beton.getMinfc28() + " MPa et " + this.beton.getMaxfc28() + " MPa.", "Erreur", 0);
                    this.fieldFc28.requestFocus();
                    this.fieldFc28.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de r\u00e9sistance du b\u00e9ton en compression \u00e0 28 jours (Fc28 / fck).", "Erreur", 0);
                bon = false;
                this.fieldFc28.requestFocus();
                this.fieldFc28.selectAll();
            }
        }
        if (bon) {
            try {
                double d2 = Double.parseDouble(this.fieldElasticite.getText());
                if (d2 < this.acier.getMinElasticiteFe() || d2 > this.acier.getMaxElasticiteFe()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'\u00e9lasticit\u00e9 du fer doit \u00eatre comprise entre " + this.acier.getMinElasticiteFe() + "  MPa et " + this.acier.getMaxElasticiteFe() + " MPa.", "Erreur", 0);
                    this.fieldElasticite.requestFocus();
                    this.fieldElasticite.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'\u00e9lasticit\u00e9 du fer.", "Erreur", 0);
                bon = false;
                this.fieldElasticite.requestFocus();
                this.fieldElasticite.selectAll();
            }
        }
        if (bon) {
            try {
                double d3 = Double.parseDouble(this.fieldEnrobage.getText()) / 100.0;
                if (d3 < this.acier.getMinEnrobage() || d3 > this.acier.getMaxEnrobage()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La valeur de l'enrobage doit \u00eatre comprise entre " + this.acier.getMinEnrobage() * 100.0 + " cm et " + this.acier.getMaxEnrobage() * 100.0 + " cm.", "Erreur", 0);
                    this.fieldEnrobage.requestFocus();
                    this.fieldEnrobage.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'enrobage.", "Erreur", 0);
                bon = false;
                this.fieldEnrobage.requestFocus();
                this.fieldEnrobage.selectAll();
            }
        }
        return bon;
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setMateriaux(Beton beton, Acier acier) {
        Double tampon = 0.0;
        this.beton = beton;
        this.hBeton = beton.getValues();
        try {
            this.fieldPVBeton.setText(this.hBeton.get("Poids volumique").toString());
        }
        catch (NullPointerException e) {
            this.fieldPVBeton.setText(new Double(beton.getDefautPVBeton()).toString());
        }
        try {
            this.fieldFc28.setText(this.hBeton.get("Fc28").toString());
        }
        catch (NullPointerException e) {
            this.fieldFc28.setText(new Double(beton.getDefautfc28()).toString());
        }
        try {
            Integer typeFissuration = (Integer)this.hBeton.get("Type fissuration");
            if (typeFissuration == Beton.PREJUDICIABLE) {
                this.radioButPrejudiciable.setSelected(true);
            } else if (typeFissuration == Beton.TRESPREJUDICIABLE) {
                this.radioButTrePrejudicia.setSelected(true);
            }
        }
        catch (NullPointerException e) {
            this.radioButPrejudiciable.setSelected(true);
        }
        this.acier = acier;
        this.hAcier = acier.getValues();
        try {
            this.fieldElasticite.setText(this.hAcier.get("Elasticit\u00e9 fer").toString());
        }
        catch (NullPointerException e) {
            this.fieldElasticite.setText(new Double(acier.getDefautElasticiteFe()).toString());
        }
        try {
            int caract = (Integer)this.hAcier.get("Etat de surface");
            if (caract == 0) {
                this.radioButRondLisse.setSelected(true);
                this.jRadioButton1.setEnabled(false);
                this.jRadioButton2.setEnabled(false);
                this.jRadioButton3.setEnabled(false);
            } else if (caract == 1) {
                this.radioButHauteAdher.setSelected(true);
                this.jRadioButton1.setEnabled(true);
                this.jRadioButton2.setEnabled(true);
                this.jRadioButton3.setEnabled(true);
            }
        }
        catch (NullPointerException e) {
            this.radioButRondLisse.setSelected(true);
        }
        try {
            int caract = (Integer)this.hAcier.get("Diam\u00e8tre");
            if (caract == 0) {
                this.jRadioButton1.setSelected(true);
            } else if (caract == 1) {
                this.jRadioButton2.setSelected(true);
            } else if (caract == 2) {
                this.jRadioButton3.setSelected(true);
            }
        }
        catch (NullPointerException e) {
            this.jRadioButton1.setSelected(true);
        }
        try {
            tampon = new Double((Double)this.hAcier.get("Enrobage") * 100.0);
            tampon = tampon * 100.0;
            tampon = Math.floor(tampon + 0.5);
            tampon = tampon / 100.0;
            this.fieldEnrobage.setText(tampon.toString());
        }
        catch (NullPointerException e) {
            this.fieldElasticite.setText(tampon.toString());
        }
    }

    public Beton getBeton() {
        return this.beton;
    }

    public Acier getAcier() {
        return this.acier;
    }

    public void setVisible(boolean b) {
        if (b) {
            this.getRootPane().setDefaultButton(this.butValider);
            this.fieldPVBeton.requestFocus();
            this.fieldPVBeton.selectAll();
            this.recupDonnees(this.listeInitMat);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    private void recupDonnees(Vector listeDonnees) {
        listeDonnees.removeAllElements();
        listeDonnees.addElement(new Double(this.fieldPVBeton.getText()));
        listeDonnees.addElement(new Double(this.fieldFc28.getText()));
        if (this.radioButPrejudiciable.isSelected()) {
            listeDonnees.addElement(new Double(0.0));
        } else {
            listeDonnees.addElement(new Double(1.0));
        }
        listeDonnees.addElement(new Double(this.fieldElasticite.getText()));
        if (this.radioButRondLisse.isSelected()) {
            listeDonnees.addElement(new Double(0.0));
        } else {
            listeDonnees.addElement(new Double(1.0));
        }
        if (this.jRadioButton1.isSelected()) {
            listeDonnees.addElement(new Double(0.0));
        } else if (this.jRadioButton2.isSelected()) {
            listeDonnees.addElement(new Double(1.0));
        } else {
            listeDonnees.addElement(new Double(2.0));
        }
        listeDonnees.addElement(new Double(this.fieldEnrobage.getText()));
    }

    private boolean comparDonnees(Vector listeInit, Vector listeFinal) {
        if (listeInit.size() != listeFinal.size()) {
            return false;
        }
        int i = 0;
        while (i < listeInit.size()) {
            if (!listeInit.get(i).equals(listeFinal.get(i))) {
                return false;
            }
            ++i;
        }
        return true;
    }

    void FieldFc28_actionPerformed(ActionEvent e) {
    }

    void radioButPrejudiciable_actionPerformed(ActionEvent e) {
    }

    void radioButHauteAdher_actionPerformed(ActionEvent e) {
        if (this.radioButRondLisse.isSelected()) {
            this.jRadioButton1.setEnabled(false);
            this.jRadioButton2.setEnabled(false);
            this.jRadioButton3.setEnabled(false);
        } else {
            this.jRadioButton1.setEnabled(true);
            this.jRadioButton2.setEnabled(true);
            this.jRadioButton3.setEnabled(true);
        }
    }

    void radioButRondLisse_actionPerformed(ActionEvent e) {
        if (this.radioButRondLisse.isSelected()) {
            this.jRadioButton1.setEnabled(false);
            this.jRadioButton2.setEnabled(false);
            this.jRadioButton3.setEnabled(false);
        } else {
            this.jRadioButton1.setEnabled(true);
            this.jRadioButton2.setEnabled(true);
            this.jRadioButton3.setEnabled(true);
        }
    }
}

