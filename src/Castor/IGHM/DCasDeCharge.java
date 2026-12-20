/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.Calcul.Donnees.SousPression;
import Castor.CastorMain;
import Castor.ES.ExampleFileFilter;
import Castor.IGHM.DFondation;
import Castor.IGHM.DRemblai;
import Castor.IGHM.DSousPressionCalc;
import Castor.IGHM.DSousPressionSaisie;
import Castor.IGHM.FDessin;
import Castor.IGHM.dessinCasDeCharge;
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
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class DCasDeCharge
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private boolean modification = false;
    private boolean modeVisu = false;
    private boolean fondationDefinie = false;
    private boolean remblaiDefini = false;
    private boolean sousPressionDefinie = false;
    private CasDeCharge casDeCharge;
    private CastorMain parent;
    private OptionsDeCalcul options;
    public static final int DONNEES = 0;
    public static final int BILANCDC = 1;
    public static final int RESULT = 2;
    private int fenOrigine = 0;
    private int choixFondations = 300;
    private int choixRemblais = 300;
    private String directory = "";
    private Fondation fondationIni;
    private MRemblai remblaiIni;
    private Vector listeInitCDC = new Vector();
    private Vector listeFinalCDC = new Vector();
    private boolean quitteParValider = false;
    private ButtonGroup butGroupSousPression;
    private JRadioButton radioButEau;
    private JRadioButton radioButLave;
    private JRadioButton radioButSousPrCalc;
    private JButton boutonChoixSsPression;
    private JPanel panelAttAmont;
    private JRadioButton radioButSsPrSaisMan;
    private JLabel jLabelMRemblai;
    private JTextField FieldPenteAtAmont;
    private JLabel jLabelHAtAmont;
    private JTextField FieldNomPDC;
    private JComboBox CBFondations;
    private JButton BAnnuler;
    private JButton BAide;
    private JComboBox CBRemblais;
    private JLabel jLabelPVEcoulement;
    private JLabel jLabelUniteHEcoulement;
    private JLabel jLabelCoeffChoc;
    private JComboBox CBTypeSituation;
    private JLabel jLabelPlanDeCoupe;
    private JPanel PanelDGeot;
    private JButton BDefinirFondation;
    private JLabel jLabelEcoulement;
    private JLabel jLabelReferences;
    private JLabel jLabelTypeSituation;
    private JCheckBox CBDejaugeage;
    private JTextField FieldHAtAmont;
    private JLabel jLabelUnitePenteAtAmont;
    private JTextField FieldHEcoul;
    private JCheckBox CBSousPressions;
    private JLabel jLabelTitreDonneesGeotechniques;
    private JLabel jLabelTitreAtAmont;
    private JLabel jLabelFondation;
    private JButton BDefinirMRemblai;
    private JTextField FieldCoeffChoc;
    private JTextField FieldNomCDC;
    private JPanel Panel;
    private JPanel PanelEcoulement;
    private JPanel PanelSousPression;
    private JPanel PanelAtSat;
    private JTextField FieldPVEcoul;
    private JLabel jLabelUnitePVEcoulement;
    private JLabel jLabelUniteHAtAmont;
    private JButton BImporter;
    private JPanel PanelReferences;
    private JLabel jLabelNomCDC;
    private JPanel PanelChoixSousPression;
    private ButtonGroup BGEcoulement;
    private JButton BValider;
    private JButton BVisualiser;
    private JButton BExporter;
    private JLabel jLabelHEcoulement;
    private JLabel jLabelPenteAtAmont;
    private DSousPressionCalc DSPC;
    private DSousPressionSaisie DSPS;
    private DFondation DFond;
    private DRemblai DRemb;

    public DCasDeCharge(Frame parent, boolean modal, DFondation DFond, DRemblai DRemb, String dossier) {
        super(parent, modal);
        this.parent = (CastorMain)parent;
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.DSPC = new DSousPressionCalc(this, true);
        this.DSPS = new DSousPressionSaisie(this, true);
        this.DFond = DFond;
        this.DRemb = DRemb;
        this.directory = dossier;
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.PanelReferences = new JPanel();
        this.jLabelReferences = new JLabel();
        this.jLabelPlanDeCoupe = new JLabel();
        this.jLabelNomCDC = new JLabel();
        this.jLabelTypeSituation = new JLabel();
        this.FieldNomPDC = new JTextField();
        this.FieldNomCDC = new JTextField();
        this.CBTypeSituation = new JComboBox();
        this.panelAttAmont = new JPanel();
        this.jLabelTitreAtAmont = new JLabel();
        this.jLabelHAtAmont = new JLabel();
        this.jLabelPenteAtAmont = new JLabel();
        this.FieldHAtAmont = new JTextField();
        this.FieldPenteAtAmont = new JTextField();
        this.jLabelUniteHAtAmont = new JLabel();
        this.jLabelUnitePenteAtAmont = new JLabel();
        this.PanelAtSat = new JPanel();
        this.CBDejaugeage = new JCheckBox();
        this.PanelDGeot = new JPanel();
        this.jLabelTitreDonneesGeotechniques = new JLabel();
        this.jLabelFondation = new JLabel();
        this.jLabelMRemblai = new JLabel();
        this.BDefinirFondation = new JButton();
        this.BDefinirMRemblai = new JButton();
        this.CBFondations = new JComboBox();
        this.CBRemblais = new JComboBox();
        this.PanelEcoulement = new JPanel();
        this.jLabelEcoulement = new JLabel();
        this.radioButEau = new JRadioButton();
        this.radioButLave = new JRadioButton();
        this.jLabelHEcoulement = new JLabel();
        this.jLabelPVEcoulement = new JLabel();
        this.jLabelCoeffChoc = new JLabel();
        this.FieldHEcoul = new JTextField();
        this.FieldPVEcoul = new JTextField();
        this.FieldCoeffChoc = new JTextField();
        this.jLabelUniteHEcoulement = new JLabel();
        this.jLabelUnitePVEcoulement = new JLabel();
        this.PanelSousPression = new JPanel();
        this.PanelChoixSousPression = new JPanel();
        this.butGroupSousPression = new ButtonGroup();
        this.BGEcoulement = new ButtonGroup();
        this.CBSousPressions = new JCheckBox();
        this.boutonChoixSsPression = new JButton();
        this.radioButSousPrCalc = new JRadioButton();
        this.radioButSsPrSaisMan = new JRadioButton();
        this.BVisualiser = new JButton();
        this.BImporter = new JButton();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.BAide = new JButton();
        this.BExporter = new JButton();
        this.getContentPane().setLayout(new GridBagLayout());
        this.setTitle("Cas de charge");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DCasDeCharge.this.closeDialog(evt);
            }
        });
        this.getContentPane().setLayout(new GridBagLayout());
        this.Panel.setLayout(new GridBagLayout());
        this.PanelReferences.setLayout(new GridBagLayout());
        this.panelAttAmont.setLayout(new GridBagLayout());
        this.PanelAtSat.setLayout(new GridBagLayout());
        this.PanelDGeot.setLayout(new GridBagLayout());
        this.PanelEcoulement.setLayout(new GridBagLayout());
        this.PanelSousPression.setLayout(new GridBagLayout());
        this.PanelChoixSousPression.setLayout(new GridBagLayout());
        this.Panel.setMaximumSize(new Dimension(676, 350));
        this.Panel.setMinimumSize(new Dimension(600, 320));
        this.Panel.setPreferredSize(new Dimension(676, 320));
        this.PanelReferences.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.PanelReferences.setMinimumSize(new Dimension(252, 26));
        this.jLabelReferences.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelReferences.setText("R\u00e9f\u00e9rences");
        this.jLabelPlanDeCoupe.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelPlanDeCoupe.setText("Plan de coupe");
        this.FieldNomPDC.setMinimumSize(new Dimension(120, 21));
        this.FieldNomPDC.setPreferredSize(new Dimension(120, 21));
        this.FieldNomPDC.setEditable(false);
        this.FieldNomCDC.setMinimumSize(new Dimension(120, 21));
        this.FieldNomCDC.setPreferredSize(new Dimension(120, 21));
        this.FieldNomPDC.setText("Plan de coupe en cours");
        this.jLabelNomCDC.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelNomCDC.setText("Nom du cas de charge");
        this.jLabelTypeSituation.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelTypeSituation.setText("Type de situation");
        this.CBTypeSituation.setFont(new Font("MS Sans Serif", 1, 11));
        this.CBTypeSituation.setModel(new DefaultComboBoxModel<String>(new String[]{"Durable", "Transitoire", "Accidentelle", "En cours de construction"}));
        this.CBTypeSituation.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.CBTypeSituationActionPerformed(evt);
            }
        });
        this.panelAttAmont.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.FieldHAtAmont.setMinimumSize(new Dimension(100, 21));
        this.FieldHAtAmont.setPreferredSize(new Dimension(100, 21));
        this.FieldHAtAmont.setRequestFocusEnabled(true);
        this.FieldPenteAtAmont.setMinimumSize(new Dimension(100, 21));
        this.FieldPenteAtAmont.setPreferredSize(new Dimension(100, 21));
        this.jLabelTitreAtAmont.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelTitreAtAmont.setText("Atterrissement \u00e0 l'amont");
        this.jLabelHAtAmont.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelHAtAmont.setText("Hauteur");
        this.jLabelPenteAtAmont.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelPenteAtAmont.setText("Pente");
        this.jLabelUniteHAtAmont.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelUniteHAtAmont.setText("m");
        this.jLabelUnitePenteAtAmont.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelUnitePenteAtAmont.setText("m/m");
        this.PanelAtSat.setMinimumSize(new Dimension(50, 29));
        this.PanelAtSat.setPreferredSize(new Dimension(209, 29));
        this.PanelAtSat.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.CBDejaugeage.setFont(new Font("MS Sans Serif", 1, 12));
        this.CBDejaugeage.setText("Prise en compte du d\u00e9jaugeage");
        this.PanelDGeot.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.CBFondations.setMinimumSize(new Dimension(100, 21));
        this.CBFondations.setPreferredSize(new Dimension(100, 21));
        this.CBRemblais.setMinimumSize(new Dimension(100, 21));
        this.CBRemblais.setPreferredSize(new Dimension(100, 21));
        this.jLabelTitreDonneesGeotechniques.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelTitreDonneesGeotechniques.setText("Donn\u00e9es G\u00e9otechniques");
        this.jLabelFondation.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelFondation.setText("Fondation");
        this.jLabelMRemblai.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelMRemblai.setText("Materiau de remblai");
        this.BDefinirFondation.setFont(new Font("MS Sans Serif", 1, 11));
        this.BDefinirFondation.setText("Modifier");
        this.BDefinirFondation.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BDefinirFondationActionPerformed(evt);
            }
        });
        this.BDefinirMRemblai.setFont(new Font("MS Sans Serif", 1, 11));
        this.BDefinirMRemblai.setText("Modifier");
        this.BDefinirMRemblai.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BDefinirMRemblaiActionPerformed(evt);
            }
        });
        this.CBFondations.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.CBFondationsActionPerformed(evt);
            }
        });
        this.CBRemblais.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.CBRemblaisActionPerformed(evt);
            }
        });
        this.PanelEcoulement.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.jLabelEcoulement.setFont(new Font("SansSerif", 1, 12));
        this.jLabelEcoulement.setText("Ecoulement");
        this.BGEcoulement.add(this.radioButEau);
        this.BGEcoulement.add(this.radioButLave);
        this.jLabelHEcoulement.setFont(new Font("MS Sans Serif", 0, 12));
        this.jLabelHEcoulement.setText("Hauteur");
        this.FieldHEcoul.setMinimumSize(new Dimension(100, 21));
        this.FieldHEcoul.setPreferredSize(new Dimension(100, 21));
        this.jLabelUniteHEcoulement.setFont(new Font("MS Sans Serif", 0, 12));
        this.jLabelUniteHEcoulement.setText("m");
        this.jLabelPVEcoulement.setFont(new Font("MS Sans Serif", 0, 12));
        this.jLabelPVEcoulement.setText("Poids volumique");
        this.FieldPVEcoul.setMinimumSize(new Dimension(100, 21));
        this.FieldPVEcoul.setPreferredSize(new Dimension(100, 21));
        this.jLabelUnitePVEcoulement.setFont(new Font("MS Sans Serif", 0, 12));
        this.jLabelUnitePVEcoulement.setText("kN/m3");
        this.jLabelCoeffChoc.setFont(new Font("MS Sans Serif", 0, 12));
        this.jLabelCoeffChoc.setText("Coefficient de choc");
        this.FieldCoeffChoc.setMinimumSize(new Dimension(100, 21));
        this.FieldCoeffChoc.setPreferredSize(new Dimension(100, 21));
        this.radioButEau.setFont(new Font("MS Sans Serif", 0, 12));
        this.radioButEau.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.radioButEauActionPerformed(evt);
            }
        });
        this.radioButLave.setFont(new Font("MS Sans Serif", 0, 12));
        this.radioButLave.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.radioButLaveActionPerformed(evt);
            }
        });
        this.PanelSousPression.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.CBSousPressions.setFont(new Font("MS Sans Serif", 1, 12));
        this.CBSousPressions.setText("Sous-Pressions");
        this.CBSousPressions.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.CBSousPressionsActionPerformed(evt);
            }
        });
        this.boutonChoixSsPression.setFont(new Font("MS Sans Serif", 0, 12));
        this.boutonChoixSsPression.setText("D\u00e9finir");
        this.boutonChoixSsPression.setEnabled(false);
        this.boutonChoixSsPression.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BDefSousPressionActionPerformed(evt);
            }
        });
        this.PanelChoixSousPression.setBorder(new EtchedBorder(0, Color.black, Color.white));
        this.butGroupSousPression.add(this.radioButSousPrCalc);
        this.radioButSousPrCalc.setFont(new Font("MS Sans Serif", 0, 12));
        this.radioButSousPrCalc.setSelected(true);
        this.radioButSousPrCalc.setText("Calcul");
        this.radioButSousPrCalc.setEnabled(false);
        this.butGroupSousPression.add(this.radioButSsPrSaisMan);
        this.radioButSsPrSaisMan.setFont(new Font("MS Sans Serif", 0, 12));
        this.radioButSsPrSaisMan.setText("Saisie Manuelle");
        this.radioButSsPrSaisMan.setEnabled(false);
        this.Panel.add((Component)this.BValider, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 28), 0, 0));
        this.Panel.add((Component)this.BAide, new GridBagConstraints(3, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.Panel.add((Component)this.BVisualiser, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 10), 0, 0));
        this.Panel.add((Component)this.BImporter, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 10), 0, 0));
        this.Panel.add((Component)this.BExporter, new GridBagConstraints(3, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 10), 0, 0));
        this.Panel.add((Component)this.PanelReferences, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 30), 113, 133));
        this.Panel.add((Component)this.panelAttAmont, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 30), 137, 70));
        this.Panel.add((Component)this.PanelAtSat, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 30), 314, 0));
        this.Panel.add((Component)this.PanelDGeot, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 30), 21, 75));
        this.Panel.add((Component)this.PanelEcoulement, new GridBagConstraints(1, 0, 3, 1, 0.0, 0.0, 14, 0, new Insets(0, 0, 10, 0), 59, 25));
        this.PanelReferences.add((Component)this.jLabelNomCDC, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 5, 0), 0, 0));
        this.PanelReferences.add((Component)this.jLabelTypeSituation, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelReferences.add((Component)this.FieldNomCDC, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 5, 5, 0), 0, 0));
        this.PanelReferences.add((Component)this.FieldNomPDC, new GridBagConstraints(1, 1, 2, 1, 0.0, 0.0, 17, 2, new Insets(0, 5, 5, 0), 0, 0));
        this.PanelReferences.add((Component)this.CBTypeSituation, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.PanelReferences.add((Component)this.jLabelReferences, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 40, 0), 0, 0));
        this.PanelReferences.add((Component)this.jLabelPlanDeCoupe, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 5, 0), 0, 0));
        this.panelAttAmont.add((Component)this.jLabelHAtAmont, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 5), 0, 0));
        this.panelAttAmont.add((Component)this.jLabelPenteAtAmont, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 5), 0, 0));
        this.panelAttAmont.add((Component)this.FieldHAtAmont, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.panelAttAmont.add((Component)this.FieldPenteAtAmont, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.panelAttAmont.add((Component)this.jLabelUniteHAtAmont, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panelAttAmont.add((Component)this.jLabelUnitePenteAtAmont, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panelAttAmont.add((Component)this.jLabelTitreAtAmont, new GridBagConstraints(1, 0, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 20, 50), 0, 0));
        this.PanelAtSat.add((Component)this.CBDejaugeage, new GridBagConstraints(-1, -1, 6, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 9, 0));
        this.PanelDGeot.add((Component)this.jLabelTitreDonneesGeotechniques, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 30, 0), 0, 0));
        this.PanelDGeot.add((Component)this.jLabelFondation, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelDGeot.add((Component)this.jLabelMRemblai, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 5), 0, 0));
        this.PanelDGeot.add((Component)this.BDefinirFondation, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.PanelDGeot.add((Component)this.BDefinirMRemblai, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.PanelDGeot.add((Component)this.CBFondations, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelDGeot.add((Component)this.CBRemblais, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.jLabelEcoulement, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.radioButEau, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.radioButLave, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.jLabelHEcoulement, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.jLabelPVEcoulement, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.jLabelCoeffChoc, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.FieldHEcoul, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.FieldPVEcoul, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.FieldCoeffChoc, new GridBagConstraints(1, 4, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.jLabelUniteHEcoulement, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 5, 0), 0, 0));
        this.PanelEcoulement.add((Component)this.jLabelUnitePVEcoulement, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 5, 0), 0, 0));
        this.Panel.add((Component)this.PanelSousPression, new GridBagConstraints(1, 1, 3, 1, 0.0, 0.0, 12, 0, new Insets(0, 0, 0, 0), 102, 48));
        this.PanelSousPression.add((Component)this.CBSousPressions, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), 0, 0));
        this.PanelSousPression.add((Component)this.boutonChoixSsPression, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 30, 0, 0), 0, 0));
        this.PanelSousPression.add((Component)this.PanelChoixSousPression, new GridBagConstraints(0, 1, 0, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelChoixSousPression.add((Component)this.radioButSousPrCalc, new GridBagConstraints(0, 0, 0, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelChoixSousPression.add((Component)this.radioButSsPrSaisMan, new GridBagConstraints(0, 1, 0, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(1, 0, 0, 0, 0.0, 0.0, 10, 0, new Insets(1, 0, 0, 0), 188, 250));
        this.BVisualiser.setFont(new Font("MS Sans Serif", 1, 11));
        this.BVisualiser.setText("Visualiser");
        this.BVisualiser.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BVisualiserActionPerformed(evt);
            }
        });
        this.BImporter.setFont(new Font("MS Sans Serif", 1, 11));
        this.BImporter.setText("Importer");
        this.BImporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BImporterActionPerformed(evt);
            }
        });
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BAnnulerActionPerformed(evt);
            }
        });
        this.BAide.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAide.setText("Aide");
        this.BAide.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BAideActionPerformed(evt);
            }
        });
        this.BExporter.setFont(new Font("MS Sans Serif", 1, 11));
        this.BExporter.setText("Exporter");
        this.BExporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DCasDeCharge.this.BExporterActionPerformed(evt);
            }
        });
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(781, 597));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
    }

    public boolean dispatchKeyEvent(KeyEvent ke) {
        if (ke.getID() == 402) {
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

    private void BDefinirMRemblaiActionPerformed(ActionEvent evt) {
        MRemblai renb = new MRemblai();
        if (this.CBRemblais.getSelectedIndex() == this.CBRemblais.getItemCount() - 1) {
            this.DRemb.setDonnees(new MRemblai());
        } else {
            renb = this.parent.getProjet().getMateriauDeRemblai(this.CBRemblais.getSelectedItem().toString());
            this.DRemb.setDonnees(renb);
        }
        this.DRemb.setVisible(true);
        this.remblaiDefini = this.DRemb.isQuitteParValider();
        if (this.remblaiDefini) {
            this.setComboBox(this.CBRemblais, this.parent.getProjet().getLesMateriauxDeRemblai());
            if (renb.getNom().compareTo(this.remblaiIni.getNom()) == 0) {
                this.remblaiIni = this.DRemb.getMateriauRemblai();
            }
            ActionListener[] al = this.CBRemblais.getActionListeners();
            this.CBRemblais.removeActionListener(al[0]);
            this.CBRemblais.setSelectedItem(this.DRemb.getNomMRemblaiEnCours());
            this.CBRemblais.addActionListener(al[0]);
        }
    }

    private void BDefinirFondationActionPerformed(ActionEvent evt) {
        Fondation fond = new Fondation();
        if (this.CBFondations.getSelectedIndex() == this.CBFondations.getItemCount() - 1) {
            this.DFond.setDonnees(new Fondation());
        } else {
            fond = this.parent.getProjet().getFondation(this.CBFondations.getSelectedItem().toString());
            this.DFond.setDonnees(fond);
        }
        this.DFond.setVisible(true);
        this.fondationDefinie = this.DFond.isOK();
        if (this.fondationDefinie) {
            this.setComboBox(this.CBFondations, this.parent.getProjet().getLesFondations());
            if (fond.getNom().compareTo(this.fondationIni.getNom()) == 0) {
                this.fondationIni = this.DFond.getFondation();
            }
            ActionListener[] al = this.CBFondations.getActionListeners();
            this.CBFondations.removeActionListener(al[0]);
            this.CBFondations.setSelectedItem(this.DFond.getNomFondationEnCours());
            this.CBFondations.addActionListener(al[0]);
        }
    }

    private void BDefSousPressionActionPerformed(ActionEvent evt) {
        if (this.champsBons(true)) {
            if (this.radioButSousPrCalc.isSelected()) {
                this.DSPC.sousPression = this.casDeCharge.getSousPression();
                this.DSPC.setVisible(true);
                this.sousPressionDefinie = this.DSPC.isOK();
            } else {
                this.DSPS.sp = this.casDeCharge.getSousPression();
                this.DSPS.setVisible(true);
                this.sousPressionDefinie = this.DSPS.isOK();
            }
        }
    }

    private void radioButEauActionPerformed(ActionEvent evt) {
        if (this.casDeCharge.isTypeEcoulement() && (this.casDeCharge.getSituation() == 3 || this.casDeCharge.getSituation() == 2)) {
            this.FieldCoeffChoc.setText(new Double(this.casDeCharge.getCoeffChoc()).toString());
            this.FieldCoeffChoc.setEditable(true);
        } else {
            this.FieldCoeffChoc.setText("");
            this.FieldCoeffChoc.setEditable(false);
        }
        if (this.casDeCharge.isTypeEcoulement() && this.casDeCharge.getSituation() == 3) {
            this.FieldPVEcoul.setText(new Double(this.casDeCharge.getPoidsVolEcoul()).toString());
        } else {
            this.FieldPVEcoul.setText(new Double(this.casDeCharge.getDefautPVEcoul()).toString());
        }
    }

    private void radioButLaveActionPerformed(ActionEvent evt) {
        this.FieldCoeffChoc.setEditable(true);
        if (this.casDeCharge.getSituation() == 3) {
            this.FieldCoeffChoc.setText(String.valueOf(this.casDeCharge.getCoeffChoc()));
        } else {
            this.FieldCoeffChoc.setText(String.valueOf(this.casDeCharge.getDefautCoeffChoc()));
        }
        if (!this.casDeCharge.isTypeEcoulement() && this.casDeCharge.getSituation() == 3) {
            this.FieldPVEcoul.setText(new Double(this.casDeCharge.getPoidsVolEcoul()).toString());
        } else {
            this.FieldPVEcoul.setText("20.0");
        }
    }

    private void CBTypeSituationActionPerformed(ActionEvent evt) {
        switch (this.CBTypeSituation.getSelectedIndex()) {
            case 0: {
                this.initAtterAmont();
                this.initAutoriserDejaugeage(false);
                this.initAutoriserMateriauDeRemblai(true);
                this.initEcoulement();
                this.initAutoriserSousPressions(false);
                break;
            }
            case 1: {
                this.initAtterAmont();
                this.initAutoriserDejaugeage(true);
                this.initAutoriserMateriauDeRemblai(true);
                this.initEcoulement();
                this.initAutoriserSousPressions(true);
                break;
            }
            case 2: {
                this.initAtterAmont();
                this.initAutoriserDejaugeage(true);
                this.initAutoriserMateriauDeRemblai(true);
                this.initEcoulement();
                this.initAutoriserSousPressions(true);
                break;
            }
            case 3: {
                this.initAtterAmont();
                this.initAutoriserDejaugeage(false);
                this.initAutoriserMateriauDeRemblai(false);
                this.initEcoulement();
                this.initAutoriserSousPressions(true);
                break;
            }
        }
    }

    private void CBFondationsActionPerformed(ActionEvent evt) {
        Fondation fond;
        Fondation choixFond = fond = this.getCasDeCharge().getLaFondation();
        if (this.choixFondations == 300) {
            int choix = 0;
            if (this.parent.getLePDC().getLesCDC().size() >= 1) {
                choix = JOptionPane.showConfirmDialog(this, "<html>Les fondations sont communes aux cas de charge.<P>La modification sera r\u00e9percut\u00e9e sur tous les cas de charge.</P><P>Voulez-vous continuer ?</P><html>", "Modification des fondations des cas de charge", 0, 2);
            }
            if (choix == 0) {
                if (this.CBFondations.getSelectedIndex() == this.CBFondations.getItemCount() - 1) {
                    TreeMap lesFondAvant = this.parent.getProjet().getLesFondations();
                    this.DFond.setDonnees(new Fondation());
                    this.DFond.setVisible(true);
                    this.fondationDefinie = this.DFond.isOK();
                    if (this.fondationDefinie) {
                        this.setComboBox(this.CBFondations, this.parent.getProjet().getLesFondations());
                        choixFond = this.DFond.getFondation();
                    }
                } else {
                    choixFond = this.parent.getProjet().getFondation(this.CBFondations.getSelectedItem().toString());
                    this.fondationDefinie = true;
                }
                if (this.fondationDefinie) {
                    this.casDeCharge.setLaFondation(choixFond);
                    if (!this.parent.getLePDC().getLesCDC().isEmpty()) {
                        this.parent.getLePDC().getCDCIndice(0).setLaFondation(choixFond);
                        PlanDeCoupe.modifFondation(this.parent.getLePDC(), 0);
                    }
                }
            }
        } else if (this.CBFondations.getSelectedIndex() == this.CBFondations.getItemCount() - 1) {
            TreeMap lesFondAvant = this.parent.getProjet().getLesFondations();
            this.DFond.setDonnees(new Fondation());
            this.DFond.setVisible(true);
            this.fondationDefinie = this.DFond.isOK();
            if (this.fondationDefinie) {
                this.setComboBox(this.CBFondations, this.parent.getProjet().getLesFondations());
                choixFond = this.DFond.getFondation();
            }
        } else {
            choixFond = this.parent.getProjet().getFondation(this.CBFondations.getSelectedItem().toString());
        }
        this.getCasDeCharge().setLaFondation(choixFond);
        ActionListener[] al = this.CBFondations.getActionListeners();
        this.CBFondations.removeActionListener(al[0]);
        this.CBFondations.setSelectedItem(this.getCasDeCharge().getLaFondation().getNom());
        this.CBFondations.addActionListener(al[0]);
        this.fondationDefinie = true;
    }

    private void CBRemblaisActionPerformed(ActionEvent evt) {
        MRemblai MRemb;
        MRemblai choixRemb = MRemb = this.getCasDeCharge().getLeSol();
        if (this.choixRemblais == 300) {
            int choix = 0;
            int nb = this.parent.getLePDC().getLesCDC().size();
            if (PlanDeCoupe.cdcNonCoursConstr(this.parent.getLePDC()) != -1) {
                choix = JOptionPane.showConfirmDialog(this, "<html>Les mat\u00e9riaux de remblai sont communs aux diff\u00e9rents cas de charge.<P>La modification sera r\u00e9percut\u00e9e sur tous les cas de charge.</P><P>Voulez-vous continuer ?</P><html>", "Modification des mat\u00e9riaux de remblai des cas de charge", 0, 2);
                if (choix == 0) {
                    if (this.CBRemblais.getSelectedIndex() == this.CBRemblais.getItemCount() - 1) {
                        TreeMap RembAvant = this.parent.getProjet().getLesMateriauxDeRemblai();
                        this.DRemb.setDonnees(new MRemblai());
                        this.DRemb.setVisible(true);
                        this.remblaiDefini = this.DRemb.isQuitteParValider();
                        if (this.remblaiDefini) {
                            this.setComboBox(this.CBRemblais, this.parent.getProjet().getLesMateriauxDeRemblai());
                            choixRemb = this.DRemb.getMateriauRemblai();
                        }
                    } else {
                        choixRemb = this.parent.getProjet().getMateriauDeRemblai(this.CBRemblais.getSelectedItem().toString());
                    }
                    this.getCasDeCharge().setLeSol(choixRemb);
                    this.parent.getLePDC().getCDCIndice(0).setLeSol(choixRemb);
                    PlanDeCoupe.modifRemblai(this.parent.getLePDC(), 0);
                }
            } else {
                if (this.CBRemblais.getSelectedIndex() == this.CBRemblais.getItemCount() - 1) {
                    TreeMap RembAvant = this.parent.getProjet().getLesMateriauxDeRemblai();
                    this.DRemb.setDonnees(new MRemblai());
                    this.DRemb.setVisible(true);
                    this.remblaiDefini = this.DRemb.isQuitteParValider();
                    if (this.remblaiDefini) {
                        this.setComboBox(this.CBRemblais, this.parent.getProjet().getLesMateriauxDeRemblai());
                        choixRemb = this.DRemb.getMateriauRemblai();
                    }
                } else {
                    choixRemb = this.parent.getProjet().getMateriauDeRemblai(this.CBRemblais.getSelectedItem().toString());
                }
                this.getCasDeCharge().setLeSol(choixRemb);
                this.parent.getLePDC().getCDCIndice(0).setLeSol(choixRemb);
                PlanDeCoupe.modifRemblai(this.parent.getLePDC(), 0);
            }
        } else {
            if (this.CBRemblais.getSelectedIndex() == this.CBRemblais.getItemCount() - 1) {
                TreeMap RembAvant = this.parent.getProjet().getLesMateriauxDeRemblai();
                this.DRemb.setDonnees(new MRemblai());
                this.DRemb.setVisible(true);
                this.remblaiDefini = this.DRemb.isQuitteParValider();
                if (this.remblaiDefini) {
                    this.setComboBox(this.CBRemblais, this.parent.getProjet().getLesMateriauxDeRemblai());
                    int i = 0;
                    while (i < this.parent.getProjet().getLesMateriauxDeRemblai().size() && RembAvant.containsKey(this.parent.getProjet().getMateriauDeRemblai(this.CBRemblais.getItemAt(i).toString()))) {
                        ++i;
                    }
                    choixRemb = this.parent.getProjet().getMateriauDeRemblai(this.CBRemblais.getItemAt(i).toString());
                } else {
                    choixRemb = this.parent.getProjet().getMateriauDeRemblai(this.CBRemblais.getSelectedItem().toString());
                }
            } else {
                choixRemb = this.parent.getProjet().getMateriauDeRemblai(this.CBRemblais.getSelectedItem().toString());
            }
            this.getCasDeCharge().setLeSol(choixRemb);
        }
        ActionListener[] al = this.CBRemblais.getActionListeners();
        this.CBRemblais.removeActionListener(al[0]);
        this.CBRemblais.setSelectedItem(this.getCasDeCharge().getLeSol().getNom());
        this.CBRemblais.addActionListener(al[0]);
        this.remblaiDefini = true;
    }

    private void initAutoriserSousPressions(boolean autSsPressions) {
        if (autSsPressions) {
            this.CBSousPressions.setEnabled(true);
            if (this.casDeCharge.isSousPressionDefinie()) {
                this.sousPressionDefinie = true;
                this.boutonChoixSsPression.setEnabled(true);
                this.radioButSousPrCalc.setEnabled(true);
                this.radioButSsPrSaisMan.setEnabled(true);
                this.CBSousPressions.setSelected(true);
                if (this.casDeCharge.getSousPressionCalcSais() == 1) {
                    this.radioButSousPrCalc.setSelected(true);
                    this.radioButSsPrSaisMan.setSelected(false);
                } else {
                    this.radioButSousPrCalc.setSelected(false);
                    this.radioButSsPrSaisMan.setSelected(true);
                }
            } else {
                this.sousPressionDefinie = false;
                this.boutonChoixSsPression.setEnabled(false);
                this.radioButSousPrCalc.setEnabled(false);
                this.radioButSsPrSaisMan.setEnabled(false);
                this.CBSousPressions.setSelected(false);
                this.radioButSousPrCalc.setSelected(true);
                this.radioButSsPrSaisMan.setSelected(false);
            }
        } else {
            this.sousPressionDefinie = false;
            this.CBSousPressions.setSelected(false);
            this.CBSousPressions.setEnabled(false);
            this.radioButSousPrCalc.setSelected(true);
            this.radioButSousPrCalc.setEnabled(false);
            this.radioButSsPrSaisMan.setSelected(false);
            this.radioButSsPrSaisMan.setEnabled(false);
            this.boutonChoixSsPression.setEnabled(false);
        }
    }

    private void initAutoriserDejaugeage(boolean autDejaugeage) {
        this.CBDejaugeage.setEnabled(autDejaugeage);
        if (autDejaugeage && this.casDeCharge.isDejaugeage()) {
            this.CBDejaugeage.setSelected(true);
        } else {
            this.CBDejaugeage.setSelected(false);
        }
    }

    private void initAutoriserMateriauDeRemblai(boolean autorisation) {
        this.BDefinirMRemblai.setEnabled(autorisation);
        this.jLabelMRemblai.setEnabled(autorisation);
        this.CBRemblais.setEnabled(autorisation);
    }

    private void CBSousPressionsActionPerformed(ActionEvent evt) {
        if (this.CBSousPressions.isSelected()) {
            this.radioButSousPrCalc.setSelected(true);
            this.radioButSousPrCalc.setEnabled(true);
            this.radioButSsPrSaisMan.setEnabled(true);
            this.radioButSsPrSaisMan.setSelected(false);
            this.boutonChoixSsPression.setEnabled(true);
            this.sousPressionDefinie = true;
        } else {
            this.radioButSousPrCalc.setSelected(true);
            this.radioButSousPrCalc.setEnabled(false);
            this.radioButSsPrSaisMan.setEnabled(false);
            this.radioButSsPrSaisMan.setSelected(false);
            this.boutonChoixSsPression.setEnabled(false);
            this.sousPressionDefinie = false;
        }
    }

    private void BExporterActionPerformed(ActionEvent evt) {
        JFileChooser Ouvrir = new JFileChooser(this.directory);
        ExampleFileFilter filtre = new ExampleFileFilter();
        filtre.addExtension("cdc");
        filtre.setDescription("fichiers cas de charge");
        Ouvrir.setFileFilter(filtre);
        Ouvrir.setDialogTitle("Sauver");
        String nomFichier = String.valueOf(this.FieldNomCDC.getText()) + ".cdc";
        Ouvrir.setSelectedFile(new File(nomFichier));
        int choix = Ouvrir.showSaveDialog(this);
        if (choix == 0 && !nomFichier.equals("")) {
            nomFichier = Ouvrir.getSelectedFile().getName();
            if (!nomFichier.endsWith(".cdc")) {
                nomFichier = String.valueOf(nomFichier) + ".cdc";
            }
            try {
                XMLEncoder e = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(String.valueOf(Ouvrir.getSelectedFile().getParent()) + "\\" + nomFichier)));
                e.writeObject(this.casDeCharge);
                e.close();
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void BImporterActionPerformed(ActionEvent evt) {
        JFileChooser Ouvrir = new JFileChooser(this.directory);
        ExampleFileFilter filtre = new ExampleFileFilter();
        filtre.addExtension("cdc");
        filtre.setDescription("fichiers de cas de charge");
        Ouvrir.setFileFilter(filtre);
        Ouvrir.setDialogTitle("Ouvrir");
        int choix = Ouvrir.showOpenDialog(this);
        if (choix == 0) {
            String nom = Ouvrir.getSelectedFile().getName();
            String dir = Ouvrir.getSelectedFile().getParent();
            try {
                XMLDecoder d = new XMLDecoder(new BufferedInputStream(new FileInputStream(String.valueOf(dir) + "/" + nom)));
                Fondation fIni = this.casDeCharge.getLaFondation();
                MRemblai mIni = this.casDeCharge.getLeSol();
                this.casDeCharge = (CasDeCharge)d.readObject();
                this.CBTypeSituation.setSelectedIndex(this.casDeCharge.getSituation());
                if (this.options.getDonneesFondations() == 300 && fIni != null) {
                    this.casDeCharge.setLaFondation(fIni);
                }
                if (this.options.getDonneesMRemblai() == 300 && mIni != null) {
                    this.casDeCharge.setLeSol(mIni);
                }
                this.FieldNomCDC.setText(this.casDeCharge.getNom());
                this.CBTypeSituationActionPerformed(null);
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Le fichier indiqu\u00e9 est incorrect", "Erreur d'ouverture de fichier", 0);
            }
        }
    }

    private void BVisualiserActionPerformed(ActionEvent evt) {
        this.FieldNomCDC.requestFocus();
        this.FieldNomCDC.selectAll();
        this.modeVisu = true;
        CoupeAutostablePoids CAP = (CoupeAutostablePoids)this.parent.getLePDC();
        double EB = CAP.getEpaisBeche();
        double EC = CAP.getEpaisCuvette();
        double E = CAP.getEpaisSemelle();
        double BSUP = CAP.getEpaisVoile();
        double FRAM = CAP.getFruitAmont();
        double FRAV = CAP.getFruitAval();
        double HB = CAP.getHautBeche();
        double H = CAP.getHautTotale();
        double BAV = CAP.getLongBavolet();
        double LC = CAP.getLongCuvette();
        double BTAL = CAP.getLongTalon();
        double HL = new Double(this.FieldHEcoul.getText());
        double HT = new Double(this.FieldHAtAmont.getText());
        double penteAtt = new Double(this.FieldPenteAtAmont.getText());
        boolean DJ = this.CBDejaugeage.isSelected();
        boolean SP = this.CBSousPressions.isSelected();
        penteAtt = Math.atan(penteAtt);
        double HTav = new Double(0.0);
        double HLav = new Double(0.0);
        if (this.sousPressionDefinie) {
            HTav = new Double(this.casDeCharge.getSousPression().getHauteurAval());
            HLav = new Double(this.casDeCharge.getSousPression().getNivEauAval());
        }
        FDessin j = new FDessin(this);
        j.setSize(500, 500);
        dessinCasDeCharge d = new dessinCasDeCharge();
        j.setTitle("Visualisation du cas de charge '" + this.getNomCDC() + "'");
        d.setParent(this.parent);
        j.add(d);
        this.setVisible(false);
        this.dispose();
        this.parent.getFenBilanCDC().setVisible(false);
        this.parent.getFenBilanCDC().setModal(false);
        this.parent.setEnabled(false);
        j.setVisible(true);
        j.toFront();
        d.go(j.getGraphics(), E, EB, HB, EC, LC, BSUP, BTAL, BAV, H, FRAM, FRAV, HL, HT, penteAtt, HTav, HLav, CAP.getTypeStructure(), CAP.getTypeCuvette(), DJ, SP);
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        String nomIni = this.casDeCharge.getNom();
        if (this.champsBons(false)) {
            if (nomIni.compareTo(this.FieldNomCDC.getText()) != 0) {
                this.casDeCharge.setNom(this.FieldNomCDC.getText());
                if (this.modification) {
                    this.parent.getLePDC().removeCdc(nomIni);
                }
                this.parent.getLePDC().addCdc(this.casDeCharge);
            }
            this.recupDonnees(this.listeFinalCDC);
            if (!this.comparDonnees(this.listeInitCDC, this.listeFinalCDC)) {
                this.casDeCharge.setSituation(this.CBTypeSituation.getSelectedIndex());
                this.casDeCharge.setHautAtAmont(Double.parseDouble(this.FieldHAtAmont.getText()));
                this.casDeCharge.setPenteAtAmont(Double.parseDouble(this.FieldPenteAtAmont.getText()));
                this.casDeCharge.setDejaugeage(this.CBDejaugeage.isSelected());
                if (this.casDeCharge.getSituation() != 3) {
                    this.casDeCharge.setLeSol(this.parent.getProjet().getMateriauDeRemblai((String)this.CBRemblais.getSelectedItem()));
                }
                this.casDeCharge.setTypeEcoulement(this.radioButEau.isSelected());
                this.casDeCharge.setHautEcoul(Double.parseDouble(this.FieldHEcoul.getText()));
                this.casDeCharge.setPoidsVolEcoul(Double.parseDouble(this.FieldPVEcoul.getText()));
                this.casDeCharge.setCoeffChoc(1.0);
                if (this.radioButEau.isSelected()) {
                    this.options.setTypeLiquide(100);
                    if (this.CBTypeSituation.getSelectedIndex() == 2) {
                        this.casDeCharge.setCoeffChoc(Double.parseDouble(this.FieldCoeffChoc.getText()));
                    }
                } else {
                    this.options.setTypeLiquide(101);
                    this.casDeCharge.setCoeffChoc(Double.parseDouble(this.FieldCoeffChoc.getText()));
                }
                if (this.CBSousPressions.isSelected()) {
                    if (this.radioButSousPrCalc.isSelected()) {
                        this.casDeCharge.setSousPressionCalcSais(1);
                        SousPression sousPr = this.casDeCharge.getSousPression();
                        sousPr.calculerSousPressions(sousPr.getCoeffSP(), this.casDeCharge.getHautAtAmont(), sousPr.getHauteurAval(), this.casDeCharge.getHautEcoul(), sousPr.getNivEauAval(), sousPr.getMethode());
                    } else {
                        this.casDeCharge.setSousPressionCalcSais(0);
                    }
                    this.casDeCharge.setSousPressionDefinie(true);
                } else {
                    this.casDeCharge.setSousPressionDefinie(false);
                }
                if (this.modification) {
                    this.parent.getLePDC().removeCdc(nomIni);
                }
                this.parent.getLePDC().addCdc(this.casDeCharge);
                this.parent.getLePDC().miseAJourSaisie();
                this.parent.autoriserResultats();
                this.parent.setProjetSauv(false);
            }
            this.parent.MiseAJourBilanDonnees();
            this.FieldNomCDC.requestFocus();
            this.FieldNomCDC.selectAll();
            this.quitteParValider = true;
            this.setVisible(false);
            switch (this.fenOrigine) {
                case 0: {
                    this.parent.setVisible(true);
                    break;
                }
                case 1: {
                    this.parent.getFenBilanCDC().setVisible(true);
                    break;
                }
                case 2: {
                    this.parent.setVisible(true);
                    break;
                }
            }
            this.dispose();
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        ActionListener[] al = this.CBFondations.getActionListeners();
        this.CBFondations.removeActionListener(al[0]);
        this.CBFondations.setSelectedItem(this.fondationIni);
        this.CBFondations.addActionListener(al[0]);
        al = this.CBRemblais.getActionListeners();
        this.CBRemblais.removeActionListener(al[0]);
        this.CBRemblais.setSelectedItem(this.remblaiIni);
        this.CBRemblais.addActionListener(al[0]);
        this.casDeCharge.setLaFondation(this.fondationIni);
        this.casDeCharge.setLeSol(this.remblaiIni);
        if (this.choixFondations == 300 && !this.parent.getLePDC().getLesCDC().isEmpty()) {
            this.parent.getLePDC().getCDCIndice(0).setLaFondation(this.fondationIni);
            PlanDeCoupe.modifFondation(this.parent.getLePDC(), 0);
        }
        if (this.choixRemblais == 300 && !this.parent.getLePDC().getLesCDC().isEmpty()) {
            this.parent.getLePDC().getCDCIndice(0).setLeSol(this.remblaiIni);
            PlanDeCoupe.modifRemblai(this.parent.getLePDC(), 0);
        }
        this.FieldNomCDC.requestFocus();
        this.FieldNomCDC.selectAll();
        this.setVisible(false);
        switch (this.fenOrigine) {
            case 0: {
                this.parent.setVisible(true);
                this.parent.MiseAJourBilanDonnees();
                break;
            }
            case 1: {
                this.parent.getFenBilanCDC().setVisible(true);
                break;
            }
            case 2: {
                this.parent.setVisible(true);
                break;
            }
        }
        this.quitteParValider = false;
        this.dispose();
    }

    private void BAideActionPerformed(ActionEvent evt) {
        this.parent.affichageAide("CDC");
    }

    public void ModeInfo() {
        this.panelAttAmont.setEnabled(false);
        this.FieldNomCDC.setEnabled(false);
        this.CBTypeSituation.setEnabled(false);
        this.FieldHAtAmont.setEnabled(false);
        this.FieldPenteAtAmont.setEnabled(false);
        this.BDefinirFondation.setEnabled(false);
        this.BDefinirMRemblai.setEnabled(false);
        this.CBFondations.setEnabled(false);
        this.CBRemblais.setEnabled(false);
        this.radioButEau.setEnabled(false);
        this.radioButLave.setEnabled(false);
        this.FieldHEcoul.setEnabled(false);
        this.FieldPVEcoul.setEnabled(false);
        this.FieldCoeffChoc.setEnabled(false);
        this.BImporter.setEnabled(false);
        this.BValider.setEnabled(false);
        this.BExporter.setEnabled(false);
        this.BVisualiser.setEnabled(false);
        this.BAnnuler.setText("Echap");
        this.PanelEcoulement.setEnabled(false);
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    private boolean champsBons(boolean defSP) {
        double penteAttrad;
        boolean bon = true;
        double hautAtAmont = 0.0;
        double hautEcoul = 0.0;
        double hautTotale = this.parent.getLePDC().getHautTotale();
        double epaisSemelle = this.parent.getLePDC().getEpaisSemelle();
        double penteAtt = 0.0;
        if (bon && !defSP && this.FieldNomCDC.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Veuillez saisir un nom de cas de charge.", "Erreur > R\u00e9f\u00e9rences", 0);
            bon = false;
            this.FieldNomCDC.requestFocusInWindow();
            this.FieldNomCDC.selectAll();
        }
        if (bon) {
            try {
                if (this.FieldHAtAmont.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez saisir une hauteur d'atterrissement \u00e0 l'amont.", "Erreur > Atterrissement \u00e0 l'amont", 0);
                    bon = false;
                    this.FieldHAtAmont.requestFocusInWindow();
                    this.FieldHAtAmont.selectAll();
                } else {
                    hautAtAmont = Double.parseDouble(this.FieldHAtAmont.getText());
                    if (hautAtAmont < this.casDeCharge.getMinHAtAmont() || hautAtAmont > this.casDeCharge.getMaxHAtAmont()) {
                        JOptionPane.showMessageDialog(this, "La hauteur d'atterrissement \u00e0 l'amont doit \u00eatre comprise entre " + this.casDeCharge.getMinHAtAmont() + " m et " + this.casDeCharge.getMaxHAtAmont() + " m.", "Erreur > Atterrissement amont", 0);
                        bon = false;
                        this.FieldHAtAmont.requestFocusInWindow();
                        this.FieldHAtAmont.selectAll();
                    }
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: hauteur d'atterrissement amont", "Erreur", 0);
                bon = false;
                this.FieldHAtAmont.requestFocusInWindow();
                this.FieldHAtAmont.selectAll();
            }
        }
        if (bon) {
            try {
                if (this.FieldPenteAtAmont.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez saisir une pente d'atterrissement \u00e0 l'amont.", "Erreur > Atterrissement \u00e0 l'amont", 0);
                    bon = false;
                    this.FieldHEcoul.requestFocusInWindow();
                    this.FieldHEcoul.selectAll();
                } else if (!defSP && ((penteAtt = Double.parseDouble(this.FieldPenteAtAmont.getText())) < this.casDeCharge.getMinPenteAtAmont() || penteAtt > this.casDeCharge.getMaxPenteAtAmont())) {
                    JOptionPane.showMessageDialog(this, "La pente d'atterrissement \u00e0 l'amont doit \u00eatre comprise entre " + this.casDeCharge.getMinPenteAtAmont() + " m/m et " + this.casDeCharge.getMaxPenteAtAmont() + " m/m.", "Erreur > Atterrissement \u00e0 l'amont", 0);
                    bon = false;
                    this.FieldPenteAtAmont.requestFocusInWindow();
                    this.FieldPenteAtAmont.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: pente d'atterrissement \u00e0 l'amont", "Erreur", 0);
                bon = false;
                this.FieldPenteAtAmont.requestFocusInWindow();
                this.FieldPenteAtAmont.selectAll();
            }
        }
        if (bon) {
            try {
                if (this.FieldHEcoul.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez saisir une hauteur d'\u00e9coulement.", "Erreur > Ecoulement", 0);
                    bon = false;
                    this.FieldHEcoul.requestFocusInWindow();
                    this.FieldHEcoul.selectAll();
                } else {
                    hautEcoul = Double.parseDouble(this.FieldHEcoul.getText());
                    if (hautEcoul < this.casDeCharge.getMinHEcoul() || hautEcoul > this.casDeCharge.getMaxHEcoul()) {
                        JOptionPane.showMessageDialog(this, "La hauteur d'\u00e9coulement doit \u00eatre comprise entre " + this.casDeCharge.getMinHEcoul() + " m et " + this.casDeCharge.getMaxHEcoul() + " m.", "Erreur > Ecoulement", 0);
                        bon = false;
                        this.FieldHEcoul.requestFocusInWindow();
                        this.FieldHEcoul.selectAll();
                    }
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: hauteur d'\u00e9coulement", "Erreur", 0);
                bon = false;
                this.FieldHEcoul.requestFocusInWindow();
                this.FieldHEcoul.selectAll();
            }
        }
        if (bon) {
            try {
                if (this.FieldPVEcoul.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez un poids volumique pour l'\u00e9coulement.", "Erreur > Ecoulement", 0);
                    bon = false;
                    this.FieldPVEcoul.requestFocusInWindow();
                    this.FieldPVEcoul.selectAll();
                } else {
                    double poidsVolumEcoul = Double.parseDouble(this.FieldPVEcoul.getText());
                    if (poidsVolumEcoul < this.casDeCharge.getMinPVEcoul() || poidsVolumEcoul > this.casDeCharge.getMaxPVEcoul()) {
                        JOptionPane.showMessageDialog(this, "Le poids volumique de l'\u00e9coulement doit \u00eatre compris entre " + this.casDeCharge.getMinPVEcoul() + " kN/m3 et " + this.casDeCharge.getMaxPVEcoul() + " kN/m3", "Erreur > Ecoulement", 0);
                        bon = false;
                        this.FieldPVEcoul.requestFocusInWindow();
                        this.FieldPVEcoul.selectAll();
                    }
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: poids volumique de l'\u00e9coulement", "Erreur", 0);
                bon = false;
                this.FieldPVEcoul.requestFocusInWindow();
                this.FieldPVEcoul.selectAll();
            }
        }
        if (bon && !defSP && this.FieldCoeffChoc.isEditable()) {
            try {
                if (this.FieldCoeffChoc.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez saisir un coefficient de choc pour l'\u00e9coulement.", "Erreur > Ecoulement", 0);
                    bon = false;
                    this.FieldCoeffChoc.requestFocusInWindow();
                    this.FieldCoeffChoc.selectAll();
                } else {
                    double coefChoc = Double.parseDouble(this.FieldCoeffChoc.getText());
                    if (coefChoc < this.casDeCharge.getMinCoeffChoc() || coefChoc > this.casDeCharge.getMaxCoeffChoc()) {
                        JOptionPane.showMessageDialog(this, "Le coefficient de choc doit \u00eatre compris entre " + this.casDeCharge.getMinCoeffChoc() + " et " + this.casDeCharge.getMaxCoeffChoc() + ".", "Erreur > Ecoulement", 0);
                        bon = false;
                        this.FieldCoeffChoc.requestFocusInWindow();
                        this.FieldCoeffChoc.selectAll();
                    }
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: coefficient de choc", "Erreur", 0);
                bon = false;
                this.FieldCoeffChoc.requestFocusInWindow();
                this.FieldCoeffChoc.selectAll();
            }
        }
        if (!defSP && bon) {
            try {
                this.casDeCharge.setLaFondation(this.parent.getProjet().getFondation((String)this.CBFondations.getSelectedItem()));
                if (this.casDeCharge.getLaFondation() != null) {
                    this.fondationDefinie = true;
                } else {
                    bon = false;
                    this.fondationDefinie = false;
                    JOptionPane.showMessageDialog(this, "Veuillez d\u00e9finir une fondation.", "Erreur > Donn\u00e9es g\u00e9otechniques", 0);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur: fondation", "Erreur", 0);
                bon = false;
                this.fondationDefinie = false;
            }
            if (bon && !this.getTypeSituation().equals("En cours de construction")) {
                try {
                    this.casDeCharge.setLeSol(this.parent.getProjet().getMateriauDeRemblai((String)this.CBRemblais.getSelectedItem()));
                    if (this.casDeCharge.getLeSol() != null) {
                        this.remblaiDefini = true;
                    } else {
                        bon = false;
                        this.remblaiDefini = false;
                        JOptionPane.showMessageDialog(this, "Veuillez d\u00e9finir un mat\u00e9riau de remblai.", "Erreur > Donn\u00e9es g\u00e9otechniques", 0);
                    }
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Erreur: materiau de remblai", "Erreur", 0);
                    this.remblaiDefini = false;
                    bon = false;
                }
            }
        }
        if (bon && !defSP && this.CBSousPressions.isEnabled() && this.CBSousPressions.isSelected() && !this.sousPressionDefinie && this.radioButSsPrSaisMan.isSelected()) {
            JOptionPane.showMessageDialog(this, "Veuillez d\u00e9finir les sous-pressions.", "Erreur > Sous-Pressions", 0);
            bon = false;
        }
        if (bon && !defSP && hautAtAmont > hautTotale) {
            JOptionPane.showMessageDialog(this, "La hauteur d'atterrissement \u00e0 l'amont saisie d\u00e9passe la hauteur totale de l'ouvrage.", "Attention", 1);
        }
        if (bon && !defSP && hautEcoul > hautTotale - epaisSemelle && this.CBTypeSituation.getSelectedIndex() == 3 && this.radioButEau.isSelected()) {
            JOptionPane.showMessageDialog(this, "La hauteur de boue ne peut \u00eatre sup\u00e9rieure \u00e0 la hauteur du barrage.", "Attention", 1);
        }
        if (bon && !defSP && (penteAttrad = Math.atan(penteAtt)) >= Math.tan(Math.toRadians(this.getCasDeCharge().getLeSol().getPhi()))) {
            JOptionPane.showMessageDialog(this, "<html>La pente de l'atterrissement \u00e0 l'amont saisie est sup\u00e9rieure ou \u00e9gale \u00e0 <p>la tangente de l'angle de frottement interne d\u00e9fini pour le mat\u00e9riau de remblai.</p></html>", "Attention", 1);
        }
        return bon;
    }

    public String getNomCDC() {
        return this.FieldNomCDC.getText();
    }

    public void setNomCDC(String n) {
        this.FieldNomCDC.setText(n);
    }

    public double getHAtAmont() {
        try {
            return Double.parseDouble(this.FieldHAtAmont.getText());
        }
        catch (NumberFormatException e) {
            return -1.0;
        }
    }

    public double getPenteAtAmont() {
        try {
            return Double.parseDouble(this.FieldPenteAtAmont.getText());
        }
        catch (NumberFormatException e) {
            return -1.0;
        }
    }

    public double getHEcoul() {
        try {
            return Double.parseDouble(this.FieldHEcoul.getText());
        }
        catch (NumberFormatException e) {
            return -1.0;
        }
    }

    public double getPVEcoul() {
        try {
            return Double.parseDouble(this.FieldPVEcoul.getText());
        }
        catch (NumberFormatException e) {
            return -1.0;
        }
    }

    public double getCoeffChoc() {
        try {
            return Double.parseDouble(this.FieldCoeffChoc.getText());
        }
        catch (NumberFormatException e) {
            return -1.0;
        }
    }

    public boolean getEcoul() {
        return this.radioButEau.isSelected();
    }

    public boolean getSousPression() {
        return this.CBSousPressions.isSelected();
    }

    public boolean getTypeSousPresion() {
        return this.radioButSousPrCalc.isSelected();
    }

    public String getTypeSituation() {
        return (String)this.CBTypeSituation.getSelectedItem();
    }

    public CasDeCharge getCasDeCharge() {
        return this.casDeCharge;
    }

    public void setCDC(CasDeCharge casDeCharge) {
        this.casDeCharge = casDeCharge;
    }

    public void setOptions(OptionsDeCalcul options) {
        this.options = options;
    }

    public CastorMain getCastorMain() {
        return this.parent;
    }

    public void setVisible(boolean b) {
        if (b) {
            this.quitteParValider = false;
            if (!this.modeVisu) {
                this.FieldNomCDC.setText(this.casDeCharge.getNom());
                this.FieldNomPDC.setText(this.parent.getLePDC().getNom());
                this.CBTypeSituation.setSelectedIndex(this.casDeCharge.getSituation());
                this.CBTypeSituationActionPerformed(null);
                this.initFondation();
                this.initMarRemblai();
                this.fondationIni = this.casDeCharge.getLaFondation();
                this.remblaiIni = this.casDeCharge.getLeSol();
                this.recupDonnees(this.listeInitCDC);
            } else {
                this.modeVisu = false;
            }
            this.Panel.getRootPane().setDefaultButton(this.BValider);
            this.FieldNomCDC.requestFocus();
            this.FieldNomCDC.selectAll();
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    private void setComboBox(JComboBox CB, TreeMap donnees) {
        String nomParDefaut;
        int nb = donnees.size();
        String[] lesNoms = new String[nb + 1];
        Vector v = new Vector(donnees.keySet());
        int i = 0;
        while (i < nb) {
            lesNoms[i] = (String)v.elementAt(i);
            ++i;
        }
        String def = "";
        if (CB.equals(this.CBFondations)) {
            def = "Fondation";
        }
        if (CB.equals(this.CBRemblais)) {
            def = "MRemblai";
        }
        while (donnees.containsKey(String.valueOf(def) + (nb + 1))) {
            ++nb;
        }
        lesNoms[donnees.size()] = nomParDefaut = "Nouveau";
        CB.setModel(new DefaultComboBoxModel<String>(lesNoms));
    }

    private void initMarRemblai() {
        this.setComboBox(this.CBRemblais, this.parent.getProjet().getLesMateriauxDeRemblai());
        this.choixRemblais = this.options.getDonneesMRemblai();
        if (this.options.getDonneesMRemblai() == 300) {
            int nb = this.parent.getLePDC().getLesCDC().size();
            if (nb != 0) {
                Vector v = new Vector(this.parent.getLePDC().getLesCDC().values());
                int i = 0;
                boolean trouve = false;
                while (i < v.size() && !trouve) {
                    if (((CasDeCharge)v.elementAt(i)).getSituation() == 3) {
                        ++i;
                        continue;
                    }
                    trouve = true;
                }
                if (!trouve) {
                    ActionListener[] al = this.CBRemblais.getActionListeners();
                    this.CBRemblais.removeActionListener(al[0]);
                    this.CBRemblais.setSelectedIndex(0);
                    this.CBRemblais.addActionListener(al[0]);
                } else {
                    CasDeCharge c = (CasDeCharge)v.elementAt(i);
                    this.casDeCharge.setLeSol(c.getLeSol());
                    ActionListener[] al = this.CBRemblais.getActionListeners();
                    this.CBRemblais.removeActionListener(al[0]);
                    this.CBRemblais.setSelectedItem(c.getLeSol().getNom());
                    this.CBRemblais.addActionListener(al[0]);
                }
            } else {
                ActionListener[] al = this.CBRemblais.getActionListeners();
                this.CBRemblais.removeActionListener(al[0]);
                if (this.modification) {
                    this.CBRemblais.setSelectedItem(this.casDeCharge.getLeSol().getNom());
                } else {
                    this.CBRemblais.setSelectedIndex(0);
                }
                this.CBRemblais.addActionListener(al[0]);
            }
        } else if (this.modification) {
            ActionListener[] al = this.CBRemblais.getActionListeners();
            this.CBRemblais.removeActionListener(al[0]);
            this.CBRemblais.setSelectedItem(this.casDeCharge.getLeSol().getNom());
            this.CBRemblais.addActionListener(al[0]);
        } else {
            ActionListener[] al = this.CBRemblais.getActionListeners();
            this.CBRemblais.removeActionListener(al[0]);
            this.CBRemblais.setSelectedIndex(0);
            this.CBRemblais.addActionListener(al[0]);
        }
        this.remblaiDefini = true;
    }

    private void initFondation() {
        this.setComboBox(this.CBFondations, this.parent.getProjet().getLesFondations());
        if (this.options.getDonneesFondations() == 300) {
            this.choixFondations = 300;
            int nb = this.parent.getLePDC().getLesCDC().size();
            if (nb != 0) {
                Vector v = new Vector(this.parent.getLePDC().getLesCDC().values());
                CasDeCharge c = (CasDeCharge)v.elementAt(0);
                this.casDeCharge.setLaFondation(c.getLaFondation());
                ActionListener[] al = this.CBFondations.getActionListeners();
                this.CBFondations.removeActionListener(al[0]);
                this.CBFondations.setSelectedItem(c.getLaFondation().getNom());
                this.CBFondations.addActionListener(al[0]);
            } else {
                ActionListener[] al = this.CBFondations.getActionListeners();
                this.CBFondations.removeActionListener(al[0]);
                if (this.modification) {
                    this.CBFondations.setSelectedItem(this.casDeCharge.getLaFondation().getNom());
                } else {
                    this.CBFondations.setSelectedIndex(0);
                }
                this.CBFondations.addActionListener(al[0]);
            }
        } else {
            this.choixFondations = 301;
            if (this.modification) {
                ActionListener[] al = this.CBFondations.getActionListeners();
                this.CBFondations.removeActionListener(al[0]);
                this.CBFondations.setSelectedItem(this.casDeCharge.getLaFondation().getNom());
                this.CBFondations.addActionListener(al[0]);
            } else {
                ActionListener[] al = this.CBFondations.getActionListeners();
                this.CBFondations.removeActionListener(al[0]);
                this.CBFondations.setSelectedIndex(0);
                this.CBFondations.addActionListener(al[0]);
            }
        }
        this.fondationDefinie = true;
    }

    public void setModification(boolean modification) {
        this.modification = modification;
    }

    public boolean isQuitteParValider() {
        return this.quitteParValider;
    }

    public void setQuitteParValider(boolean quitParValider) {
        this.quitteParValider = quitParValider;
    }

    private void initEcoulement() {
        this.radioButLave.setText("Lave");
        if (this.CBTypeSituation.getSelectedIndex() == 3) {
            this.radioButEau.setText("Boue");
        } else {
            this.radioButEau.setText("Eau");
        }
        if (this.CBTypeSituation.getSelectedIndex() == 2 || this.CBTypeSituation.getSelectedIndex() == 3 && !this.casDeCharge.isTypeEcoulement()) {
            this.FieldCoeffChoc.setText(String.valueOf(this.casDeCharge.getCoeffChoc()));
            this.FieldCoeffChoc.setEditable(true);
        } else {
            this.FieldCoeffChoc.setText("");
            this.FieldCoeffChoc.setEditable(false);
        }
        if (this.CBTypeSituation.getSelectedIndex() == 3) {
            if (this.casDeCharge.isTypeEcoulement()) {
                this.radioButEau.setSelected(true);
            } else {
                this.radioButLave.setSelected(true);
            }
            this.radioButEau.setEnabled(true);
            this.radioButLave.setEnabled(true);
        } else {
            if (this.CBTypeSituation.getSelectedIndex() == 2) {
                this.radioButEau.setSelected(false);
                this.radioButLave.setSelected(true);
                this.radioButEau.setEnabled(false);
                this.radioButLave.setEnabled(false);
            } else {
                this.radioButEau.setSelected(true);
            }
            this.radioButLave.setSelected(false);
            this.radioButEau.setEnabled(false);
            this.radioButLave.setEnabled(false);
        }
        if (this.CBTypeSituation.getSelectedIndex() == 0) {
            this.FieldHEcoul.setEditable(false);
            this.FieldPVEcoul.setEditable(false);
            this.FieldHEcoul.setText(new Double(this.casDeCharge.getDefautHEcoul()).toString());
            this.FieldPVEcoul.setText(new Double(this.casDeCharge.getDefautPVEcoul()).toString());
        } else {
            this.FieldHEcoul.setEditable(true);
            this.FieldPVEcoul.setEditable(true);
            this.FieldHEcoul.setText(String.valueOf(this.casDeCharge.getHautEcoul()));
            if (this.CBTypeSituation.getSelectedIndex() == 2 && this.casDeCharge.getSituation() != 2) {
                this.FieldPVEcoul.setText("20.0");
            } else {
                this.FieldPVEcoul.setText(String.valueOf(this.casDeCharge.getPoidsVolEcoul()));
            }
        }
    }

    private void initAtterAmont() {
        if (this.CBTypeSituation.getSelectedIndex() == 3) {
            CoupeAutostablePoids coupe = (CoupeAutostablePoids)this.parent.getProjet().getlesPlansDeCoupes().elementAt(this.parent.getTPane().getSelectedIndex());
            this.FieldHAtAmont.setText(Double.toString(coupe.getEpaisSemelle()));
            this.FieldHAtAmont.setEditable(false);
            this.FieldPenteAtAmont.setText("0.0");
            this.FieldPenteAtAmont.setEditable(false);
        } else {
            this.FieldHAtAmont.setEditable(true);
            this.FieldPenteAtAmont.setEditable(true);
            this.FieldHAtAmont.setText(Double.toString(this.casDeCharge.getHautAtAmont()));
            this.FieldPenteAtAmont.setText(Double.toString(this.casDeCharge.getPenteAtAmont()));
        }
    }

    private void initModeInfo_lave() {
        this.CBDejaugeage.setEnabled(false);
        this.CBSousPressions.setEnabled(false);
        this.CBRemblais.setEnabled(false);
        this.BDefinirMRemblai.setEnabled(false);
        this.boutonChoixSsPression.setEnabled(false);
        this.radioButSousPrCalc.setEnabled(false);
        this.radioButSsPrSaisMan.setEnabled(false);
    }

    public void setFenOrigine(int fenOrigine) {
        this.fenOrigine = fenOrigine;
    }

    private void recupDonnees(Vector listeDonnees) {
        listeDonnees.removeAllElements();
        listeDonnees.addElement(new Double(this.CBTypeSituation.getSelectedIndex()));
        listeDonnees.addElement(new Double(this.FieldHAtAmont.getText()));
        listeDonnees.addElement(new Double(this.FieldPenteAtAmont.getText()));
        if (this.CBDejaugeage.isEnabled()) {
            if (this.CBDejaugeage.isSelected()) {
                listeDonnees.addElement(new Double(0.0));
            } else {
                listeDonnees.addElement(new Double(1.0));
            }
        }
        if (!this.parent.getProjet().getLesFondations().isEmpty()) {
            Fondation fond = (Fondation)this.parent.getProjet().getLesFondations().get(this.CBFondations.getSelectedItem().toString());
            listeDonnees.addElement(new Double(fond.getSigmaRupture()));
            listeDonnees.addElement(new Double(fond.getAngleFrot()));
        }
        if (!this.parent.getProjet().getLesMateriauxDeRemblai().isEmpty()) {
            MRemblai matRemblai = (MRemblai)this.parent.getProjet().getLesMateriauxDeRemblai().get(this.CBRemblais.getSelectedItem().toString());
            listeDonnees.addElement(new Double(matRemblai.getPhi()));
            listeDonnees.addElement(new Double(matRemblai.getDeltaSolParem()));
            listeDonnees.addElement(new Double(matRemblai.getGamma()));
            listeDonnees.addElement(new Double(matRemblai.getGammaSat()));
        }
        if (this.getEcoul()) {
            listeDonnees.addElement(new Double(0.0));
        } else {
            listeDonnees.addElement(new Double(1.0));
        }
        listeDonnees.addElement(new Double(this.FieldHEcoul.getText()));
        listeDonnees.addElement(new Double(this.FieldPVEcoul.getText()));
        if (this.FieldCoeffChoc.isEditable()) {
            listeDonnees.addElement(new Double(this.FieldCoeffChoc.getText()));
        }
        if (this.CBSousPressions.isSelected()) {
            listeDonnees.addElement(new Double(0.0));
            if (this.radioButSousPrCalc.isSelected()) {
                listeDonnees.addElement(new Double(0.0));
            } else {
                listeDonnees.addElement(new Double(1.0));
            }
        } else {
            listeDonnees.addElement(new Double(1.0));
        }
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
}

