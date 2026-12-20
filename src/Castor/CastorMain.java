/*
 * Decompiled with CFR 0.152.
 */
package Castor;

import Castor.Calcul.Actions.SE.ComparaisonStructures;
import Castor.Calcul.Actions.SE.OptimisationStabiliteExterne;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.Calcul.Projet;
import Castor.ES.BrowserAide;
import Castor.ES.EcritureFichier;
import Castor.ES.Export;
import Castor.ES.LectureFichier;
import Castor.ES.PrintFrame;
import Castor.GestionAffichage.AffStabExterne;
import Castor.GestionAffichage.AffStabInterne;
import Castor.GestionAffichage.BilanDesDonnees;
import Castor.GestionAffichage.DecoderResultats;
import Castor.GestionAffichage.GestionDate;
import Castor.GestionAffichage.GestionModelsJTables;
import Castor.IGHM.BilanDonneesTableModel;
import Castor.IGHM.CompStructTableModel;
import Castor.IGHM.DAPropos;
import Castor.IGHM.DBilanCDC;
import Castor.IGHM.DCasDeCharge;
import Castor.IGHM.DFondation;
import Castor.IGHM.DGeomAuto;
import Castor.IGHM.DGeomPoids;
import Castor.IGHM.DMateriaux;
import Castor.IGHM.DNouvFichier;
import Castor.IGHM.DOptimisation;
import Castor.IGHM.DOptionsDonneesGeotechniques;
import Castor.IGHM.DOptionsSE;
import Castor.IGHM.DOptionsSI;
import Castor.IGHM.DPlanCoupe;
import Castor.IGHM.DPosResultante;
import Castor.IGHM.DRemblai;
import Castor.IGHM.DStabInt;
import Castor.IGHM.ListeCDCTableModel;
import Castor.IGHM.OptimisationTableModel;
import Castor.IGHM.PDonnees;
import Castor.IGHM.PResultats;
import Castor.IGHM.PResultatsOpt;
import Castor.IGHM.PResultatsSI;
import Castor.IGHM.PanelResultatsComp;
import Castor.IGHM.ResSimpTableModelActions;
import Castor.IGHM.ResSimpTableModelEL;
import Castor.IGHM.StabIntTableModel;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.DefaultKeyboardFocusManager;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.KeyEventDispatcher;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.HyperlinkEvent;

public class CastorMain
extends JFrame
implements KeyListener,
KeyEventDispatcher {
    private String version = "2";
    public static String DOSSIER_ICONES = "/Castor/Icones";
    public static String DOSSIER_IMAGES = "/Castor/Images";
    public static String FEUILLES_STYLES = "/Castor/style1.css";
    private static String DEFAULT_PATH = "./FichiersUtilisateur/";
    private static String DEFAULT_PATH_SAVE = "./FichiersUtilisateur/Projets/";
    private static String DEFAULT_PATH_CDC = "./FichiersUtilisateur/ImportExport/CasDeCharge/";
    private static String DEFAULT_PATH_FOND = "./FichiersUtilisateur/ImportExport/Fondation/";
    private static String DEFAULT_PATH_REMB = "./FichiersUtilisateur/ImportExport/Remblai/";
    public static String ICONE = String.valueOf(DOSSIER_ICONES) + "/ICONE.GIF";
    public static String ICONE_NEW = String.valueOf(DOSSIER_ICONES) + "/NEW.GIF";
    public static String ICONE_OPEN = String.valueOf(DOSSIER_ICONES) + "/OPEN.GIF";
    public static String ICONE_SAVE = String.valueOf(DOSSIER_ICONES) + "/SAVE.GIF";
    public static String ICONE_CROSS = String.valueOf(DOSSIER_ICONES) + "/CROSS.GIF";
    public static String ICONE_CHECK = String.valueOf(DOSSIER_ICONES) + "/CHECK.GIF";
    public static String ICONE_NA = String.valueOf(DOSSIER_ICONES) + "/NA.GIF";
    public static String ICONE_LOGO = String.valueOf(DOSSIER_ICONES) + "/LOGO_IMP.GIF";
    private URL logo = this.getClass().getResource("/Castor/Icones/LOGO_IMP.GIF");
    public static String IMAGE_AUTO_RECT = String.valueOf(DOSSIER_IMAGES) + "/ARECTAN.GIF";
    public static String IMAGE_AUTO_TRAP = String.valueOf(DOSSIER_IMAGES) + "/ATRAP.GIF";
    public static String IMAGE_POIDS_RECT = String.valueOf(DOSSIER_IMAGES) + "/PRECTAN.GIF";
    public static String IMAGE_POIDS_TRAP = String.valueOf(DOSSIER_IMAGES) + "/PTRAP.GIF";
    public static String IMAGE_MOTIF_BARRAGE = String.valueOf(DOSSIER_IMAGES) + "/MOTIF_BARRAGE.GIF";
    public static String IMAGE_MOTIF_EAU = String.valueOf(DOSSIER_IMAGES) + "/MOTIF_EAU.GIF";
    public static String IMAGE_MOTIF_SOL = String.valueOf(DOSSIER_IMAGES) + "/MOTIF_SOL.GIF";
    public static String IMAGE_STAB_INT = String.valueOf(DOSSIER_IMAGES) + "/STAB_INT.GIF";
    public static String IMAGE_BARRAGE = String.valueOf(DOSSIER_IMAGES) + "/IMAGE_BARRAGE.GIF";
    private Projet projet;
    private boolean projetSauv = false;
    private boolean projetOpen = false;
    private String fermetureProjet = "de le fermer ?";
    private String dir = DEFAULT_PATH_SAVE;
    private String nomFichier = "";
    private Font policeImpression = new Font(null, 0, 9);
    public URL urlAide;
    public BrowserAide fenAide;
    private static Icon closeIcon = UIManager.getIcon("InternalFrame.closeIcon");
    private JPanel Panel;
    private JLabel JLabelImage;
    private JMenuItem MCompAuto;
    private JMenu MPlanCoupe;
    private JMenu MFichier;
    private JMenuItem MVerification;
    private JMenuItem MOptimisation;
    private JMenuItem MResVerifSESynth;
    private JButton BDonnees;
    private JTabbedPane TPane;
    private JMenuItem MHelp;
    private JMenuItem MDGOptions;
    private JButton BEnregistrer;
    private JButton BResSynth;
    private JButton Separator1;
    private JButton Separator2;
    private JButton Separator3;
    private JButton Separator1b;
    private JMenuBar MenuBar;
    private JMenuItem MResComp;
    private JMenuItem MResOpt;
    private JMenuItem MNouveauPDC;
    private JMenu MComp;
    private JMenuItem MOptions;
    private JMenu MSI;
    private JMenu MAide;
    private JMenuItem MResVerifSEDetail;
    private JMenuItem MResVerifSEExpert;
    private JButton BResExpert;
    private JMenu MDonnees;
    private JMenuItem MMateriaux;
    private JMenuItem MQuitter;
    private JButton BOuvrir;
    private JMenuItem MCStabInt;
    private JMenuItem MProprietes;
    private JMenu MSE;
    private JMenuItem MDGRemblai;
    private JMenuItem MCompPoids;
    private JMenuItem MEnregistrerSous;
    private JButton BNouveau;
    private JMenu MResSI;
    private JMenuItem MModifierPDC;
    private JMenu MDGeotechniques;
    private JMenuItem MFermer;
    private JMenuItem MDCasDeCharge;
    private JButton BResDetailles;
    private JMenuItem MImprimer;
    private JMenu MCalcul;
    private JMenu MResVerifSE;
    private JMenuItem MAPropos;
    private JMenuItem MOuvrir;
    private JMenuItem MDGeom;
    private JMenuItem MDGFondation;
    private JMenuItem MBilanDonnees;
    private JMenuItem MNouveau;
    private JMenuItem MResSISynth;
    private JMenuItem MSupprimerPDC;
    private JMenuItem MResSIExpert;
    private JToolBar barreOutils;
    private JMenu menuResultats;
    private JMenuItem menuEnregistrer;
    private JMenuItem menuSIOptions;
    private JButton boutonExporter;
    private GridBagConstraints gridBagConstraints;
    private TitledBorder titledBorder1;
    private DNouvFichier fenNouvFichier;
    private DMateriaux fenMateriaux;
    private DOptionsDonneesGeotechniques fenOptionGeotech;
    private DFondation fenFondation;
    private DPosResultante fenPosResultante;
    private DRemblai fenRemblai;
    private DGeomAuto fenGeomAuto;
    private DGeomPoids fenGeomPoids;
    private ListeCDCTableModel listeCDCTableModel;
    private ResSimpTableModelEL resSimpTableModelEL;
    private ResSimpTableModelActions resSimpTableModelActions;
    private StabIntTableModel stabIntTableModelVoile;
    private StabIntTableModel stabIntTableModelBavolet;
    private StabIntTableModel stabIntTableModelTalon;
    private BilanDonneesTableModel bilanDonneesTableModel;
    private CompStructTableModel compStrucTableModel;
    private OptimisationTableModel optTableModel;
    private DBilanCDC fenBilanCDC;
    private DCasDeCharge fenCasDeCharge;
    private DAPropos fenAPropos;
    private DStabInt fenStabInt;
    private DPlanCoupe fenPlanDeCoupe;
    private DOptionsSE fenOptionSE;
    private DOptimisation fenOptimisation;
    private DOptionsSI fenOptionSI;
    private PResultats panelResultat;
    private PResultatsSI panelResultStabInt;
    private PanelResultatsComp panelResultCompar;
    private PResultatsOpt panelResultOptim;
    private PDonnees panelDonnees;
    private ImageIcon croix;
    private ImageIcon check;
    private ImageIcon nonApplicable;

    public CastorMain() {
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.fenNouvFichier = new DNouvFichier(this, true);
        this.fenMateriaux = new DMateriaux((Frame)this, true);
        this.fenOptionGeotech = new DOptionsDonneesGeotechniques((Frame)this, true);
        this.fenFondation = new DFondation(this, true, this.getDEFAULT_PATH_FOND());
        this.fenRemblai = new DRemblai(this, true, this.getDEFAULT_PATH_REMB());
        this.fenGeomAuto = new DGeomAuto((Frame)this, true);
        this.fenGeomPoids = new DGeomPoids((Frame)this, true);
        this.fenPosResultante = new DPosResultante((Frame)this, this.fenOptionSE, true);
        this.bilanDonneesTableModel = new BilanDonneesTableModel();
        this.resSimpTableModelEL = new ResSimpTableModelEL();
        this.resSimpTableModelActions = new ResSimpTableModelActions();
        this.stabIntTableModelVoile = new StabIntTableModel();
        this.stabIntTableModelBavolet = new StabIntTableModel();
        this.stabIntTableModelTalon = new StabIntTableModel();
        this.listeCDCTableModel = new ListeCDCTableModel();
        this.compStrucTableModel = new CompStructTableModel();
        this.optTableModel = new OptimisationTableModel();
        this.fenCasDeCharge = new DCasDeCharge(this, true, this.fenFondation, this.fenRemblai, this.getDEFAULT_PATH_CDC());
        this.fenBilanCDC = new DBilanCDC(this, true, this.listeCDCTableModel, this.getDEFAULT_PATH_CDC(), this.fenCasDeCharge);
        this.fenAPropos = new DAPropos((Frame)this, true);
        this.fenStabInt = new DStabInt((Frame)this, true);
        this.fenPlanDeCoupe = new DPlanCoupe(this, true);
        this.fenOptionSE = new DOptionsSE((Frame)this, true, this.fenPosResultante);
        this.fenOptionSI = new DOptionsSI((Frame)this, true);
        this.fenOptimisation = new DOptimisation((Frame)this, true);
        this.croix = new ImageIcon(this.getClass().getResource(ICONE_CROSS));
        this.check = new ImageIcon(this.getClass().getResource(ICONE_CHECK));
        this.nonApplicable = new ImageIcon(this.getClass().getResource(ICONE_NA));
        this.JLabelImage.setIcon(new ImageIcon(this.getClass().getResource(IMAGE_BARRAGE)));
        this.toFront();
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.JLabelImage = new JLabel();
        this.urlAide = this.getClass().getResource("/Castor/Aide/index_aide.html");
        this.barreOutils = new JToolBar();
        this.Separator1 = new JButton();
        this.Separator2 = new JButton();
        this.Separator3 = new JButton();
        this.Separator1b = new JButton();
        this.BNouveau = new JButton();
        this.BOuvrir = new JButton();
        this.BEnregistrer = new JButton();
        this.BDonnees = new JButton();
        this.BResSynth = new JButton();
        this.BResDetailles = new JButton();
        this.BResExpert = new JButton();
        this.TPane = new JTabbedPane();
        this.MenuBar = new JMenuBar();
        this.MFichier = new JMenu();
        this.MNouveau = new JMenuItem();
        this.MOuvrir = new JMenuItem();
        this.MFermer = new JMenuItem();
        this.menuEnregistrer = new JMenuItem();
        this.MEnregistrerSous = new JMenuItem();
        this.MImprimer = new JMenuItem();
        this.MProprietes = new JMenuItem();
        this.MQuitter = new JMenuItem();
        this.MPlanCoupe = new JMenu();
        this.MNouveauPDC = new JMenuItem();
        this.MModifierPDC = new JMenuItem();
        this.MSupprimerPDC = new JMenuItem();
        this.MDonnees = new JMenu();
        this.MDGeom = new JMenuItem();
        this.MMateriaux = new JMenuItem();
        this.MDGeotechniques = new JMenu();
        this.MDGFondation = new JMenuItem();
        this.MDGRemblai = new JMenuItem();
        this.MDGOptions = new JMenuItem();
        this.MDCasDeCharge = new JMenuItem();
        this.MBilanDonnees = new JMenuItem();
        this.MCalcul = new JMenu();
        this.MSE = new JMenu();
        this.MVerification = new JMenuItem();
        this.MOptimisation = new JMenuItem();
        this.MOptions = new JMenuItem();
        this.MSI = new JMenu();
        this.MCStabInt = new JMenuItem();
        this.menuSIOptions = new JMenuItem();
        this.MComp = new JMenu();
        this.MCompAuto = new JMenuItem();
        this.MCompPoids = new JMenuItem();
        this.menuResultats = new JMenu();
        this.MResVerifSE = new JMenu();
        this.MResVerifSESynth = new JMenuItem();
        this.MResVerifSEDetail = new JMenuItem();
        this.MResVerifSEExpert = new JMenuItem();
        this.MResOpt = new JMenuItem();
        this.MResSI = new JMenu();
        this.MResSISynth = new JMenuItem();
        this.MResSIExpert = new JMenuItem();
        this.MResComp = new JMenuItem();
        this.MAide = new JMenu();
        this.MAPropos = new JMenuItem();
        this.MHelp = new JMenuItem();
        this.boutonExporter = new JButton();
        this.titledBorder1 = new TitledBorder("");
        this.getContentPane().setLayout(new GridBagLayout());
        this.boutonExporter.setEnabled(false);
        this.boutonExporter.setAlignmentX(0.0f);
        this.boutonExporter.setDebugGraphicsOptions(0);
        this.boutonExporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.BExporterActionPerformed(evt);
            }
        });
        this.boutonExporter.setText("Exportation");
        this.boutonExporter.setToolTipText("Export du projet au format texte d\u00e9limit\u00e9 (Excel,...)");
        this.TPane.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.Separator1.setEnabled(true);
        this.Separator1.setForeground(SystemColor.activeCaptionBorder);
        this.Separator1.setActionCommand("");
        this.Separator1.setBorderPainted(false);
        this.Separator1.setText("");
        this.Separator2.setActionCommand("");
        this.Separator2.setBorderPainted(false);
        this.Separator2.setFocusPainted(true);
        this.Separator2.setText("R\u00e9sultats :");
        this.Separator3.setForeground(SystemColor.activeCaptionBorder);
        this.Separator3.setActionCommand("");
        this.Separator3.setBorderPainted(false);
        this.Separator1b.setForeground(SystemColor.activeCaptionBorder);
        this.Separator1b.setActionCommand("");
        this.Separator1b.setBorderPainted(false);
        this.Separator1b.setText("");
        this.barreOutils.setBorder(null);
        this.barreOutils.setBorderPainted(true);
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 10, 1, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.setLayout(new GridBagLayout());
        this.Panel.add((Component)this.JLabelImage, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.setTitle("Barto " + this.version);
        this.setIconImage(this.getToolkit().getImage(this.getClass().getResource(ICONE)));
        this.setName("Barto " + this.version);
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                CastorMain.this.MQuitterActionPerformed(null);
            }
        });
        this.barreOutils.setFloatable(false);
        this.barreOutils.setToolTipText("Barre d'outils");
        this.BNouveau.setIcon(new ImageIcon(this.getClass().getResource(ICONE_NEW)));
        this.BNouveau.setDebugGraphicsOptions(0);
        this.BNouveau.setDoubleBuffered(false);
        this.BNouveau.setToolTipText("Cr\u00e9er un nouveau fichier de projet (ctrl+N)");
        this.BNouveau.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MNouveauActionPerformed(evt);
            }
        });
        this.TPane.setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.TPane.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.TPane.setVisible(false);
        this.TPane.addChangeListener(new ChangeListener(){

            public void stateChanged(ChangeEvent evt) {
                CastorMain.this.TPaneTabChanged();
            }
        });
        this.BOuvrir.setIcon(new ImageIcon(this.getClass().getResource(ICONE_OPEN)));
        this.BOuvrir.setToolTipText("Ouvrir un fichier de projet");
        this.BOuvrir.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MOuvrirActionPerformed(evt);
            }
        });
        this.barreOutils.add(this.BNouveau);
        this.barreOutils.add(this.BOuvrir);
        this.barreOutils.add(this.BEnregistrer);
        this.barreOutils.add((Component)this.Separator1, null);
        this.barreOutils.add(this.BDonnees);
        this.barreOutils.add((Component)this.Separator1b, null);
        this.barreOutils.add((Component)this.Separator2, null);
        this.barreOutils.add(this.BResSynth);
        this.barreOutils.add(this.BResDetailles);
        this.barreOutils.add(this.BResExpert);
        this.barreOutils.add((Component)this.Separator3, null);
        this.barreOutils.add(this.boutonExporter);
        this.Panel.add((Component)this.TPane, new GridBagConstraints(2, 2, 0, 0, 1.0, 1.0, 10, 0, new Insets(0, 0, 0, 0), 650, 450));
        this.getContentPane().add((Component)this.barreOutils, new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0, 13, 2, new Insets(0, 0, 0, 0), 265, 0));
        this.BEnregistrer.setIcon(new ImageIcon(this.getClass().getResource(ICONE_SAVE)));
        this.BEnregistrer.setToolTipText("Enregistrer le projet en cours");
        this.BEnregistrer.setEnabled(false);
        this.BEnregistrer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.BEnregistrerActionPerformed(evt);
            }
        });
        this.BDonnees.setText("Donn\u00e9es");
        this.BDonnees.setToolTipText("Afficher le bilan des donn\u00e9es");
        this.BDonnees.setEnabled(false);
        this.BDonnees.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MBilanDonneesActionPerformed(evt);
            }
        });
        this.BResSynth.setText("Synth\u00e9tique");
        this.BResSynth.setEnabled(false);
        this.BResSynth.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.BResSynthActionPerformed(evt);
            }
        });
        this.BResDetailles.setText("D\u00e9taill\u00e9");
        this.BResDetailles.setEnabled(false);
        this.BResDetailles.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.BResDetaillesActionPerformed(evt);
            }
        });
        this.BResExpert.setText("Expert");
        this.BResExpert.setEnabled(false);
        this.BResExpert.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.BResExpertActionPerformed(evt);
            }
        });
        this.getContentPane().add((Component)this.barreOutils, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 33, 9));
        this.TPane.setTabPlacement(3);
        this.TPane.setToolTipText("");
        this.MFichier.setMnemonic('F');
        this.MFichier.setText("Fichier");
        this.MNouveau.setAccelerator(KeyStroke.getKeyStroke(78, 2));
        this.MNouveau.setMnemonic('N');
        this.MNouveau.setText("Nouveau");
        this.MNouveau.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MNouveauActionPerformed(evt);
            }
        });
        this.MFichier.add(this.MNouveau);
        this.MOuvrir.setAccelerator(KeyStroke.getKeyStroke(79, 2));
        this.MOuvrir.setMnemonic('O');
        this.MOuvrir.setText("Ouvrir");
        this.MOuvrir.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MOuvrirActionPerformed(evt);
            }
        });
        this.MFichier.add(this.MOuvrir);
        this.MFermer.setAccelerator(KeyStroke.getKeyStroke(70, 2));
        this.MFermer.setMnemonic('F');
        this.MFermer.setText("Fermer");
        this.MFermer.setEnabled(false);
        this.MFermer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MFermerActionPerformed(evt);
            }
        });
        this.MFichier.add(this.MFermer);
        this.menuEnregistrer.setAccelerator(KeyStroke.getKeyStroke(83, 2));
        this.menuEnregistrer.setMnemonic('S');
        this.menuEnregistrer.setText("Enregistrer");
        this.menuEnregistrer.setEnabled(false);
        this.menuEnregistrer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MEnregistrerActionPerformed(evt);
            }
        });
        this.MFichier.add(this.menuEnregistrer);
        this.MEnregistrerSous.setAccelerator(KeyStroke.getKeyStroke(69, 2));
        this.MEnregistrerSous.setMnemonic('E');
        this.MEnregistrerSous.setText("Enregistrer sous");
        this.MEnregistrerSous.setEnabled(false);
        this.MEnregistrerSous.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MEnregistrerSousActionPerformed(evt);
            }
        });
        this.MFichier.add(this.MEnregistrerSous);
        this.MImprimer.setAccelerator(KeyStroke.getKeyStroke(73, 2));
        this.MImprimer.setMnemonic('I');
        this.MImprimer.setText("Imprimer");
        this.MImprimer.setEnabled(false);
        this.MImprimer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MImprimerActionPerformed(evt);
            }
        });
        this.MFichier.add(this.MImprimer);
        this.MProprietes.setAccelerator(KeyStroke.getKeyStroke(80, 2));
        this.MProprietes.setMnemonic('P');
        this.MProprietes.setText("Propri\u00e9t\u00e9s");
        this.MProprietes.setEnabled(false);
        this.MProprietes.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MProprietesActionPerformed(evt);
            }
        });
        this.MFichier.add(this.MProprietes);
        this.MQuitter.setAccelerator(KeyStroke.getKeyStroke(81, 2));
        this.MQuitter.setMnemonic('Q');
        this.MQuitter.setText("Quitter");
        this.MQuitter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MQuitterActionPerformed(evt);
            }
        });
        this.MFichier.add(this.MQuitter);
        this.MenuBar.add(this.MFichier);
        this.MPlanCoupe.setMnemonic('P');
        this.MPlanCoupe.setText("Plan de coupe");
        this.MPlanCoupe.setEnabled(false);
        this.MNouveauPDC.setMnemonic('N');
        this.MNouveauPDC.setText("Nouveau");
        this.MNouveauPDC.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MNouveauPDCActionPerformed(evt);
            }
        });
        this.MPlanCoupe.add(this.MNouveauPDC);
        this.MModifierPDC.setMnemonic('M');
        this.MModifierPDC.setEnabled(false);
        this.MModifierPDC.setText("Modifier");
        this.MModifierPDC.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MModifierPDCActionPerformed(evt);
            }
        });
        this.MPlanCoupe.add(this.MModifierPDC);
        this.MSupprimerPDC.setMnemonic('S');
        this.MSupprimerPDC.setEnabled(false);
        this.MSupprimerPDC.setText("Supprimer");
        this.MSupprimerPDC.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MSupprimerPDCActionPerformed(evt);
            }
        });
        this.MPlanCoupe.add(this.MSupprimerPDC);
        this.MenuBar.add(this.MPlanCoupe);
        this.MDonnees.setMnemonic('D');
        this.MDonnees.setText("Donn\u00e9es");
        this.MDonnees.setEnabled(false);
        this.MDGeom.setMnemonic('G');
        this.MDGeom.setText("Donn\u00e9es g\u00e9om\u00e9triques");
        this.MDGeom.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MDGeomActionPerformed(evt);
            }
        });
        this.MDonnees.add(this.MDGeom);
        this.MMateriaux.setMnemonic('M');
        this.MMateriaux.setText("Mat\u00e9riaux");
        this.MMateriaux.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MMateriauxActionPerformed(evt);
            }
        });
        this.MDonnees.add(this.MMateriaux);
        this.MDGeotechniques.setMnemonic('G');
        this.MDGeotechniques.setText("Donn\u00e9es g\u00e9otechniques");
        this.MDGFondation.setMnemonic('F');
        this.MDGFondation.setText("Fondation");
        this.MDGFondation.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MDGFondationActionPerformed(evt);
            }
        });
        this.MDGeotechniques.add(this.MDGFondation);
        this.MDGRemblai.setMnemonic('R');
        this.MDGRemblai.setText("Mat\u00e9riau de remblai");
        this.MDGRemblai.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MDGRemblaiActionPerformed(evt);
            }
        });
        this.MDGeotechniques.add(this.MDGRemblai);
        this.MDGOptions.setMnemonic('O');
        this.MDGOptions.setText("Options");
        this.MDGOptions.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MDGOptionsActionPerformed(evt);
            }
        });
        this.MDGeotechniques.add(this.MDGOptions);
        this.MDonnees.add(this.MDGeotechniques);
        this.MDCasDeCharge.setText("Cas de charge");
        this.MDCasDeCharge.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MDCasDeChargeActionPerformed(evt);
            }
        });
        this.MDonnees.add(this.MDCasDeCharge);
        this.MBilanDonnees.setMnemonic('D');
        this.MBilanDonnees.setText("Bilan des donn\u00e9es");
        this.MBilanDonnees.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MBilanDonneesActionPerformed(evt);
            }
        });
        this.MDonnees.add(this.MBilanDonnees);
        this.MenuBar.add(this.MDonnees);
        this.MCalcul.setMnemonic('C');
        this.MCalcul.setText("Calcul");
        this.MCalcul.setEnabled(false);
        this.MSE.setMnemonic('E');
        this.MSE.setText("Stabilit\u00e9 externe");
        this.MVerification.setMnemonic('V');
        this.MVerification.setText("V\u00e9rification");
        this.MVerification.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MVerificationActionPerformed(evt);
            }
        });
        this.MSE.add(this.MVerification);
        this.MOptimisation.setMnemonic('O');
        this.MOptimisation.setText("Optimisation");
        this.MOptimisation.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MOptimisationActionPerformed(evt);
            }
        });
        this.MSE.add(this.MOptimisation);
        this.MOptions.setMnemonic('P');
        this.MOptions.setText("Options");
        this.MOptions.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MOptionsActionPerformed(evt);
            }
        });
        this.MCalcul.add(this.MSE);
        this.MSI.setText("Stabilit\u00e9 interne");
        this.MCStabInt.setMnemonic('I');
        this.MCStabInt.setText("V\u00e9rification");
        this.MCStabInt.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MCStabIntActionPerformed(evt);
            }
        });
        this.MSI.add(this.MCStabInt);
        this.menuSIOptions.setText("Options");
        this.menuSIOptions.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MSIOptionsActionPerformed(evt);
            }
        });
        this.MSI.add(this.menuSIOptions);
        this.MCalcul.add(this.MSI);
        this.MComp.setText("Comparaison avec ");
        this.MComp.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MCompActionPerformed(evt);
            }
        });
        this.MComp.addMouseListener(new MouseAdapter(){

            public void mouseEntered(MouseEvent evt) {
                CastorMain.this.MCompMouseEntered(evt);
            }
        });
        this.MCompAuto.setText("Structure autostable");
        this.MCompAuto.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MCompAutoActionPerformed(evt);
            }
        });
        this.MComp.add(this.MCompAuto);
        this.MCompPoids.setText("Structure poids");
        this.MCompPoids.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MCompPoidsActionPerformed(evt);
            }
        });
        this.MComp.add(this.MCompPoids);
        this.MSE.add(this.MComp);
        this.MSE.add(this.MOptions);
        this.MenuBar.add(this.MCalcul);
        this.menuResultats.setMnemonic('B');
        this.menuResultats.setText("R\u00e9sultats");
        this.menuResultats.setEnabled(false);
        this.MResVerifSE.setText("V\u00e9rification de stabilit\u00e9 externe");
        this.MResVerifSESynth.setMnemonic('R');
        this.MResVerifSESynth.setText("R\u00e9sultats synth\u00e9tiques");
        this.MResVerifSESynth.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MResVerifSESynthActionPerformed(evt);
            }
        });
        this.MResVerifSE.add(this.MResVerifSESynth);
        this.MResVerifSEDetail.setText("R\u00e9sultats d\u00e9taill\u00e9s");
        this.MResVerifSEDetail.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MResVerifSEDetailActionPerformed(evt);
            }
        });
        this.MResVerifSE.add(this.MResVerifSEDetail);
        this.MResVerifSEExpert.setText("R\u00e9sultats experts");
        this.MResVerifSEExpert.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MResVerifSEExpertActionPerformed(evt);
            }
        });
        this.MResVerifSE.add(this.MResVerifSEExpert);
        this.menuResultats.add(this.MResVerifSE);
        this.MResOpt.setText("Optimisation");
        this.MResOpt.setEnabled(false);
        this.MResOpt.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MResOptActionPerformed(evt);
            }
        });
        this.menuResultats.add(this.MResOpt);
        this.MResSI.setText("Stabilit\u00e9 interne");
        this.MResSISynth.setText("R\u00e9sultats synth\u00e9tiques");
        this.MResSISynth.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MResSISynthActionPerformed(evt);
            }
        });
        this.MResSI.add(this.MResSISynth);
        this.MResSIExpert.setText("R\u00e9sultats experts");
        this.MResSIExpert.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MResSIExpertActionPerformed(evt);
            }
        });
        this.MResSI.add(this.MResSIExpert);
        this.menuResultats.add(this.MResSI);
        this.MResComp.setText("Comparaison de structures");
        this.MResComp.setEnabled(false);
        this.MResComp.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MResCompActionPerformed(evt);
            }
        });
        this.menuResultats.add(this.MResComp);
        this.MenuBar.add(this.menuResultats);
        this.MAide.setMnemonic('A');
        this.MAide.setText(" ? ");
        this.MAPropos.setMnemonic('A');
        this.MAPropos.setText("A propos");
        this.MAPropos.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                CastorMain.this.MAProposActionPerformed(evt);
            }
        });
        this.MAide.add(this.MAPropos);
        this.MAide.add(this.MHelp);
        this.MenuBar.add(this.MAide);
        this.setJMenuBar(this.MenuBar);
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(800, 600));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.setDefaultCloseOperation(0);
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
    }

    public void windowClose(WindowEvent evt) {
        this.MQuitterActionPerformed(null);
    }

    public boolean dispatchKeyEvent(KeyEvent ke) {
        try {
            if (ke.getID() == 402) {
                this.keyReleased(ke);
            }
        }
        catch (NullPointerException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void keyReleased(KeyEvent ke) {
        if (ke.getKeyCode() == 112) {
            this.MHelpActionPerformed(null);
        }
        if (ke.getKeyCode() == 27) {
            this.fenBilanCDC.setVisible(false);
            this.MQuitterActionPerformed(null);
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    public void keyPressed(KeyEvent ke) {
    }

    private void TPaneTabChanged() {
        if (this.TPane.getTabCount() > 0 && this.TPane.getSelectedIndex() != -1) {
            this.setSelectedPDC(this.TPane.getSelectedIndex());
            this.autoriserCalculs();
            this.autoriserResultats();
            PlanDeCoupe pdc = this.getLePDC();
            if (pdc.getAffichageEnCours() == 5 || pdc.getAffichageEnCours() == 6) {
                this.BResDetailles.setEnabled(false);
            }
            if (pdc.getAffichageEnCours() == 1 || pdc.getAffichageEnCours() == 0) {
                this.MiseAJourBilanDonnees();
            }
            if (pdc.getAffichageEnCours() == 8) {
                this.MResOptActionPerformed(null);
            }
            if (pdc.getAffichageEnCours() == 2) {
                this.MResVerifSESynthActionPerformed(null);
            }
            if (pdc.getAffichageEnCours() == 3) {
                this.MResVerifSEDetailActionPerformed(null);
            }
            if (pdc.getAffichageEnCours() == 4) {
                this.MResVerifSEExpertActionPerformed(null);
            }
            if (pdc.getAffichageEnCours() == 5) {
                this.MResSIExpertActionPerformed(null);
            }
            if (pdc.getAffichageEnCours() == 6) {
                this.MResSISynthActionPerformed(null);
            }
        }
    }

    protected void closeSelectedTab() {
        int ret = JOptionPane.showConfirmDialog(this, "Voulez vous vraiment supprimer le plan de coupe " + this.getLePDC().getNom() + " ?", "Suppression ?", 2);
        if (ret == 0) {
            this.supprimerPDC(this.getSelectedPDC());
        }
    }

    private void MCompMouseEntered(MouseEvent evt) {
        if (evt.getComponent() == this.MComp) {
            switch (this.getLePDC().getTypeStructure()) {
                case 0: {
                    this.MCompPoids.setEnabled(true);
                    this.MCompAuto.setEnabled(false);
                    break;
                }
                case 1: {
                    this.MCompAuto.setEnabled(true);
                    this.MCompPoids.setEnabled(false);
                    break;
                }
                default: {
                    this.MCompPoids.setEnabled(false);
                    this.MCompAuto.setEnabled(false);
                }
            }
        }
    }

    private void MHelpActionPerformed(ActionEvent evt) {
        this.affichageAide(null);
    }

    public void affichageAide(String element) {
        URL urlTotale = this.urlAide;
        try {
            if (element != null) {
                element = "#" + element;
                urlTotale = new URL(this.urlAide, element);
            }
        }
        catch (MalformedURLException malformedURLException) {
            // empty catch block
        }
        if (this.fenAide == null) {
            this.fenAide = new BrowserAide(urlTotale.toExternalForm());
        } else {
            this.fenAide.hyperlinkUpdate(new HyperlinkEvent(this, HyperlinkEvent.EventType.ACTIVATED, urlTotale));
        }
        this.fenAide.setVisible(true);
    }

    private void MBilanDonneesActionPerformed(ActionEvent evt) {
        this.MiseAJourBilanDonnees();
    }

    private void BExporterActionPerformed(ActionEvent evt) {
        Export.Exporter(this, this.getDEFAULT_PATH());
    }

    private void BResSynthActionPerformed(ActionEvent evt) {
        if (this.getLePDC().getAffichageEnCours() == 5 || this.getLePDC().getAffichageEnCours() == 6) {
            this.MResSISynthActionPerformed(evt);
        } else {
            this.MResVerifSESynthActionPerformed(evt);
        }
    }

    private void BResDetaillesActionPerformed(ActionEvent evt) {
        if (this.getLePDC().getAffichageEnCours() != 5 && this.getLePDC().getAffichageEnCours() != 6) {
            this.MResVerifSEDetailActionPerformed(evt);
        }
    }

    private void BResExpertActionPerformed(ActionEvent evt) {
        if (this.getLePDC().getAffichageEnCours() == 5 || this.getLePDC().getAffichageEnCours() == 6) {
            this.MResSIExpertActionPerformed(evt);
        } else {
            this.MResVerifSEExpertActionPerformed(evt);
        }
    }

    private void MResCompActionPerformed(ActionEvent evt) {
        this.setCursor(new Cursor(3));
        ComparaisonStructures.ComparaisonStructures(this, this.getLePDC());
        this.setCursor(new Cursor(0));
        String res = DecoderResultats.afficheDebutResultat(this.logo, this.projet, this.getLePDC(), "Comparaison de structure pour la stabilit\u00e9 externe", "");
        this.panelResultCompar = new PanelResultatsComp(this.compStrucTableModel, this);
        this.panelResultCompar.setDonnees(res);
        this.getLePDC().setResCS(res);
        this.getLePDC().setAffichageEnCours(7);
        this.getLePDC().setStabComp(true);
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultCompar);
        this.autoriserResultats();
        this.repaint();
        this.projetSauv = false;
    }

    private void MResSIExpertActionPerformed(ActionEvent evt) {
        this.BResDetailles.setEnabled(false);
        PlanDeCoupe planDeCoupe = this.getLePDC();
        String res = DecoderResultats.afficheDebutResultat(this.logo, this.projet, planDeCoupe, "V\u00e9rification de la stabilit\u00e9 interne", "expert");
        res = String.valueOf(res) + AffStabInterne.affResExpert(this.getLePDC());
        GestionModelsJTables.setModelResSI(this, false, this.stabIntTableModelVoile, this.stabIntTableModelTalon, this.stabIntTableModelBavolet, this.nonApplicable);
        this.panelResultStabInt = new PResultatsSI(this.stabIntTableModelVoile, this.stabIntTableModelBavolet, this.stabIntTableModelTalon, this);
        this.panelResultStabInt.agrandirHauteurLignes(true);
        this.panelResultStabInt.setTypeRes(2);
        this.panelResultStabInt.setDonnees(res);
        planDeCoupe.setAffichageEnCours(5);
        planDeCoupe.setResExpertSI(res);
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultStabInt);
        this.repaint();
        this.projetSauv = false;
    }

    private void MResSISynthActionPerformed(ActionEvent evt) {
        this.BResDetailles.setEnabled(false);
        PlanDeCoupe planDeCoupe = this.getLePDC();
        String res = DecoderResultats.afficheDebutResultat(this.logo, this.projet, planDeCoupe, "V\u00e9rification de la stabilit\u00e9 interne", "synth\u00e9tique");
        res = String.valueOf(res) + AffStabInterne.affResSynth(planDeCoupe);
        GestionModelsJTables.setModelResSI(this, true, this.stabIntTableModelVoile, this.stabIntTableModelTalon, this.stabIntTableModelBavolet, this.nonApplicable);
        this.panelResultStabInt = new PResultatsSI(this.stabIntTableModelVoile, this.stabIntTableModelBavolet, this.stabIntTableModelTalon, this);
        this.panelResultStabInt.agrandirHauteurLignes(false);
        this.panelResultStabInt.setTypeRes(0);
        this.panelResultStabInt.setDonnees(res);
        planDeCoupe.setAffichageEnCours(6);
        planDeCoupe.setResSynthSI(res);
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultStabInt);
        this.repaint();
        this.projetSauv = false;
    }

    private void MResOptActionPerformed(ActionEvent evt) {
        PlanDeCoupe planDeCoupe = this.getLePDC();
        TreeMap lesopt = new TreeMap();
        lesopt = (TreeMap)this.projet.getLesCoupesOptimisees().get(planDeCoupe.getNom());
        GestionModelsJTables.setModelResOpt(this, lesopt, DOptimisation.getNbOptimisations(), this.croix, this.check, this.nonApplicable);
        this.panelResultOptim = new PResultatsOpt(this.optTableModel, this);
        this.panelResultOptim.setDonnees(DecoderResultats.afficheDebutResultat(this.logo, this.projet, planDeCoupe, "en optimisation", ""));
        planDeCoupe.setAffichageEnCours(8);
        planDeCoupe.setStabOpt(true);
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultOptim);
        this.repaint();
    }

    private void MResVerifSEExpertActionPerformed(ActionEvent evt) {
        this.BResDetailles.setEnabled(true);
        PlanDeCoupe planDeCoupe = this.getLePDC();
        String res = DecoderResultats.afficheDebutResultat(this.logo, this.projet, planDeCoupe, "V\u00e9rification de la stabilit\u00e9 externe", "expert");
        res = String.valueOf(res) + AffStabExterne.affResExpert(planDeCoupe);
        GestionModelsJTables.setModelResSimpEL(this, false, this.resSimpTableModelEL, this.croix, this.check, this.nonApplicable);
        GestionModelsJTables.setModelResSimpActions(this, this.resSimpTableModelActions);
        this.panelResultat = new PResultats(this.resSimpTableModelEL, this.resSimpTableModelActions, this);
        this.panelResultat.setTypeRes(2);
        this.panelResultat.setDonnees(res);
        planDeCoupe.setResExpert(res);
        planDeCoupe.setAffichageEnCours(4);
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultat);
        this.repaint();
    }

    private void MResVerifSEDetailActionPerformed(ActionEvent evt) {
        this.BResDetailles.setEnabled(true);
        PlanDeCoupe planDeCoupe = this.getLePDC();
        String res = DecoderResultats.afficheDebutResultat(this.logo, this.projet, planDeCoupe, "V\u00e9rification de la stabilit\u00e9 externe", "d\u00e9taill\u00e9e");
        res = String.valueOf(res) + AffStabExterne.affResDetail(planDeCoupe);
        GestionModelsJTables.setModelResSimpEL(this, false, this.resSimpTableModelEL, this.croix, this.check, this.nonApplicable);
        GestionModelsJTables.setModelResSimpActions(this, this.resSimpTableModelActions);
        this.panelResultat = new PResultats(this.resSimpTableModelEL, this.resSimpTableModelActions, this);
        this.panelResultat.setTypeRes(1);
        planDeCoupe.setResDetail(res);
        planDeCoupe.setAffichageEnCours(3);
        this.panelResultat.setDonnees(res);
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultat);
        this.panelResultat.validate();
        this.repaint();
    }

    private void MResVerifSESynthActionPerformed(ActionEvent evt) {
        this.BResDetailles.setEnabled(true);
        PlanDeCoupe planDeCoupe = this.getLePDC();
        String res = DecoderResultats.afficheDebutResultat(this.logo, this.projet, planDeCoupe, "V\u00e9rification de la stabilit\u00e9 externe", "synth\u00e9tique");
        res = String.valueOf(res) + AffStabExterne.affResSynth(planDeCoupe);
        GestionModelsJTables.setModelResSimpEL(this, true, this.resSimpTableModelEL, this.croix, this.check, this.nonApplicable);
        GestionModelsJTables.setModelResSimpActions(this, this.resSimpTableModelActions);
        this.panelResultat = new PResultats(this.resSimpTableModelEL, this.resSimpTableModelActions, this);
        this.panelResultat.setTypeRes(this.panelResultat.SYNTH);
        this.panelResultat.setDonnees(res);
        planDeCoupe.setAffichageEnCours(2);
        planDeCoupe.setResSynth(res);
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultat);
        this.repaint();
    }

    private void MCompActionPerformed(ActionEvent evt) {
        String s = this.getLePDC().getStructure();
        if (s.equals("Autostable")) {
            this.MCompPoids.setEnabled(false);
        } else if (s.equals("Poids")) {
            this.MCompAuto.setEnabled(false);
        }
    }

    private void MCompPoidsActionPerformed(ActionEvent evt) {
        CoupeAutostablePoids CoupeCompar\u00e9e = new CoupeAutostablePoids();
        CoupeCompar\u00e9e.setTypeStructure(1);
        CoupeCompar\u00e9e.setLesCDC(new TreeMap(this.getLePDC().getLesCDC()));
        CoupeCompar\u00e9e.setNom(this.getLePDC().getNom());
        CoupeCompar\u00e9e.setHautTotale(this.getLePDC().getHautTotale());
        CoupeCompar\u00e9e.setDateSaisie(GestionDate.affDate());
        this.fenGeomPoids.setCoupe(CoupeCompar\u00e9e);
        this.fenGeomPoids.setVisible(true);
        if (this.fenGeomPoids.isOK()) {
            this.getLePDC().setDateCalcul(GestionDate.affDate());
            this.projet.addCoupeComparee(this.getLePDC(), CoupeCompar\u00e9e);
            this.autoriserResultats();
            this.MResCompActionPerformed(evt);
        }
    }

    private void MCompAutoActionPerformed(ActionEvent evt) {
        CoupeAutostablePoids CoupeCompar\u00e9e = new CoupeAutostablePoids();
        CoupeCompar\u00e9e.setTypeStructure(0);
        CoupeCompar\u00e9e.setLesCDC(new TreeMap(this.getLePDC().getLesCDC()));
        CoupeCompar\u00e9e.setNom(this.getLePDC().getNom());
        CoupeCompar\u00e9e.setHautTotale(this.getLePDC().getHautTotale());
        CoupeCompar\u00e9e.setDateSaisie(GestionDate.affDate());
        this.fenGeomAuto.setCoupe(CoupeCompar\u00e9e);
        this.fenGeomAuto.setVisible(true);
        if (this.fenGeomAuto.isOK()) {
            this.getLePDC().setDateCalcul(GestionDate.affDate());
            this.projet.addCoupeComparee(this.getLePDC(), CoupeCompar\u00e9e);
            this.autoriserResultats();
            this.MResCompActionPerformed(evt);
        }
    }

    private void MVerificationActionPerformed(ActionEvent evt) {
        PlanDeCoupe planDeCoupe = this.getLePDC();
        if (planDeCoupe.verifDonneesAvantCalcul().isEmpty()) {
            this.getLePDC().setDateCalcul(GestionDate.affDate());
            this.setCursor(new Cursor(3));
            planDeCoupe.calculerStabExtPC();
            this.setCursor(new Cursor(0));
            this.autoriserResultats();
            this.MResVerifSESynthActionPerformed(evt);
        } else {
            JOptionPane.showMessageDialog(this, DecoderResultats.afficherErreur(planDeCoupe, planDeCoupe.verifDonneesAvantCalcul()), "Erreur(s) dans les donn\u00e9es saisies", 0);
        }
    }

    private void MImprimerActionPerformed(ActionEvent evt) {
        switch (this.getLePDC().getAffichageEnCours()) {
            case 2: {
                PrintFrame.printComp(this.panelResultat.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 3: {
                PrintFrame.printComp(this.panelResultat.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 4: {
                PrintFrame.printComp(this.panelResultat.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 6: {
                PrintFrame.printComp(this.panelResultStabInt.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 5: {
                PrintFrame.printComp(this.panelResultStabInt.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 8: {
                PrintFrame.printComp(this.panelResultOptim.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 7: {
                PrintFrame.printComp(this.panelResultCompar.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 1: {
                PrintFrame.printComp(this.panelDonnees.getDonneesImpression(), null, null, null, this);
                break;
            }
            case 0: {
                JOptionPane.showMessageDialog(this, "Il n'y a pas de donn\u00e9es \u00e0 imprimer", "Erreur impression", 0);
            }
        }
        this.repaint();
    }

    private void MSIOptionsActionPerformed(ActionEvent evt) {
        this.fenOptionSI.setVisible(true);
    }

    private void MOptimisationActionPerformed(ActionEvent evt) {
        this.fenOptimisation.setStructure(this.getLePDC().getTypeStructure());
        this.fenOptimisation.setVisible(true);
        Vector lesVerifs = new Vector();
        if (this.fenOptimisation.isOK()) {
            this.getLePDC().setDateCalcul(GestionDate.affDate());
            this.setCursor(new Cursor(3));
            lesVerifs = OptimisationStabiliteExterne.Optimiser(this.fenOptimisation.getLesCoupes());
            this.setCursor(new Cursor(0));
            TreeMap<String, Object> t = new TreeMap<String, Object>();
            t.put("lesVerifs", lesVerifs);
            t.put("Param1", this.fenOptimisation.getParam1());
            t.put("MaxParam1", this.fenOptimisation.getMaxParam1());
            t.put("MinParam1", this.fenOptimisation.getMinParam1());
            t.put("Param2", this.fenOptimisation.getParam2());
            t.put("MaxParam2", this.fenOptimisation.getMaxParam2());
            t.put("MinParam2", this.fenOptimisation.getMinParam2());
            this.getProjet().getLesCoupesOptimisees().put(this.getLePDC().getNom(), t);
            this.MResOptActionPerformed(null);
        }
    }

    private void MOptionsActionPerformed(ActionEvent evt) {
        this.fenOptionSE.setVisible(true);
    }

    private void MDCasDeChargeActionPerformed(ActionEvent evt) {
        this.fenBilanCDC.setVisible(true);
    }

    private void MProprietesActionPerformed(ActionEvent evt) {
        Hashtable h = new Hashtable();
        h = this.projet.getValues();
        this.fenNouvFichier.initChampsProprietes(this.projet.getValues());
        this.fenNouvFichier.setModeVisuProp(true);
        this.fenNouvFichier.setVisible(true);
        if (this.getNomFichier().compareTo("") == 0) {
            this.setTitle("Barto " + this.version + " - " + this.getProjet().getNom());
        }
        this.MiseAJourBilanDonnees();
    }

    private void MSupprimerPDCActionPerformed(ActionEvent evt) {
        this.fenPlanDeCoupe.choixCoupe(2);
        this.fenPlanDeCoupe.setVisible(true);
        this.autoriserCalculs();
        this.autoriserResultats();
    }

    private void MModifierPDCActionPerformed(ActionEvent evt) {
        this.fenPlanDeCoupe.choixCoupe(1);
        this.fenPlanDeCoupe.setVisible(true);
    }

    private void MNouveauPDCActionPerformed(ActionEvent evt) {
        this.fenPlanDeCoupe.choixCoupe(0);
        this.fenPlanDeCoupe.setVisible(true);
        if (this.fenPlanDeCoupe.isOK()) {
            this.autoriserCalculs();
            this.TPane.setVisible(true);
            this.BDonnees.setEnabled(true);
            if (this.getSelectedPDC() != -1) {
                this.MDGeom.setAccelerator(KeyStroke.getKeyStroke(71, 2));
                this.MDCasDeCharge.setAccelerator(KeyStroke.getKeyStroke(68, 2));
            }
            if (this.getSelectedPDC() == -1) {
                this.TPane.setVisible(false);
            }
            this.MiseAJourBilanDonnees();
            this.MModifierPDC.setEnabled(true);
            this.MSupprimerPDC.setEnabled(true);
        }
    }

    private void MCStabIntActionPerformed(ActionEvent evt) {
        if (this.getLePDC().verifDonneesAvantCalcul().isEmpty()) {
            this.fenStabInt.setVisible(true);
            if (this.fenStabInt.isOK()) {
                if (!this.getLePDC().isStabExtCalc()) {
                    this.getLePDC().calculerStabExtPC();
                }
                if (!DecoderResultats.isStabExtVerif(this.getLePDC())) {
                    int ret = 0;
                    ret = JOptionPane.showConfirmDialog(this, "<html>La stabilit\u00e9 externe de l'ouvrage n'est pas v\u00e9rifi\u00e9e!<p>Voulez-vous continuer?</p></html>", "Attention", 0);
                    if (ret == 0) {
                        this.setCursor(new Cursor(3));
                        this.getLePDC().calculerStabIntPC();
                        this.setCursor(new Cursor(0));
                        this.autoriserResultats();
                        this.MResSISynthActionPerformed(evt);
                    }
                } else {
                    this.setCursor(new Cursor(3));
                    this.getLePDC().calculerStabIntPC();
                    this.setCursor(new Cursor(0));
                    this.autoriserResultats();
                    this.MResSISynthActionPerformed(evt);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, DecoderResultats.afficherErreur(this.getLePDC(), this.getLePDC().verifDonneesAvantCalcul()), "Erreur(s) dans les donn\u00e9es saisies", 0);
        }
    }

    private void MAProposActionPerformed(ActionEvent evt) {
        this.fenAPropos.setVisible(true);
    }

    private void MDGeomActionPerformed(ActionEvent evt) {
        CoupeAutostablePoids coupe;
        String s = this.getLePDC().getStructure();
        if (s.equals("Autostable")) {
            coupe = (CoupeAutostablePoids)this.getLePDC();
            this.fenGeomAuto.setCoupe(coupe);
            this.fenGeomAuto.setVisible(true);
            this.projet.setElementAt(this.fenGeomAuto.getCoupe(), this.TPane.getSelectedIndex());
        }
        if (s.equals("Poids")) {
            coupe = (CoupeAutostablePoids)this.getLePDC();
            this.fenGeomPoids.setCoupe(coupe);
            this.fenGeomPoids.setVisible(true);
            this.projet.setElementAt(this.fenGeomPoids.getCoupe(), this.TPane.getSelectedIndex());
        }
    }

    private void MDGRemblaiActionPerformed(ActionEvent evt) {
        MRemblai m = new MRemblai();
        this.fenRemblai.setDonnees(m);
        this.fenRemblai.setVisible(true);
    }

    private void MDGFondationActionPerformed(ActionEvent evt) {
        this.fenFondation.setDonnees(new Fondation());
        this.fenFondation.setVisible(true);
    }

    private void MDGOptionsActionPerformed(ActionEvent evt) {
        this.fenOptionGeotech.setVisible(true);
    }

    private void MMateriauxActionPerformed(ActionEvent evt) {
        PlanDeCoupe pdc = this.getLePDC();
        this.fenMateriaux.setMateriaux(pdc.getLeBeton(), pdc.getLeAcier());
        this.fenMateriaux.setVisible(true);
    }

    private void BEnregistrerActionPerformed(ActionEvent evt) {
        if (this.getNomFichier().compareTo("") != 0) {
            this.setCursor(new Cursor(3));
            EcritureFichier.sauver(false, this);
            this.setCursor(new Cursor(0));
        } else {
            this.setCursor(new Cursor(3));
            EcritureFichier.sauver(true, this);
            this.setCursor(new Cursor(0));
            this.setTitle("Barto " + this.version + " - " + this.getNomFichier());
        }
    }

    private void MEnregistrerActionPerformed(ActionEvent evt) {
        if (this.getNomFichier().compareTo("") != 0) {
            this.setCursor(new Cursor(3));
            EcritureFichier.sauver(false, this);
            this.setCursor(new Cursor(0));
        } else {
            this.setCursor(new Cursor(3));
            EcritureFichier.sauver(true, this);
            this.setCursor(new Cursor(0));
            this.setTitle("Barto " + this.version + " - " + this.getNomFichier());
        }
    }

    private void MEnregistrerSousActionPerformed(ActionEvent evt) {
        this.setCursor(new Cursor(3));
        EcritureFichier.sauver(true, this);
        this.setCursor(new Cursor(0));
        this.menuEnregistrer.setEnabled(true);
        this.BEnregistrer.setEnabled(true);
        this.setTitle("Barto " + this.version + " - " + this.getNomFichier());
    }

    private void MFermerActionPerformed(ActionEvent evt) {
        if (!this.projetSauv && this.projetOpen) {
            JOptionPane j = new JOptionPane();
            int ferm = JOptionPane.showConfirmDialog(this, "Enregistrer le projet avant " + this.fermetureProjet, " ? Enregistrement", 1);
            switch (ferm) {
                case 1: {
                    this.setProjetOpen(false);
                    this.setNomFichier("");
                    this.projetOpen = false;
                    this.projetSauv = false;
                    this.majMenusFerme();
                    this.JLabelImage.setVisible(true);
                    break;
                }
                case 0: {
                    if (this.nomFichier.compareTo("") != 0) {
                        this.setCursor(new Cursor(3));
                        EcritureFichier.sauver(false, this);
                        this.setCursor(new Cursor(0));
                    } else {
                        this.setCursor(new Cursor(3));
                        EcritureFichier.sauver(true, this);
                        this.setCursor(new Cursor(0));
                    }
                    this.setNomFichier("");
                    this.majMenusFerme();
                    this.JLabelImage.setVisible(true);
                    this.projetOpen = false;
                    this.projetSauv = false;
                    break;
                }
                case 2: {
                    this.repaint();
                }
            }
        } else {
            this.majMenusFerme();
            this.JLabelImage.setVisible(true);
            this.projetOpen = false;
            this.projetSauv = false;
        }
    }

    private void MOuvrirActionPerformed(ActionEvent evt) {
        this.fermetureProjet = "d'en ouvrir un nouveau ?";
        if (this.projetOpen && !this.projetSauv) {
            this.MFermerActionPerformed(null);
        }
        if (!this.projetSauv && !this.projetOpen || this.projetSauv && this.projetOpen) {
            this.TPane.removeAll();
            this.setNomFichier("");
            this.setCursor(new Cursor(3));
            LectureFichier LectureFichier2 = new LectureFichier();
            int retour = LectureFichier2.lire(this);
            this.setCursor(new Cursor(0));
            if (retour == LectureFichier.BON) {
                this.majMenusOuvre();
                String titre = "Barto " + this.version + " - " + this.nomFichier;
                this.setTitle(titre);
                if (this.projet.getlesPlansDeCoupes().size() > 0) {
                    PlanDeCoupe pdc = (PlanDeCoupe)this.projet.getlesPlansDeCoupes().get(0);
                    this.setSelectedPDC(0);
                    ChangeListener[] CL = this.TPane.getChangeListeners();
                    ChangeListener leCL = CL[0];
                    this.TPane.removeChangeListener(leCL);
                    this.TPane.setSelectedIndex(0);
                    this.TPane.addChangeListener(leCL);
                    this.TPane.setVisible(true);
                    this.TPaneTabChanged();
                    this.BDonnees.setEnabled(true);
                    this.MDonnees.setEnabled(true);
                    this.MModifierPDC.setEnabled(true);
                    this.MSupprimerPDC.setEnabled(true);
                    this.MComp.setEnabled(true);
                    if (pdc.getAffichageEnCours() == 5 || pdc.getAffichageEnCours() == 6) {
                        this.BResDetailles.setEnabled(false);
                    }
                    switch (pdc.getAffichageEnCours()) {
                        case 0: {
                            this.MBilanDonneesActionPerformed(evt);
                            break;
                        }
                        case 1: {
                            this.MBilanDonneesActionPerformed(evt);
                            break;
                        }
                        case 2: {
                            this.MResVerifSESynthActionPerformed(evt);
                            break;
                        }
                        case 3: {
                            this.MResVerifSEDetailActionPerformed(evt);
                            break;
                        }
                        case 4: {
                            this.MResVerifSEExpertActionPerformed(evt);
                            break;
                        }
                        case 6: {
                            this.MResSISynthActionPerformed(evt);
                            break;
                        }
                        case 5: {
                            this.MResSIExpertActionPerformed(evt);
                            break;
                        }
                        case 7: {
                            this.MResCompActionPerformed(evt);
                            break;
                        }
                        case 8: {
                            this.MResOptActionPerformed(evt);
                        }
                    }
                    this.autoriserCalculs();
                    this.autoriserResultats();
                    if (this.getSelectedPDC() != -1) {
                        this.MDGeom.setAccelerator(KeyStroke.getKeyStroke(71, 2));
                        this.MDCasDeCharge.setAccelerator(KeyStroke.getKeyStroke(68, 2));
                    }
                } else {
                    this.autoriserCalculs();
                    this.autoriserResultats();
                    this.TPane.removeAll();
                    this.TPane.setVisible(false);
                }
                this.projetSauv = true;
                this.projetOpen = true;
            } else if (retour == LectureFichier.BAD) {
                this.MOuvrirActionPerformed(evt);
            }
        }
        this.fermetureProjet = "de le fermer ?";
    }

    private void MNouveauActionPerformed(ActionEvent evt) {
        this.fermetureProjet = "d'en cr\u00e9er un nouveau ?";
        if (this.projetOpen && !this.projetSauv) {
            this.MFermerActionPerformed(null);
        }
        if (!this.projetSauv && !this.projetOpen || this.projetSauv && this.projetOpen) {
            this.fenNouvFichier.initChampsCreation();
            this.fenNouvFichier.setModeVisuProp(false);
            this.fenNouvFichier.setVisible(true);
            if (this.fenNouvFichier.getChoixSortieFenetre() == 1) {
                this.majMenusOuvre();
                this.noPDC();
                this.setTitle("Barto " + this.version + " - " + this.getProjet().getNom());
                this.setNomFichier("");
                this.projetSauv = false;
                this.projetOpen = true;
                this.fermetureProjet = "de le fermer ?";
            }
        }
    }

    private void MQuitterActionPerformed(ActionEvent evt) {
        if (!this.projetSauv && this.projetOpen) {
            JOptionPane j = new JOptionPane();
            int quit = JOptionPane.showConfirmDialog(this, "Enregistrer le projet avant de quitter ?", "Fermeture", 1);
            switch (quit) {
                case 0: {
                    this.setCursor(new Cursor(3));
                    EcritureFichier.sauver(true, this);
                    this.setCursor(new Cursor(0));
                    System.exit(0);
                    break;
                }
                case 1: {
                    System.exit(0);
                    break;
                }
                case 2: {
                    this.setVisible(true);
                }
            }
        } else {
            System.exit(0);
        }
    }

    public void majMenusFerme() {
        this.MFermer.setEnabled(false);
        this.menuEnregistrer.setEnabled(false);
        this.MEnregistrerSous.setEnabled(false);
        this.MImprimer.setEnabled(false);
        this.MProprietes.setEnabled(false);
        this.MPlanCoupe.setEnabled(false);
        this.MNouveauPDC.setAccelerator(null);
        this.MDonnees.setEnabled(false);
        this.MCalcul.setEnabled(false);
        this.menuResultats.setEnabled(false);
        this.BEnregistrer.setEnabled(false);
        this.BDonnees.setEnabled(false);
        this.BOuvrir.setEnabled(true);
        this.MOuvrir.setEnabled(true);
        this.BNouveau.setEnabled(true);
        this.MNouveau.setEnabled(true);
        this.BNouveau.setEnabled(true);
        this.boutonExporter.setEnabled(false);
        this.BResSynth.setEnabled(false);
        this.BResDetailles.setEnabled(false);
        this.BResExpert.setEnabled(false);
        this.setTitle("Barto " + this.version);
        this.TPane.removeAll();
        this.TPane.setVisible(false);
        this.repaint();
        this.validate();
    }

    public void majMenusOuvre() {
        this.JLabelImage.setVisible(false);
        this.MFermer.setEnabled(true);
        this.menuEnregistrer.setEnabled(true);
        this.MEnregistrerSous.setEnabled(true);
        this.BEnregistrer.setEnabled(true);
        this.MImprimer.setEnabled(false);
        this.MProprietes.setEnabled(true);
        this.MPlanCoupe.setEnabled(true);
        this.MModifierPDC.setEnabled(false);
        this.MSupprimerPDC.setEnabled(false);
        this.MNouveauPDC.setAccelerator(KeyStroke.getKeyStroke(67, 2));
    }

    public ListeCDCTableModel getModelCDC() {
        return this.listeCDCTableModel;
    }

    public void autoriserCalculs() {
        if (!this.getProjet().getlesPlansDeCoupes().isEmpty()) {
            this.MImprimer.setEnabled(true);
            this.boutonExporter.setEnabled(true);
            if (this.getLePDC().cdcCount() > 0) {
                this.MCalcul.setEnabled(true);
            } else {
                this.MCalcul.setEnabled(false);
            }
        } else {
            this.MImprimer.setEnabled(false);
            this.boutonExporter.setEnabled(false);
            this.MCalcul.setEnabled(false);
        }
    }

    public void autoriserResultats() {
        if (this.projet.getlesPlansDeCoupes().size() > 0) {
            if (this.getLePDC().isStabExtCalc()) {
                this.menuResultats.setEnabled(true);
                this.MResVerifSE.setEnabled(true);
                this.BResSynth.setEnabled(true);
                this.BResDetailles.setEnabled(true);
                this.BResExpert.setEnabled(true);
                if (this.getLePDC().isStabIntCalc()) {
                    this.MResSI.setEnabled(true);
                    if (!this.getLePDC().isStabOpt()) {
                        this.MResOpt.setEnabled(false);
                        if (this.getLePDC().isStabComp()) {
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                        }
                    } else {
                        this.MResOpt.setEnabled(true);
                        if (this.getLePDC().isStabComp()) {
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                        }
                    }
                } else {
                    this.MResSI.setEnabled(false);
                    if (!this.getLePDC().isStabOpt()) {
                        this.MResOpt.setEnabled(false);
                        if (this.getLePDC().isStabComp()) {
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                        }
                    } else {
                        this.MResOpt.setEnabled(true);
                        if (this.getLePDC().isStabComp()) {
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                        }
                    }
                }
            } else {
                this.MResVerifSE.setEnabled(false);
                if (this.getLePDC().isStabIntCalc()) {
                    this.BResSynth.setEnabled(true);
                    this.BResExpert.setEnabled(true);
                    this.menuResultats.setEnabled(true);
                    this.MResSI.setEnabled(true);
                    if (!this.getLePDC().isStabOpt()) {
                        this.MResOpt.setEnabled(false);
                        if (this.getLePDC().isStabComp()) {
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                        }
                    } else {
                        this.MResOpt.setEnabled(true);
                        if (this.getLePDC().isStabComp()) {
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                        }
                    }
                } else {
                    this.MResSI.setEnabled(false);
                    this.BResSynth.setEnabled(false);
                    this.BResDetailles.setEnabled(false);
                    this.BResExpert.setEnabled(false);
                    if (!this.getLePDC().isStabOpt()) {
                        this.MResOpt.setEnabled(false);
                        if (this.getLePDC().isStabComp()) {
                            this.menuResultats.setEnabled(true);
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                            this.menuResultats.setEnabled(false);
                            this.getLePDC().setDateCalcul("");
                        }
                    } else {
                        this.menuResultats.setEnabled(true);
                        this.MResOpt.setEnabled(true);
                        if (this.getLePDC().isStabComp()) {
                            this.MResComp.setEnabled(true);
                        } else {
                            this.MResComp.setEnabled(false);
                        }
                    }
                }
            }
        }
    }

    public void MiseAJourBilanDonnees() {
        if (!this.getProjet().getlesPlansDeCoupes().isEmpty()) {
            GestionModelsJTables.setModelBilanDonnees(this, this.bilanDonneesTableModel);
            this.panelDonnees = new PDonnees(this.bilanDonneesTableModel, this, this.fenCasDeCharge);
            String donnees = BilanDesDonnees.affBilanDesDonnees(this.getProjet(), this.getLePDC(), this.logo, this.panelDonnees.getWidth());
            this.getLePDC().setAffichageEnCours(1);
            this.getLePDC().getLesCDC();
            this.getLePDC().setDonnees(donnees);
            this.panelDonnees.setDonnees(donnees);
            this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelDonnees);
            this.validate();
            this.repaint();
        }
    }

    public int getSelectedPDC() {
        if (!this.getProjet().getlesPlansDeCoupes().isEmpty()) {
            return this.TPane.getSelectedIndex();
        }
        return -1;
    }

    public PlanDeCoupe getLePDC() {
        return this.projet.elementAt(this.getSelectedPDC());
    }

    public void setSelectedPDC(int i) {
        if (i < this.projet.size()) {
            this.TPane.setSelectedIndex(i);
            this.projet.setNumPlanDeCoupeEnCours(i);
        }
    }

    public int getNbPDC() {
        return this.projet.size();
    }

    public void ajouterPDC(PlanDeCoupe pdc) {
        String nomPDC = pdc.getNom();
        this.projet.addElement(pdc);
        int nbTabs = this.TPane.getTabCount();
        this.TPane.insertTab(nomPDC, null, new PDonnees(null, this, this.fenCasDeCharge), "Cette onglet correspond au plan de coupe '" + nomPDC + "'", nbTabs);
        this.TPane.setSelectedIndex(this.TPane.getTabCount() - 1);
        this.MDonnees.setEnabled(true);
        this.TPane.setEnabledAt(nbTabs, true);
        this.TPane.validate();
        this.TPane.repaint();
    }

    public void supprimerPDC(int num) {
        ((JPanel)this.TPane.getComponentAt(num)).setVisible(false);
        this.TPane.removeTabAt(num);
        this.projet.removeElementAt(num);
        this.TPane.validate();
        this.TPane.repaint();
        this.validate();
        this.repaint();
        if (this.TPane.getTabCount() == 0) {
            this.MDonnees.setEnabled(false);
            this.MSupprimerPDC.setEnabled(false);
            this.MModifierPDC.setEnabled(false);
            this.MCalcul.setEnabled(false);
            this.menuResultats.setEnabled(false);
            this.boutonExporter.setEnabled(false);
            this.BDonnees.setEnabled(false);
            this.BResSynth.setEnabled(false);
            this.BResDetailles.setEnabled(false);
            this.BResExpert.setEnabled(false);
            this.TPane.setVisible(false);
        } else {
            this.setSelectedPDC(0);
            GestionModelsJTables.setModelBilanDonnees(this, this.bilanDonneesTableModel);
        }
    }

    public void modifierPDC(String nom, int struct) {
        this.TPane.setTitleAt(this.getSelectedPDC(), nom);
        this.projet.elementAt(this.TPane.getSelectedIndex()).setNom(nom);
        if (struct == 0) {
            this.getLePDC().setFruitAmont(0.0);
            this.getLePDC().setFruitAval(0.0);
        }
        this.projet.elementAt(this.TPane.getSelectedIndex()).setTypeStructure(struct);
    }

    public void noPDC() {
        this.TPane.removeAll();
        this.MDonnees.setEnabled(false);
    }

    public void affPanelResult(PlanDeCoupe pdc, int typeRes) {
        GestionModelsJTables.setModelResSimpEL(this, typeRes == 0, this.resSimpTableModelEL, this.croix, this.check, this.nonApplicable);
        GestionModelsJTables.setModelResSimpActions(this, this.resSimpTableModelActions);
        this.panelResultat = new PResultats(this.resSimpTableModelEL, this.resSimpTableModelActions, this);
        switch (typeRes) {
            case 0: {
                this.panelResultat.setDonnees(pdc.getResSynth());
                break;
            }
            case 1: {
                this.panelResultat.setDonnees(pdc.getResDetail());
                break;
            }
            case 2: {
                this.panelResultat.setDonnees(pdc.getResExpert());
            }
        }
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultat);
    }

    public void affPRSI(PlanDeCoupe pdc, boolean synth\u00e9tique) {
        GestionModelsJTables.setModelResSI(this, synth\u00e9tique, this.stabIntTableModelVoile, this.stabIntTableModelTalon, this.stabIntTableModelBavolet, this.nonApplicable);
        this.panelResultStabInt = new PResultatsSI(this.stabIntTableModelVoile, this.stabIntTableModelBavolet, this.stabIntTableModelTalon, this);
        if (synth\u00e9tique) {
            this.panelResultStabInt.agrandirHauteurLignes(false);
            this.panelResultStabInt.setDonnees(pdc.getResSynthSI());
        } else {
            this.panelResultStabInt.agrandirHauteurLignes(true);
            this.panelResultStabInt.setDonnees(pdc.getResExpertSI());
        }
        this.TPane.setComponentAt(this.TPane.getSelectedIndex(), this.panelResultStabInt);
        this.BResDetailles.setEnabled(false);
    }

    public void addTab(String nom) {
        this.TPane.addTab(nom, null, null, "Cette onglet correspond au plan de coupe '" + nom + "'");
        ChangeListener[] CL = this.TPane.getChangeListeners();
        ChangeListener leCL = CL[0];
        this.TPane.removeChangeListener(leCL);
        this.TPane.setSelectedIndex(this.TPane.getTabCount() - 1);
        this.TPane.addChangeListener(leCL);
    }

    public void faireModelCDC() {
        GestionModelsJTables.setModelCDC(this, this.listeCDCTableModel);
    }

    public void faireModelCompStruct(ArrayList liste) {
        this.compStrucTableModel.setLignes(liste);
    }

    public void faireModelOpt(ArrayList AL, String[] cols) {
        this.optTableModel.setColumnNames(cols);
        this.optTableModel.setLignes(AL);
    }

    public void faireCalculsStabExt() {
        this.MVerificationActionPerformed(null);
    }

    public void faireCalculsOpt() {
        this.MOptimisationActionPerformed(null);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        new CastorMain().setVisible(true);
    }

    public Projet getProjet() {
        return this.projet;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public String getDir() {
        return this.dir;
    }

    public String getNomFichier() {
        return this.nomFichier;
    }

    public void setNomFichier(String nom) {
        this.nomFichier = nom;
    }

    public void setProjet(Projet projet) {
        this.projet = projet;
    }

    public String getDOSSIER_ICONES() {
        return DOSSIER_ICONES;
    }

    public DBilanCDC getFenBilanCDC() {
        return this.fenBilanCDC;
    }

    public JTabbedPane getTPane() {
        return this.TPane;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isProjetSauv() {
        return this.projetSauv;
    }

    public void setProjetSauv(boolean projetSauv) {
        this.projetSauv = projetSauv;
    }

    public String getICONE() {
        return ICONE;
    }

    public void setProjetOpen(boolean projetOpen) {
        this.projetOpen = projetOpen;
    }

    public boolean isProjetOpen() {
        return this.projetOpen;
    }

    public BrowserAide getFenAide() {
        return this.fenAide;
    }

    public URL getLogo() {
        return this.logo;
    }

    public Font getPoliceImpression() {
        return this.policeImpression;
    }

    public String getDEFAULT_PATH_SAVE() {
        return DEFAULT_PATH_SAVE;
    }

    public String getDEFAULT_PATH() {
        return DEFAULT_PATH;
    }

    public String getDEFAULT_PATH_CDC() {
        return DEFAULT_PATH_CDC;
    }

    public String getDEFAULT_PATH_FOND() {
        return DEFAULT_PATH_FOND;
    }

    public String getDEFAULT_PATH_REMB() {
        return DEFAULT_PATH_REMB;
    }

    public DCasDeCharge getFenCasDeCharge() {
        return this.fenCasDeCharge;
    }

    public String getFEUILLES_STYLES() {
        return FEUILLES_STYLES;
    }

    public ImageIcon getCroix() {
        return this.croix;
    }

    public ImageIcon getCheck() {
        return this.check;
    }

    public ImageIcon getNonApplicable() {
        return this.nonApplicable;
    }
}

