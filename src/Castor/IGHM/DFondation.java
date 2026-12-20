/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import Castor.ES.ExampleFileFilter;
import Castor.IGHM.DFondation_jLabel1_mouseAdapter;
import Castor.IGHM.MonComparateurDeChaines;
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
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Collections;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DFondation
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    String directory;
    private CastorMain parent;
    private Fondation fondation;
    private TreeMap lesFondations = new TreeMap();
    private String nomParDefaut;
    private boolean OK = false;
    private String nomFondInit = "";
    private Vector listeInitFond = new Vector();
    private Vector listeFinalFond = new Vector();
    public static String DOSSIER_ICONES = "/Castor/Icones";
    public static String ICONE_NEW = String.valueOf(DOSSIER_ICONES) + "/NEW.GIF";
    public static String ICON_WARNING = String.valueOf(DOSSIER_ICONES) + "/WARNING.GIF";
    private JPanel panelValeurs;
    private JPanel panelBoutons;
    private JComboBox CBNom;
    private JLabel jLabelContRuptSol;
    private JLabel jLabelNomFondation;
    private JLabel jLabelAngleFrott;
    private JTextField FieldAngle;
    private JLabel LabelUniteQPrimeU;
    private JButton BAnnuler;
    private JTextField FieldQPrimeU;
    private JLabel LabelUniteAngleFrotement;
    private JButton BValider;
    private JButton BExporter;
    private JButton BImporter;
    private JButton BSupprimer;
    private JLabel jLabel1 = new JLabel();

    public DFondation(JFrame parent, boolean modal, String dossier) {
        super((Frame)parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.directory = dossier;
        this.parent = (CastorMain)parent;
    }

    private void jbInit() {
        this.panelValeurs = new JPanel();
        this.panelBoutons = new JPanel();
        this.jLabelContRuptSol = new JLabel();
        this.jLabelAngleFrott = new JLabel();
        this.FieldQPrimeU = new JTextField();
        this.FieldAngle = new JTextField();
        this.LabelUniteQPrimeU = new JLabel();
        this.LabelUniteAngleFrotement = new JLabel();
        this.jLabelNomFondation = new JLabel();
        this.CBNom = new JComboBox();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.BExporter = new JButton();
        this.BImporter = new JButton();
        this.BSupprimer = new JButton();
        this.setTitle("Fondation");
        this.getContentPane().setLayout(new GridBagLayout());
        this.panelValeurs.setLayout(new GridBagLayout());
        this.panelBoutons.setLayout(new GridBagLayout());
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DFondation.this.closeDialog(evt);
            }
        });
        this.jLabelContRuptSol.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelContRuptSol.setText("Contrainte de rupture du sol");
        this.LabelUniteQPrimeU.setFont(new Font("MS Sans Serif", 1, 11));
        this.LabelUniteQPrimeU.setText("MPa");
        this.jLabelAngleFrott.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelAngleFrott.setText("<html><p>Angle de frottement </p>sol-fondation  (phi A)</html>");
        this.LabelUniteAngleFrotement.setFont(new Font("MS Sans Serif", 1, 11));
        this.LabelUniteAngleFrotement.setText("degr\u00e9s");
        this.jLabelNomFondation.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelNomFondation.setText("D\u00e9nomination de la fondation");
        this.panelValeurs.setMaximumSize(new Dimension(400, 100));
        this.panelValeurs.setMinimumSize(new Dimension(400, 100));
        this.panelValeurs.setPreferredSize(new Dimension(400, 100));
        this.panelBoutons.setMaximumSize(new Dimension(400, 50));
        this.panelBoutons.setMinimumSize(new Dimension(400, 50));
        this.panelBoutons.setPreferredSize(new Dimension(400, 50));
        this.FieldAngle.setMaximumSize(new Dimension(80, 21));
        this.FieldAngle.setMinimumSize(new Dimension(80, 21));
        this.FieldAngle.setPreferredSize(new Dimension(80, 21));
        this.FieldQPrimeU.setMaximumSize(new Dimension(80, 21));
        this.FieldQPrimeU.setMinimumSize(new Dimension(80, 21));
        this.FieldQPrimeU.setPreferredSize(new Dimension(80, 21));
        this.CBNom.setEditable(true);
        this.CBNom.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DFondation.this.CBNomActionPerformed(evt);
            }
        });
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DFondation.this.BValiderActionPerformed(evt);
            }
        });
        this.BExporter.setFont(new Font("MS Sans Serif", 1, 11));
        this.BExporter.setText("Exporter");
        this.BExporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DFondation.this.BExporterActionPerformed(evt);
            }
        });
        this.BImporter.setFont(new Font("MS Sans Serif", 1, 11));
        this.BImporter.setText("Importer");
        this.BImporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DFondation.this.BImporterActionPerformed(evt);
            }
        });
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DFondation.this.BAnnulerActionPerformed(evt);
            }
        });
        this.BSupprimer.setFont(new Font("MS Sans Serif", 1, 11));
        this.BSupprimer.setText("Supprimer");
        this.BSupprimer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DFondation.this.BSupprimer_actionPerformed(e);
            }
        });
        this.jLabel1.setIcon(new ImageIcon(this.getClass().getResource(ICON_WARNING)));
        this.jLabel1.addMouseListener(new DFondation_jLabel1_mouseAdapter(this));
        this.getContentPane().add((Component)this.panelValeurs, new GridBagConstraints(6, -1, 0, 17, 0.0, 0.0, 10, 0, new Insets(20, 0, 0, 20), -25, 22));
        this.getContentPane().add((Component)this.panelBoutons, new GridBagConstraints(-1, -1, 7, 30, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 70, 41));
        this.panelValeurs.add((Component)this.jLabelAngleFrott, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 13, 0, new Insets(0, 0, 30, 10), 40, 0));
        this.panelValeurs.add((Component)this.FieldAngle, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 30, 0), 0, 0));
        this.panelValeurs.add((Component)this.LabelUniteAngleFrotement, new GridBagConstraints(3, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 30, 0), 0, 0));
        this.panelValeurs.add((Component)this.jLabelNomFondation, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 13, 0, new Insets(0, 0, 30, 10), 0, 0));
        this.panelValeurs.add((Component)this.CBNom, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 30, 0), 0, 0));
        this.panelValeurs.add((Component)this.jLabelContRuptSol, new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0, 13, 0, new Insets(20, 0, 20, 10), 0, 0));
        this.panelValeurs.add((Component)this.FieldQPrimeU, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 10, 2, new Insets(20, 0, 10, 0), 0, 0));
        this.panelValeurs.add((Component)this.LabelUniteQPrimeU, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(20, 5, 20, 0), 0, 0));
        this.panelValeurs.add((Component)this.jLabel1, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panelBoutons.add((Component)this.BImporter, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.panelBoutons.add((Component)this.BValider, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0, 13, 0, new Insets(0, 0, 0, 11), 0, 0));
        this.panelBoutons.add((Component)this.BSupprimer, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 30, 0, 0), 0, 0));
        this.panelBoutons.add((Component)this.BAnnuler, new GridBagConstraints(3, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(10, -30, 0, -25), 0, 0));
        this.panelBoutons.add((Component)this.BExporter, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(488, 267));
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
            this.parent.affichageAide("DGeot");
        }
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

    private void CBNomActionPerformed(ActionEvent evt) {
        if (evt.getModifiers() == 16) {
            if (this.parent.getProjet().getFondation((String)this.CBNom.getSelectedItem()) != null) {
                this.fondation = this.parent.getProjet().getFondation((String)this.CBNom.getSelectedItem());
                this.FieldAngle.setText(String.valueOf(this.fondation.getAngleFrot()));
                this.FieldQPrimeU.setText(String.valueOf(this.fondation.getSigmaRupture()));
                this.nomFondInit = this.fondation.getNom();
                this.BSupprimer.setEnabled(true);
            } else {
                this.FieldAngle.setText(String.valueOf(this.fondation.getDefautAngleFrot()));
                this.FieldQPrimeU.setText(String.valueOf(this.fondation.getDefautSigmaRupture()));
                this.nomFondInit = this.nomParDefaut;
                this.BSupprimer.setEnabled(false);
            }
        }
        evt.getModifiers();
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            String nom = (String)this.CBNom.getSelectedItem();
            double angle = Double.parseDouble(this.FieldAngle.getText());
            double Sigma = Double.parseDouble(this.FieldQPrimeU.getText());
            if (this.nomFondInit.compareTo(this.nomParDefaut) == 0) {
                Fondation f = new Fondation();
                f.setNom(nom);
                f.setAngleFrot(angle);
                f.setSigmaRupture(Sigma);
                this.parent.getProjet().addFondation(f);
                this.fondation = f;
            } else {
                this.recupDonnees(this.listeFinalFond);
                if (!this.comparDonnees(this.listeInitFond, this.listeFinalFond)) {
                    this.parent.getLePDC().miseAJourSaisie();
                    this.parent.autoriserResultats();
                    this.parent.setProjetSauv(false);
                    if (this.lesFondations.containsKey(nom)) {
                        this.parent.getProjet().getFondation(nom).setAngleFrot(angle);
                        this.parent.getProjet().getFondation(nom).setSigmaRupture(Sigma);
                        this.fondation = (Fondation)this.lesFondations.get(nom);
                    } else {
                        Fondation f1 = this.parent.getProjet().getFondation(this.nomFondInit);
                        f1.setNom(nom);
                        f1.setAngleFrot(angle);
                        f1.setSigmaRupture(Sigma);
                        this.parent.getProjet().getLesFondations().remove(this.nomFondInit);
                        this.parent.getProjet().addFondation(f1);
                        this.fondation = f1;
                    }
                }
            }
            this.OK = true;
            this.parent.MiseAJourBilanDonnees();
            this.setVisible(false);
            this.dispose();
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.FieldQPrimeU.setText("");
        this.FieldAngle.setText("");
        this.setVisible(false);
        this.dispose();
    }

    private void BExporterActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            int result = -12;
            this.BValiderActionPerformed(evt);
            JFileChooser Ouvrir = new JFileChooser(this.directory);
            ExampleFileFilter filtre = new ExampleFileFilter();
            filtre.addExtension("fnd");
            filtre.setDescription("fichiers de sauvegarde de fondation");
            Ouvrir.setFileFilter(filtre);
            Ouvrir.setDialogTitle("Sauver");
            String nomFichier = String.valueOf((String)this.CBNom.getSelectedItem()) + ".fnd";
            Ouvrir.setSelectedFile(new File(nomFichier));
            int choix = Ouvrir.showSaveDialog(this);
            if (choix == 0 && !nomFichier.equals("")) {
                File exportfile;
                nomFichier = Ouvrir.getSelectedFile().getName();
                if (!nomFichier.endsWith(".fnd")) {
                    nomFichier = String.valueOf(nomFichier) + ".fnd";
                }
                if ((exportfile = new File(String.valueOf(Ouvrir.getSelectedFile().getParent()) + "\\" + nomFichier)).exists()) {
                    result = JOptionPane.showConfirmDialog(null, "Voulez vous remplacer le fichier existant?");
                }
                if (result != 1) {
                    try {
                        XMLEncoder e = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(String.valueOf(Ouvrir.getSelectedFile().getParent()) + "\\" + nomFichier)));
                        e.writeObject(this.parent.getProjet().getFondation((String)this.CBNom.getSelectedItem()));
                        e.close();
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    private void BImporterActionPerformed(ActionEvent evt) {
        JFileChooser Ouvrir = new JFileChooser(this.directory);
        ExampleFileFilter filtre = new ExampleFileFilter();
        filtre.addExtension("fnd");
        filtre.setDescription("Fichier de sauvegarde d'une fondation");
        Ouvrir.setFileFilter(filtre);
        Ouvrir.setDialogTitle("Ouvrir");
        int choix = Ouvrir.showOpenDialog(this);
        if (choix == 0) {
            String nom = Ouvrir.getSelectedFile().getName();
            String dir = Ouvrir.getSelectedFile().getParent();
            try {
                XMLDecoder d = new XMLDecoder(new BufferedInputStream(new FileInputStream(String.valueOf(dir) + "/" + nom)));
                Fondation f = (Fondation)d.readObject();
                TreeMap lesFonds = this.parent.getProjet().getLesFondations();
                Vector<Object> v = new Vector(lesFonds.keySet());
                int i = 0;
                while (i < v.size() && !((String)v.elementAt(i)).equals(f.getNom())) {
                    ++i;
                }
                if (i < v.size()) {
                    int effacer = JOptionPane.showConfirmDialog(this, "Voulez-vous \u00e9craser la fondation " + v.elementAt(i), "Fondation d\u00e9j\u00e0 existante", 2, 2);
                    if (effacer == 0) {
                        this.parent.getProjet().getLesFondations().remove((String)v.elementAt(i));
                        this.parent.getProjet().addFondation(f);
                        this.FieldAngle.setText(String.valueOf(f.getAngleFrot()));
                        this.FieldQPrimeU.setText(String.valueOf(f.getSigmaRupture()));
                        this.setComboBox();
                    }
                } else {
                    v = new Vector(lesFonds.values());
                    i = 0;
                    while (i < v.size() && !((Fondation)v.elementAt(i)).equals(f)) {
                        ++i;
                    }
                    if (i < v.size()) {
                        JOptionPane.showMessageDialog(this, "Ces valeurs existent d\u00e9j\u00e0 dans la fondation " + ((Fondation)v.elementAt(i)).getNom() + " , aucune fondation ne sera import\u00e9e", "Fondation d\u00e9j\u00e0 existante", 0);
                    } else {
                        this.parent.getProjet().addFondation(f);
                        this.FieldAngle.setText(String.valueOf(f.getAngleFrot()));
                        this.FieldQPrimeU.setText(String.valueOf(f.getSigmaRupture()));
                        this.setComboBox();
                        this.CBNom.setSelectedItem(f.getNom());
                    }
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Le fichier indiqu\u00e9 est incorrect", "Erreur d'ouverture de fichier", 0);
            }
        }
    }

    void BSupprimer_actionPerformed(ActionEvent e) {
        if (this.isUseCDC((Fondation)this.parent.getProjet().getLesFondations().get(this.nomFondInit))) {
            JOptionPane.showMessageDialog(this, "<html>Cette fondation est utilis\u00e9e dans au moins un cas de charge.<P>Pas de suppression possible.</P></html> ", "Erreur", 0);
        } else {
            int choixSup = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment supprimer la fondation " + this.nomFondInit + " ?", "Suppression", 0);
            if (choixSup == 0) {
                this.parent.getProjet().getLesFondations().remove(this.nomFondInit);
                this.FieldQPrimeU.setText("");
                this.FieldAngle.setText("");
                this.setVisible(false);
                this.dispose();
                this.parent.MiseAJourBilanDonnees();
            }
        }
    }

    private boolean isUseCDC(Fondation fondation) {
        Vector listePDC = this.parent.getProjet().getlesPlansDeCoupes();
        for (PlanDeCoupe pdcCourant : listePDC) {
            if (pdcCourant.getLesCDC().isEmpty()) continue;
            TreeMap listeTrieCDC = pdcCourant.getLesCDC();
            Vector listeCDC = new Vector(listeTrieCDC.values());
            for (CasDeCharge cdcCourant : listeCDC) {
                if (cdcCourant.getLaFondation().getNom().compareTo(fondation.getNom()) != 0) continue;
                return true;
            }
        }
        return false;
    }

    public String getNomFondationEnCours() {
        return (String)this.CBNom.getSelectedItem();
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setDonnees(Fondation fond) {
        this.fondation = fond;
        this.setComboBox();
        if (!this.fondation.getNom().equals("")) {
            this.CBNom.setSelectedItem(this.fondation.getNom());
        } else {
            this.CBNom.setSelectedItem(this.nomParDefaut);
        }
        this.FieldAngle.setText(String.valueOf(this.fondation.getAngleFrot()));
        this.FieldQPrimeU.setText(String.valueOf(this.fondation.getSigmaRupture()));
        if (this.parent.getProjet().getFondation((String)this.CBNom.getSelectedItem()) != null) {
            this.fondation = this.parent.getProjet().getFondation((String)this.CBNom.getSelectedItem());
        }
    }

    private void setComboBox() {
        TreeMap lesFondations = this.parent.getProjet().getLesFondations();
        int nb = lesFondations.size();
        String[] lesNoms = new String[nb + 1];
        Vector v = new Vector(lesFondations.keySet());
        Collections.sort(v, new MonComparateurDeChaines());
        int i = 0;
        while (i < nb) {
            lesNoms[i] = (String)v.elementAt(i);
            ++i;
        }
        while (lesFondations.containsKey("Fondation" + (nb + 1))) {
            ++nb;
        }
        lesNoms[lesFondations.size()] = this.nomParDefaut = "Fondation" + (nb + 1);
        this.CBNom.setModel(new DefaultComboBoxModel<String>(lesNoms));
    }

    private boolean champsBons() {
        double d;
        boolean bon = true;
        if (bon) {
            try {
                d = Double.parseDouble(this.FieldQPrimeU.getText());
                if (d < this.fondation.getMinSigmaRupture() || d > this.fondation.getMaxSigmaRupture()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La contrainte de rupture du sol doit \u00eatre comprise entre " + this.fondation.getMinSigmaRupture() + " MPa et " + this.fondation.getMaxSigmaRupture() + " MPa.", "Erreur", 0);
                    this.FieldQPrimeU.requestFocusInWindow();
                    this.FieldQPrimeU.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de contrainte de rupture du sol.", "Erreur", 0);
                bon = false;
                this.FieldQPrimeU.requestFocusInWindow();
                this.FieldQPrimeU.selectAll();
            }
        }
        if (bon) {
            try {
                d = Double.parseDouble(this.FieldAngle.getText());
                if (d < this.fondation.getMinAngleFrot() || d > this.fondation.getMaxAngleFrot()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'angle de frottement sol-fondation doit \u00eatre compris entre " + this.fondation.getMinAngleFrot() + " degr\u00e9s et " + this.fondation.getMaxAngleFrot() + " degr\u00e9s.", "Erreur", 0);
                    this.FieldAngle.requestFocusInWindow();
                    this.FieldAngle.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'angle de frottement sol-fondation.", "Erreur", 0);
                bon = false;
                this.FieldAngle.requestFocusInWindow();
                this.FieldAngle.selectAll();
            }
        }
        if (bon) {
            String NomFond = (String)this.CBNom.getSelectedItem();
            if (NomFond.equals("") || NomFond.indexOf(";") != -1) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir un nom de fondation (sans ;).", "Erreur", 0);
                bon = false;
                this.CBNom.requestFocusInWindow();
                this.CBNom.setSelectedItem(NomFond);
            }
            if (this.nomFondInit.compareTo(NomFond) != 0 && this.parent.getProjet().getLesFondations().containsKey(NomFond)) {
                JOptionPane.showMessageDialog(this, "Une fondation existe d\u00e9j\u00e0 \u00e0 ce nom. Veuillez d\u00e9finir une autre d\u00e9nomination.", "Erreur", 0);
                bon = false;
                this.CBNom.requestFocusInWindow();
                this.CBNom.setSelectedItem(NomFond);
            }
        }
        return bon;
    }

    public void setVisible(boolean b) {
        if (b) {
            this.OK = false;
            this.panelValeurs.getRootPane().setDefaultButton(this.BValider);
            this.FieldQPrimeU.requestFocus();
            this.FieldQPrimeU.selectAll();
            this.recupDonnees(this.listeInitFond);
            this.nomFondInit = this.CBNom.getSelectedItem().toString();
            this.lesFondations = this.parent.getProjet().getLesFondations();
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    public boolean isOK() {
        return this.OK;
    }

    private void recupDonnees(Vector listeDonnees) {
        listeDonnees.removeAllElements();
        listeDonnees.addElement(this.CBNom.getSelectedItem().toString());
        listeDonnees.addElement(new Double(this.FieldQPrimeU.getText()));
        listeDonnees.addElement(new Double(this.FieldAngle.getText()));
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

    public Fondation getFondation() {
        return this.fondation;
    }

    void jLabel1_mouseClicked(MouseEvent e) {
        JOptionPane.showMessageDialog(this, "La contrainte de rupture \u00e0 saisir d\u00e9pend \nde l'option de calcul de stabilit\u00e9 externe (cf. Manuel utilisateur)", "Avertissement", 2);
    }

    void jLabel1_mouseEntered(MouseEvent e) {
        this.setCursor(new Cursor(12));
    }

    void jLabel1_mouseExited(MouseEvent e) {
        this.setCursor(new Cursor(0));
    }
}

