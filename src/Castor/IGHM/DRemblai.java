/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import Castor.ES.ExampleFileFilter;
import Castor.IGHM.MonComparateurDeChaines;
import java.awt.Component;
import java.awt.DefaultKeyboardFocusManager;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.HeadlessException;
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
import java.util.Collections;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DRemblai
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    String directory;
    private CastorMain parent;
    private MRemblai materiauRemblai;
    private TreeMap lesMatRemblai = new TreeMap();
    private String nomParDefaut;
    private String nomInitial;
    private boolean quitteParValider = false;
    private Vector listeInitMat = new Vector();
    private Vector listeFinalMat = new Vector();
    private JPanel panelPrincipal;
    private JPanel panelValeurs;
    private JPanel panelBouton;
    private JLabel jlabelPhi;
    private JTextField fieldPhi;
    private JLabel jlabelUnitePhi;
    private JLabel jlabelDelta;
    private JTextField fieldDelta;
    private JLabel jlabelUniteDelta;
    private JLabel jlabelGamma;
    private JTextField fieldGamma;
    private JLabel jlabelUniteGamma;
    private JLabel jlabelGammaSat;
    private JTextField fieldGammaSat;
    private JLabel jlabelUniteGammaSat;
    private JLabel jlabelNomMRemblai;
    private JComboBox comboBoxNom;
    private JButton boutonExporter;
    private JButton boutonSupprimer;
    private JButton boutonValider;
    private JButton boutonImporter;
    private JButton boutonAnnuler;

    public DRemblai(JFrame parent, boolean modal, String dossier) {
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
        this.panelPrincipal = new JPanel();
        this.panelBouton = new JPanel();
        this.panelValeurs = new JPanel();
        this.jlabelPhi = new JLabel();
        this.jlabelDelta = new JLabel();
        this.jlabelGamma = new JLabel();
        this.jlabelGammaSat = new JLabel();
        this.fieldPhi = new JTextField();
        this.fieldDelta = new JTextField();
        this.fieldGamma = new JTextField();
        this.fieldGammaSat = new JTextField();
        this.jlabelUnitePhi = new JLabel();
        this.jlabelUniteDelta = new JLabel();
        this.jlabelUniteGamma = new JLabel();
        this.jlabelUniteGammaSat = new JLabel();
        this.jlabelNomMRemblai = new JLabel();
        this.comboBoxNom = new JComboBox();
        this.boutonExporter = new JButton();
        this.boutonSupprimer = new JButton();
        this.boutonValider = new JButton();
        this.boutonImporter = new JButton();
        this.boutonAnnuler = new JButton();
        this.getContentPane().setLayout(new GridBagLayout());
        this.setTitle("Mat\u00e9riau de remblai");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DRemblai.this.closeDialog(evt);
            }
        });
        this.panelPrincipal.setLayout(new GridBagLayout());
        this.panelValeurs.setLayout(new GridBagLayout());
        this.panelBouton.setLayout(new GridBagLayout());
        this.jlabelPhi.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelPhi.setText("Angle de frottement interne (phi)");
        this.jlabelDelta.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelDelta.setMaximumSize(new Dimension(183, 15));
        this.jlabelDelta.setText("Angle de frottement sol-parement (delta)");
        this.jlabelGamma.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelGamma.setText("Poids volumique humide (gamma)");
        this.jlabelGammaSat.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelGammaSat.setText("Poids volumique satur\u00e9 (gamma_satur\u00e9)");
        this.jlabelUnitePhi.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUnitePhi.setText("degr\u00e9s");
        this.jlabelUniteDelta.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUniteDelta.setText("degr\u00e9s");
        this.jlabelUniteGamma.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUniteGamma.setText("kN/m\u00b3");
        this.jlabelUniteGammaSat.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelUniteGammaSat.setText("kN/m\u00b3");
        this.jlabelNomMRemblai.setFont(new Font("MS Sans Serif", 1, 11));
        this.jlabelNomMRemblai.setText("D\u00e9nomination du mat\u00e9riau de remblai");
        this.comboBoxNom.setEditable(true);
        this.comboBoxNom.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DRemblai.this.CBNomActionPerformed(evt);
            }
        });
        this.fieldPhi.setMaximumSize(new Dimension(100, 21));
        this.fieldPhi.setMinimumSize(new Dimension(100, 21));
        this.fieldPhi.setPreferredSize(new Dimension(100, 21));
        this.fieldDelta.setMaximumSize(new Dimension(100, 21));
        this.fieldDelta.setMinimumSize(new Dimension(100, 21));
        this.fieldDelta.setPreferredSize(new Dimension(100, 21));
        this.fieldGamma.setMinimumSize(new Dimension(100, 21));
        this.fieldGamma.setPreferredSize(new Dimension(100, 21));
        this.fieldGammaSat.setMinimumSize(new Dimension(100, 21));
        this.fieldGammaSat.setPreferredSize(new Dimension(100, 21));
        this.panelValeurs.setMaximumSize(new Dimension(400, 100));
        this.panelValeurs.setMinimumSize(new Dimension(400, 100));
        this.panelValeurs.setPreferredSize(new Dimension(400, 100));
        this.panelBouton.setMaximumSize(new Dimension(400, 100));
        this.panelBouton.setMinimumSize(new Dimension(400, 100));
        this.panelBouton.setPreferredSize(new Dimension(400, 100));
        this.boutonExporter.setFont(new Font("MS Sans Serif", 1, 11));
        this.boutonExporter.setText("Exporter");
        this.boutonExporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DRemblai.this.BExporterActionPerformed(evt);
            }
        });
        this.boutonSupprimer.setFont(new Font("MS Sans Serif", 1, 11));
        this.boutonSupprimer.setText("Supprimer");
        this.boutonSupprimer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DRemblai.this.boutonSupprimer_actionPerformed(e);
            }
        });
        this.boutonValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.boutonValider.setText("Valider");
        this.boutonValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DRemblai.this.BValiderActionPerformed(evt);
            }
        });
        this.boutonImporter.setFont(new Font("MS Sans Serif", 1, 11));
        this.boutonImporter.setText("Importer");
        this.boutonImporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DRemblai.this.BImporterActionPerformed(evt);
            }
        });
        this.boutonAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.boutonAnnuler.setText("Annuler");
        this.boutonAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DRemblai.this.BAnnulerActionPerformed(evt);
            }
        });
        this.panelValeurs.add((Component)this.jlabelPhi, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelGamma, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelDelta, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 0, 5), 0, 0));
        this.panelValeurs.add((Component)this.fieldGammaSat, new GridBagConstraints(1, 4, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 20, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelGammaSat, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 20, 0), 0, 0));
        this.panelValeurs.add((Component)this.fieldGamma, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.fieldPhi, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.fieldDelta, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelUnitePhi, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelUniteDelta, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelUniteGamma, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelUniteGammaSat, new GridBagConstraints(2, 4, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 20, 0), 0, 0));
        this.panelValeurs.add((Component)this.comboBoxNom, new GridBagConstraints(1, 5, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 30, 0), 0, 0));
        this.panelValeurs.add((Component)this.jlabelNomMRemblai, new GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 25, 0), 0, 0));
        this.panelBouton.add((Component)this.boutonImporter, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 15, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.panelBouton.add((Component)this.boutonExporter, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.panelBouton.add((Component)this.boutonValider, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 11), 0, 0));
        this.panelBouton.add((Component)this.boutonAnnuler, new GridBagConstraints(3, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(10, -30, 1, -25), 0, 0));
        this.panelBouton.add((Component)this.boutonSupprimer, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 30, 0, 0), 0, 0));
        this.panelPrincipal.add((Component)this.panelBouton, new GridBagConstraints(0, 1, 1, 2, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 50, -38));
        this.panelPrincipal.add((Component)this.panelValeurs, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 50, 54));
        this.getContentPane().add((Component)this.panelPrincipal, new GridBagConstraints(0, 0, 0, 5, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 20, 40));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(562, 293));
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
            this.recupDonnees(this.listeInitMat);
            String nom = (String)this.comboBoxNom.getSelectedItem();
            double phi = Double.parseDouble(this.fieldPhi.getText());
            double Gamma = Double.parseDouble(this.fieldGamma.getText());
            double GammaSat = Double.parseDouble(this.fieldGammaSat.getText());
            double Delta = Double.parseDouble(this.fieldDelta.getText());
            if (this.nomInitial.compareTo(this.nomParDefaut) == 0) {
                MRemblai m = new MRemblai();
                m.setNom(nom);
                m.setDeltaSolParem(Delta);
                m.setGamma(Gamma);
                m.setGammaSat(GammaSat);
                m.setPhi(phi);
                this.parent.getProjet().addMateriauDeRemblai(m);
                this.materiauRemblai = m;
            } else if (!this.comparDonnees(this.listeInitMat, this.listeFinalMat)) {
                this.parent.getLePDC().miseAJourSaisie();
                this.parent.autoriserResultats();
                this.parent.setProjetSauv(false);
                if (this.lesMatRemblai.containsKey(nom)) {
                    this.parent.getProjet().getMateriauDeRemblai(nom).setDeltaSolParem(Delta);
                    this.parent.getProjet().getMateriauDeRemblai(nom).setGamma(Gamma);
                    this.parent.getProjet().getMateriauDeRemblai(nom).setGammaSat(GammaSat);
                    this.parent.getProjet().getMateriauDeRemblai(nom).setPhi(phi);
                    this.materiauRemblai = (MRemblai)this.lesMatRemblai.get(nom);
                } else {
                    MRemblai m = this.parent.getProjet().getMateriauDeRemblai(this.nomInitial);
                    m.setNom(nom);
                    m.setDeltaSolParem(Delta);
                    m.setGamma(Gamma);
                    m.setGammaSat(GammaSat);
                    m.setPhi(phi);
                    this.parent.getProjet().getLesMateriauxDeRemblai().remove(this.nomInitial);
                    this.parent.getProjet().addMateriauDeRemblai(m);
                    this.materiauRemblai = m;
                }
            }
            this.parent.MiseAJourBilanDonnees();
            this.quitteParValider = true;
            this.setVisible(false);
            this.dispose();
        }
    }

    private void CBNomActionPerformed(ActionEvent evt) {
        if (evt.getModifiers() == 16) {
            if (this.parent.getProjet().getMateriauDeRemblai((String)this.comboBoxNom.getSelectedItem()) != null) {
                this.materiauRemblai = this.parent.getProjet().getMateriauDeRemblai((String)this.comboBoxNom.getSelectedItem());
                this.fieldPhi.setText(String.valueOf(this.materiauRemblai.getPhi()));
                this.fieldGamma.setText(String.valueOf(this.materiauRemblai.getGamma()));
                this.fieldGammaSat.setText(String.valueOf(this.materiauRemblai.getGammaSat()));
                this.fieldDelta.setText(String.valueOf(this.materiauRemblai.getDeltaSolParem()));
                this.nomInitial = this.materiauRemblai.getNom();
                this.boutonSupprimer.setEnabled(true);
            } else {
                this.fieldPhi.setText(String.valueOf(this.materiauRemblai.getDefautPhi()));
                this.fieldGamma.setText(String.valueOf(this.materiauRemblai.getDefautGamma()));
                this.fieldGammaSat.setText(String.valueOf(this.materiauRemblai.getDefautGammaSat()));
                this.fieldDelta.setText(String.valueOf(this.materiauRemblai.getDefautDeltaSolParem()));
                this.nomInitial = this.nomParDefaut;
                this.boutonSupprimer.setEnabled(false);
            }
        }
        evt.getModifiers();
    }

    private void BExporterActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            this.BValiderActionPerformed(evt);
            JFileChooser Ouvrir = new JFileChooser(this.directory);
            ExampleFileFilter filtre = new ExampleFileFilter();
            filtre.addExtension("rmb");
            filtre.setDescription("fichiers de sauvegarde de materiau de remblai");
            Ouvrir.setFileFilter(filtre);
            Ouvrir.setDialogTitle("Sauver");
            String nomFichier = String.valueOf((String)this.comboBoxNom.getSelectedItem()) + ".rmb";
            int result = -12;
            Ouvrir.isFileSelectionEnabled();
            Ouvrir.setSelectedFile(new File(nomFichier));
            int choix = Ouvrir.showSaveDialog(this);
            if (choix == 0 && !nomFichier.equals("")) {
                File exportfile;
                nomFichier = Ouvrir.getSelectedFile().getName();
                if (!nomFichier.endsWith(".rmb")) {
                    nomFichier = String.valueOf(nomFichier) + ".rmb";
                }
                if ((exportfile = new File(String.valueOf(Ouvrir.getSelectedFile().getParent()) + "\\" + nomFichier)).exists()) {
                    result = JOptionPane.showConfirmDialog(null, "Voulez vous remplacer le fichier existant?");
                }
                if (result != 1) {
                    try {
                        XMLEncoder e = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(String.valueOf(Ouvrir.getSelectedFile().getParent()) + "\\" + nomFichier)));
                        e.writeObject(this.parent.getProjet().getMateriauDeRemblai((String)this.comboBoxNom.getSelectedItem()));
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
        filtre.addExtension("rmb");
        filtre.setDescription("Fichier de sauvegarde d'un remblai");
        Ouvrir.setFileFilter(filtre);
        Ouvrir.setDialogTitle("Ouvrir");
        int choix = Ouvrir.showOpenDialog(this);
        if (choix == 0) {
            String nom = Ouvrir.getSelectedFile().getName();
            String dir = Ouvrir.getSelectedFile().getParent();
            try {
                XMLDecoder d = new XMLDecoder(new BufferedInputStream(new FileInputStream(String.valueOf(dir) + "/" + nom)));
                MRemblai m = (MRemblai)d.readObject();
                TreeMap lesMats = this.parent.getProjet().getLesMateriauxDeRemblai();
                Vector<Object> v = new Vector(lesMats.keySet());
                int i = 0;
                while (i < v.size() && !((String)v.elementAt(i)).equals(m.getNom())) {
                    ++i;
                }
                if (i < v.size()) {
                    int effacer = JOptionPane.showConfirmDialog(this, "Voulez-vous \u00e9craser le mat\u00e9riau de remblai " + v.elementAt(i), "Mat\u00e9riau de remblai d\u00e9j\u00e0 existant", 2, 2);
                    if (effacer == 0) {
                        this.parent.getProjet().getLesMateriauxDeRemblai().remove((String)v.elementAt(i));
                        this.parent.getProjet().addMateriauDeRemblai(m);
                        this.fieldPhi.setText(String.valueOf(m.getPhi()));
                        this.fieldGamma.setText(String.valueOf(m.getGamma()));
                        this.fieldGammaSat.setText(String.valueOf(m.getGammaSat()));
                        this.fieldDelta.setText(String.valueOf(m.getDeltaSolParem()));
                        this.setComboBox();
                    }
                } else {
                    v = new Vector(lesMats.values());
                    i = 0;
                    while (i < v.size() && !((MRemblai)v.elementAt(i)).equals(m)) {
                        ++i;
                    }
                    if (i < v.size()) {
                        JOptionPane.showMessageDialog(this, "Ces valeurs existent d\u00e9j\u00e0 dans le mat\u00e9riau " + ((MRemblai)v.elementAt(i)).getNom() + " , aucun materiau ne sera import\u00e9", "Materiau de remblai d\u00e9j\u00e0 existant", 0);
                    } else {
                        this.parent.getProjet().addMateriauDeRemblai(m);
                        this.fieldPhi.setText(String.valueOf(m.getPhi()));
                        this.fieldGamma.setText(String.valueOf(m.getGamma()));
                        this.fieldGammaSat.setText(String.valueOf(m.getGammaSat()));
                        this.fieldDelta.setText(String.valueOf(m.getDeltaSolParem()));
                        this.setComboBox();
                        this.comboBoxNom.setSelectedItem(m.getNom());
                    }
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Le fichier indiqu\u00e9 est incorrect", "Erreur d'ouverture de fichier", 0);
            }
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.fieldGamma.setText("");
        this.fieldGammaSat.setText("");
        this.fieldDelta.setText("");
        this.fieldPhi.setText("");
        this.setVisible(false);
        this.dispose();
    }

    private void boutonSupprimer_actionPerformed(ActionEvent e) {
        if (this.isUseCDC((MRemblai)this.parent.getProjet().getLesMateriauxDeRemblai().get(this.nomInitial))) {
            JOptionPane.showMessageDialog(this, "<html>Ce mat\u00e9riau de remblai est utilis\u00e9 dans au moins un cas de charge.<P>Pas de suppression possible.</P></html> ", "Erreur", 0);
        } else {
            int choixSup = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment supprimer le mat\u00e9riau de remblai " + this.nomInitial + " ?", "Suppression", 0);
            if (choixSup == 0) {
                this.parent.getProjet().getLesMateriauxDeRemblai().remove(this.nomInitial);
                this.fieldPhi.setText("");
                this.fieldGamma.setText("");
                this.fieldGammaSat.setText("");
                this.fieldDelta.setText("");
                this.setVisible(false);
                this.dispose();
                this.parent.MiseAJourBilanDonnees();
            }
        }
    }

    private boolean isUseCDC(MRemblai materiauRemblai) {
        Vector listePDC = this.parent.getProjet().getlesPlansDeCoupes();
        for (PlanDeCoupe pdcCourant : listePDC) {
            if (pdcCourant.getLesCDC().isEmpty()) continue;
            TreeMap listeTrieCDC = pdcCourant.getLesCDC();
            Vector listeCDC = new Vector(listeTrieCDC.values());
            for (CasDeCharge cdcCourant : listeCDC) {
                if (cdcCourant.getLeSol().getNom().compareTo(materiauRemblai.getNom()) != 0 || cdcCourant.getSituation() == 3) continue;
                return true;
            }
        }
        return false;
    }

    public void setDonnees(MRemblai mat) {
        this.materiauRemblai = mat;
        this.setComboBox();
        if (!this.materiauRemblai.getNom().equals("")) {
            this.comboBoxNom.setSelectedItem(this.materiauRemblai.getNom());
        } else {
            this.comboBoxNom.setSelectedItem(this.nomParDefaut);
        }
        this.fieldPhi.setText(String.valueOf(this.materiauRemblai.getPhi()));
        this.fieldGamma.setText(String.valueOf(this.materiauRemblai.getGamma()));
        this.fieldGammaSat.setText(String.valueOf(this.materiauRemblai.getGammaSat()));
        this.fieldDelta.setText(String.valueOf(this.materiauRemblai.getDeltaSolParem()));
        if (this.parent.getProjet().getMateriauDeRemblai((String)this.comboBoxNom.getSelectedItem()) != null) {
            this.materiauRemblai = this.parent.getProjet().getMateriauDeRemblai((String)this.comboBoxNom.getSelectedItem());
        }
    }

    private void setComboBox() {
        TreeMap lesSols = this.parent.getProjet().getLesMateriauxDeRemblai();
        int nb = lesSols.size();
        String[] lesNoms = new String[nb + 1];
        Vector v = new Vector(lesSols.keySet());
        Collections.sort(v, new MonComparateurDeChaines());
        int i = 0;
        while (i < nb) {
            lesNoms[i] = (String)v.elementAt(i);
            ++i;
        }
        while (lesSols.containsKey("MRemblai" + (nb + 1))) {
            ++nb;
        }
        lesNoms[lesSols.size()] = this.nomParDefaut = "MRemblai" + (nb + 1);
        this.comboBoxNom.setModel(new DefaultComboBoxModel<String>(lesNoms));
    }

    private boolean champsBons() {
        boolean bon = true;
        if (bon) {
            try {
                double phi = Double.parseDouble(this.fieldPhi.getText());
                if (phi < this.materiauRemblai.getMinPhi() || phi > this.materiauRemblai.getMaxPhi()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'angle de frottement interne doit \u00eatre compris entre " + this.materiauRemblai.getMinPhi() + " degr\u00e9s et " + this.materiauRemblai.getMaxPhi() + " degr\u00e9s.", "Erreur", 0);
                    this.fieldPhi.requestFocusInWindow();
                    this.fieldPhi.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'angle de frottement interne (phi).", "Erreur", 0);
                bon = false;
                this.fieldPhi.requestFocusInWindow();
                this.fieldPhi.selectAll();
            }
        }
        if (bon) {
            try {
                double delta = Double.parseDouble(this.fieldDelta.getText());
                if (delta < this.materiauRemblai.getMinDeltaSolParem() || delta > this.materiauRemblai.getMaxDeltaSolParem()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'angle de frottement sol-parement doit \u00eatre compris entre " + this.materiauRemblai.getMinDeltaSolParem() + " degr\u00e9s et " + this.materiauRemblai.getMaxDeltaSolParem() + " degr\u00e9s.", "Erreur", 0);
                    this.fieldDelta.requestFocusInWindow();
                    this.fieldDelta.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'angle de frottement sol-parement (delta).", "Erreur", 0);
                bon = false;
                this.fieldDelta.requestFocusInWindow();
                this.fieldDelta.selectAll();
            }
        }
        if (bon) {
            try {
                double gamma = Double.parseDouble(this.fieldGamma.getText());
                if (gamma < this.materiauRemblai.getMinGamma() || gamma > this.materiauRemblai.getMaxGamma()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "Le poids volumique du sol doit \u00eatre compris entre " + this.materiauRemblai.getMinGamma() + " kN/m3 et " + this.materiauRemblai.getMaxGamma() + " kN/m3.", "Erreur", 0);
                    this.fieldGamma.requestFocusInWindow();
                    this.fieldGamma.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de poids volumique du sol (gamma).", "Erreur", 0);
                bon = false;
                this.fieldGamma.requestFocusInWindow();
                this.fieldGamma.selectAll();
            }
        }
        if (bon) {
            try {
                double gammaSat = Double.parseDouble(this.fieldGammaSat.getText());
                if (gammaSat < this.materiauRemblai.getMinGammaSat() || gammaSat > this.materiauRemblai.getMaxGammaSat()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "Le poids volumique du sol satur\u00e9 doit \u00eatre compris entre " + this.materiauRemblai.getMinGammaSat() + " kN/m3 et " + this.materiauRemblai.getMaxGammaSat() + " kN/m3.", "Erreur", 0);
                    this.fieldGammaSat.requestFocusInWindow();
                    this.fieldGammaSat.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de poids volumique du sol satur\u00e9 (gammaSat).", "Erreur", 0);
                bon = false;
                this.fieldGammaSat.requestFocusInWindow();
                this.fieldGammaSat.selectAll();
            }
        }
        if (bon) {
            String NomRemb = (String)this.comboBoxNom.getSelectedItem();
            if (NomRemb.equals("") || NomRemb.indexOf(";") != -1) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir un nom (sans ;)", "Erreur", 0);
                bon = false;
                this.comboBoxNom.requestFocusInWindow();
                this.comboBoxNom.setSelectedItem(NomRemb);
            }
            if (this.nomInitial.compareTo(NomRemb) != 0 && this.parent.getProjet().getLesFondations().containsKey(NomRemb)) {
                JOptionPane.showMessageDialog(this, "Un mat\u00e9riau de remblai existe d\u00e9j\u00e0 \u00e0 ce nom. Veuillez d\u00e9finir une autre d\u00e9nomination.", "Erreur", 0);
                bon = false;
                this.comboBoxNom.requestFocusInWindow();
                this.comboBoxNom.setSelectedItem(NomRemb);
            }
        }
        if (bon) {
            try {
                if (Double.parseDouble(this.fieldDelta.getText()) > Double.parseDouble(this.fieldPhi.getText())) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'angle de frottement sol-parement doit \u00eatre inf\u00e9rieur ou \u00e9gal \u00e0 l'angle de frottement interne du sol.", "Erreur", 0);
                }
            }
            catch (HeadlessException ex) {
                JOptionPane.showMessageDialog(this, "Erreur dans le rapport phi/delta", "Erreur", 0);
                bon = false;
            }
        }
        if (bon) {
            try {
                if (Double.parseDouble(this.fieldGamma.getText()) > Double.parseDouble(this.fieldGammaSat.getText())) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "Le poids volumique du sol satur\u00e9 doit \u00eatre sup\u00e9rieur ou \u00e9gal au poids volumique du sol humide.", "Erreur", 0);
                }
            }
            catch (HeadlessException ex) {
                JOptionPane.showMessageDialog(this, "Erreur dans le rapport gammaSat/gamma", "Erreur", 0);
                bon = false;
            }
        }
        return bon;
    }

    public String getNomMRemblaiEnCours() {
        return (String)this.comboBoxNom.getSelectedItem();
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setVisible(boolean b) {
        if (b) {
            this.quitteParValider = false;
            this.panelBouton.getRootPane().setDefaultButton(this.boutonValider);
            this.fieldPhi.requestFocus();
            this.fieldPhi.selectAll();
            this.lesMatRemblai = this.parent.getProjet().getLesMateriauxDeRemblai();
            this.nomInitial = this.comboBoxNom.getSelectedItem().toString();
            this.recupDonnees(this.listeInitMat);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    public boolean isQuitteParValider() {
        return this.quitteParValider;
    }

    private void recupDonnees(Vector listeDonnees) {
        listeDonnees.removeAllElements();
        listeDonnees.addElement(this.comboBoxNom.getSelectedItem().toString());
        listeDonnees.addElement(new Double(this.fieldDelta.getText()));
        listeDonnees.addElement(new Double(this.fieldGamma.getText()));
        listeDonnees.addElement(new Double(this.fieldGammaSat.getText()));
        listeDonnees.addElement(new Double(this.fieldPhi.getText()));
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

    public MRemblai getMateriauRemblai() {
        return this.materiauRemblai;
    }
}

