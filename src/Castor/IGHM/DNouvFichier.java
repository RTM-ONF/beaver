/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Projet;
import Castor.CastorMain;
import Castor.GestionAffichage.GestionDate;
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
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class DNouvFichier
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    CastorMain parent;
    public static final int VALIDER = 1;
    public static final int ANNULER = 0;
    private int choixSortieFenetre;
    private Hashtable champsDuDepart = new Hashtable();
    private boolean modeVisuProp = false;
    private JTextField FieldMoa;
    private JLabel jLabelMoe;
    private JLabel jLabelNom;
    private JScrollPane ScrollPane;
    private JLabel jLabelMoa;
    private JLabel jLabelDate;
    private JTextField FieldNom;
    private JPanel Panel;
    private JTextArea TAreaDesc;
    private JTextField FieldMoe;
    private JPanel PanelRef;
    private JButton BAnnuler;
    private JTextField FieldDate;
    private JTextField FieldIntitule;
    private JButton BValider;
    private JLabel jLabelDescription;
    private JLabel jLabelIntitule;

    public DNouvFichier(CastorMain parent, boolean modal) {
        super((Frame)parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.Panel.getRootPane().setDefaultButton(this.BValider);
        this.FieldNom.selectAll();
        this.parent = parent;
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.PanelRef = new JPanel();
        this.setTitle("Propri\u00e9t\u00e9s du projet");
        this.jLabelNom = new JLabel();
        this.FieldNom = new JTextField();
        this.jLabelNom.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelNom.setText("Nom du projet");
        this.FieldNom.setText("Nouveau Projet");
        this.FieldNom.setMinimumSize(new Dimension(150, 21));
        this.FieldNom.setPreferredSize(new Dimension(150, 21));
        this.FieldNom.setSelectionEnd(0);
        this.jLabelDate = new JLabel();
        this.FieldDate = new JTextField();
        this.jLabelDate.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelDate.setText("Date");
        this.FieldDate.setMinimumSize(new Dimension(150, 21));
        this.FieldDate.setPreferredSize(new Dimension(150, 21));
        this.FieldDate.setSelectionEnd(14);
        this.jLabelMoa = new JLabel();
        this.FieldMoa = new JTextField();
        this.FieldMoa.setMinimumSize(new Dimension(150, 21));
        this.FieldMoa.setPreferredSize(new Dimension(150, 21));
        this.FieldMoa.setRequestFocusEnabled(true);
        this.jLabelMoa.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelMoa.setText("Ma\u00eetre d'Ouvrage");
        this.jLabelMoe = new JLabel();
        this.FieldMoe = new JTextField();
        this.FieldMoe.setMinimumSize(new Dimension(150, 21));
        this.FieldMoe.setPreferredSize(new Dimension(150, 21));
        this.jLabelMoe.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelMoe.setText("Ma\u00eetre d'Oeuvre");
        this.jLabelIntitule = new JLabel();
        this.FieldIntitule = new JTextField();
        this.FieldIntitule.setMinimumSize(new Dimension(150, 21));
        this.FieldIntitule.setPreferredSize(new Dimension(150, 21));
        this.jLabelIntitule.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelIntitule.setText("Intitul\u00e9");
        this.jLabelDescription = new JLabel();
        this.ScrollPane = new JScrollPane();
        this.TAreaDesc = new JTextArea();
        this.jLabelDescription.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelDescription.setText("Descriptif");
        this.ScrollPane.setViewportView(this.TAreaDesc);
        this.BValider = new JButton();
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DNouvFichier.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler = new JButton();
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DNouvFichier.this.BAnnulerActionPerformed(evt);
            }
        });
        this.getContentPane().setLayout(new GridBagLayout());
        this.Panel.setLayout(new GridBagLayout());
        this.PanelRef.setLayout(new GridBagLayout());
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DNouvFichier.this.closeDialog(evt);
            }
        });
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.Panel.setMaximumSize(new Dimension(323, 493));
        this.Panel.setMinimumSize(new Dimension(323, 493));
        this.Panel.setPreferredSize(new Dimension(323, 493));
        this.PanelRef.setBorder(new EtchedBorder(Color.white, Color.black));
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(345, 502));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.Panel.add((Component)this.jLabelMoe, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.Panel.add((Component)this.PanelRef, new GridBagConstraints(0, 0, 4, 1, 0.0, 0.0, 10, 0, new Insets(-50, 0, 20, 0), 92, 97));
        this.Panel.add((Component)this.ScrollPane, new GridBagConstraints(0, 6, 3, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 10, 0), 266, 122));
        this.Panel.add((Component)this.jLabelMoa, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.Panel.add((Component)this.FieldMoa, new GridBagConstraints(1, 1, 2, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.FieldMoe, new GridBagConstraints(1, 2, 2, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.FieldIntitule, new GridBagConstraints(1, 3, 2, 2, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.BValider, new GridBagConstraints(1, 7, 1, 1, 0.0, 0.0, 16, 0, new Insets(0, -17, 0, 18), 0, 0));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(2, 7, 1, 1, 0.0, 0.0, 16, 0, new Insets(0, -16, 0, 75), 0, 0));
        this.Panel.add((Component)this.jLabelDescription, new GridBagConstraints(1, 5, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, -11, 0, 11), 0, 0));
        this.Panel.add((Component)this.jLabelIntitule, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(2, 9, 4, 1), 0, 0));
        this.PanelRef.add((Component)this.jLabelNom, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 5), 0, 0));
        this.PanelRef.add((Component)this.jLabelDate, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 5), 0, 0));
        this.PanelRef.add((Component)this.FieldDate, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelRef.add((Component)this.FieldNom, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(0, 0, 3, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 11, 0));
        this.pack();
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

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            Hashtable h = new Hashtable();
            if (!this.modeVisuProp) {
                Projet projet = new Projet(this.FieldNom.getText());
                h.put("Nom", this.FieldNom.getText());
                h.put("Ma\u00eetre ouvrage", this.FieldMoa.getText());
                h.put("Ma\u00eetre d'oeuvre", this.FieldMoe.getText());
                h.put("Intitul\u00e9", this.FieldIntitule.getText());
                h.put("Description", this.TAreaDesc.getText());
                h.put("DateCreation", GestionDate.affDate());
                h.put("DateSaisie", GestionDate.affDate());
                h.put("Coupes", new Vector());
                h.put("Sols", new TreeMap());
                h.put("Fondations", new TreeMap());
                h.put("CoupesComparees", new TreeMap());
                h.put("CoupesOptimisees", new TreeMap());
                projet.setValues(h);
                this.parent.setProjet(projet);
                this.parent.majMenusOuvre();
            } else if (!this.comparDonnees(this.champsDuDepart, this.getValues())) {
                h = this.getValues();
                h.put("Coupes", this.parent.getProjet().getlesPlansDeCoupes());
                h.put("Sols", this.parent.getProjet().getLesMateriauxDeRemblai());
                h.put("Fondations", this.parent.getProjet().getLesFondations());
                h.put("CoupesComparees", this.parent.getProjet().getLesCoupesComparees());
                h.put("CoupesOptimisees", this.parent.getProjet().getLesCoupesOptimisees());
                this.parent.getProjet().setValues(h);
            }
            this.choixSortieFenetre = 1;
            this.setVisible(false);
        } else {
            this.setVisible(true);
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.choixSortieFenetre = 0;
        this.FieldNom.selectAll();
        this.setVisible(false);
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
        this.setVisible(false);
        this.dispose();
    }

    public void initChampsCreation() {
        this.FieldNom.setText("Nouveau projet");
        this.FieldDate.setText(GestionDate.affDate());
        this.FieldMoe.setText("");
        this.FieldMoa.setText("");
        this.FieldIntitule.setText("");
        this.TAreaDesc.setText("");
    }

    public void initChampsProprietes(Hashtable h) {
        this.FieldNom.setText((String)h.get("Nom"));
        this.FieldMoe.setText((String)h.get("Ma\u00eetre d'oeuvre"));
        this.FieldMoa.setText((String)h.get("Ma\u00eetre ouvrage"));
        this.FieldDate.setText((String)h.get("DateCreation"));
        this.FieldIntitule.setText((String)h.get("Intitul\u00e9"));
        this.TAreaDesc.setText((String)h.get("Description"));
        this.champsDuDepart = this.getValues();
    }

    public Hashtable getValues() {
        Hashtable<String, String> h = new Hashtable<String, String>();
        h.put("Nom", this.FieldNom.getText());
        h.put("Ma\u00eetre ouvrage", this.FieldMoa.getText());
        h.put("Ma\u00eetre d'oeuvre", this.FieldMoe.getText());
        h.put("Intitul\u00e9", this.FieldIntitule.getText());
        h.put("Description", this.TAreaDesc.getText());
        h.put("DateCreation", this.FieldDate.getText());
        return h;
    }

    private boolean comparDonnees(Hashtable listeInit, Hashtable listeFinal) {
        if (listeInit.size() != listeFinal.size()) {
            return false;
        }
        int i = 0;
        while (i < listeInit.size()) {
            if (!listeInit.get("Nom").equals(listeFinal.get("Nom"))) {
                return false;
            }
            if (!listeInit.get("Ma\u00eetre ouvrage").equals(listeFinal.get("Ma\u00eetre ouvrage"))) {
                return false;
            }
            if (!listeInit.get("Ma\u00eetre d'oeuvre").equals(listeFinal.get("Ma\u00eetre d'oeuvre"))) {
                return false;
            }
            if (!listeInit.get("Intitul\u00e9").equals(listeFinal.get("Intitul\u00e9"))) {
                return false;
            }
            if (!listeInit.get("Description").equals(listeFinal.get("Description"))) {
                return false;
            }
            if (!listeInit.get("DateCreation").equals(listeFinal.get("DateCreation"))) {
                return false;
            }
            ++i;
        }
        return true;
    }

    public int getChoixSortieFenetre() {
        return this.choixSortieFenetre;
    }

    public void setVisible(boolean b) {
        if (b) {
            this.Panel.getRootPane().setDefaultButton(this.BValider);
            this.FieldNom.requestFocus();
            this.FieldNom.selectAll();
            this.FieldDate.setEditable(false);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    private boolean champsBons() {
        boolean bon;
        block5: {
            bon = true;
            try {
                if (this.FieldNom.getText().length() > 15) {
                    JOptionPane.showMessageDialog(this, "Le nom du projet ne peut contenir plus de 15 caract\u00e8res.", "Erreur", 0);
                    this.FieldNom.requestFocusInWindow();
                    this.FieldNom.selectAll();
                    bon = false;
                }
                if (this.FieldNom.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez entrer un nom de projet.", "Erreur", 0);
                    this.FieldNom.requestFocusInWindow();
                    this.FieldNom.selectAll();
                    bon = false;
                }
            }
            catch (Exception e) {
                if (this.FieldNom.getText().length() > 15) {
                    JOptionPane.showMessageDialog(this, "Erreur de logueur de nom", "erreur", 0);
                }
                if (!this.FieldNom.getText().equals("")) break block5;
                JOptionPane.showMessageDialog(this, "Erreur de cr\u00e9ation de projet", "erreur", 0);
            }
        }
        return bon;
    }

    public boolean isModeVisuProp() {
        return this.modeVisuProp;
    }

    public void setModeVisuProp(boolean modeVisuProp) {
        this.modeVisuProp = modeVisuProp;
    }
}

