/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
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
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class DPlanCoupe
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private CastorMain parent;
    private PlanDeCoupe planDeCoupe;
    public static final int NOUVEAU = 0;
    public static final int MODIFIER = 1;
    public static final int SUPPRIMER = 2;
    private int action = 0;
    private boolean OK;
    public int codestruct = 0;
    private String nomAvant = "";
    private JLabel jLabelPlanDeCoupe;
    private ButtonGroup buttonGroupCoupe;
    private JTextField FieldNom;
    private JButton BAnnuler;
    private JRadioButton RBAuto;
    private JButton BValider;
    private JRadioButton RBPoids;
    private JLabel jLabelNom;

    public DPlanCoupe(CastorMain parent, boolean modal) {
        super((Frame)parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.FieldNom.selectAll();
        this.parent = parent;
    }

    private void jbInit() {
        this.buttonGroupCoupe = new ButtonGroup();
        this.jLabelNom = new JLabel();
        this.FieldNom = new JTextField();
        this.jLabelPlanDeCoupe = new JLabel();
        this.RBPoids = new JRadioButton();
        this.RBAuto = new JRadioButton();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.getContentPane().setLayout(new GridBagLayout());
        this.setTitle("Plan de coupe > Nouveau");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DPlanCoupe.this.closeDialog(evt);
            }
        });
        this.jLabelNom.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelNom.setText("Nom");
        this.FieldNom.setMaximumSize(new Dimension(150, 21));
        this.FieldNom.setMinimumSize(new Dimension(150, 21));
        this.FieldNom.setPreferredSize(new Dimension(150, 21));
        this.FieldNom.setText("Nouveau Plan de coupe");
        this.jLabelPlanDeCoupe.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelPlanDeCoupe.setText("Plan de Coupe");
        this.RBPoids.setText("Poids");
        this.RBPoids.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPlanCoupe.this.RBPoidsActionPerformed(evt);
            }
        });
        this.buttonGroupCoupe.add(this.RBPoids);
        this.RBAuto.setText("Autostable");
        this.RBAuto.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPlanCoupe.this.RBAutoActionPerformed(evt);
            }
        });
        this.buttonGroupCoupe.add(this.RBAuto);
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPlanCoupe.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPlanCoupe.this.BAnnulerActionPerformed(evt);
            }
        });
        this.getContentPane().add((Component)this.BValider, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.BAnnuler, new GridBagConstraints(1, 4, 2, 1, 0.0, 0.0, 13, 0, new Insets(0, 0, 0, 10), 0, 0));
        this.getContentPane().add((Component)this.RBAuto, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.RBPoids, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.getContentPane().add((Component)this.FieldNom, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.jLabelPlanDeCoupe, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, -83, 20, 0), 0, 0));
        this.getContentPane().add((Component)this.jLabelNom, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 5, 0, 0), 0, 0));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(293, 186));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.buttonGroupCoupe.add(this.RBPoids);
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
            this.parent.affichageAide("PlansDeCoupe");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void RBAutoActionPerformed(ActionEvent evt) {
        this.codestruct = 0;
    }

    private void RBPoidsActionPerformed(ActionEvent evt) {
        this.codestruct = 1;
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.OK = false;
        this.setVisible(false);
        this.dispose();
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        this.OK = true;
        switch (this.action) {
            case 0: {
                if (this.existePasNomPDC(this.FieldNom.getText())) {
                    this.validation();
                    this.setVisible(false);
                    this.dispose();
                    break;
                }
                if (this.FieldNom.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez saisir un nom de coupe.", "Erreur", 0);
                    break;
                }
                JOptionPane.showMessageDialog(this, "<html>Ce nom existe d\u00e9j\u00e0.<p>Veuillez en saisir un autre.</p></html>", "Erreur", 0);
                break;
            }
            case 1: {
                if (this.FieldNom.getText().equals(this.nomAvant)) {
                    if (this.parent.getLePDC().getTypeStructure() != this.getStructure()) {
                        this.parent.modifierPDC(this.FieldNom.getText(), this.getStructure());
                        this.parent.getLePDC().miseAJourSaisie();
                        this.parent.autoriserResultats();
                    }
                    this.setVisible(false);
                    this.dispose();
                    break;
                }
                if (this.existePasNomPDC(this.FieldNom.getText())) {
                    if (this.parent.getLePDC().getTypeStructure() != this.getStructure()) {
                        this.parent.modifierPDC(this.FieldNom.getText(), this.getStructure());
                        this.parent.getLePDC().miseAJourSaisie();
                        this.parent.autoriserResultats();
                    } else {
                        this.parent.modifierPDC(this.FieldNom.getText(), this.getStructure());
                    }
                    this.setVisible(false);
                    this.dispose();
                    this.parent.setVisible(true);
                    break;
                }
                if (this.FieldNom.getText().equals("")) {
                    JOptionPane.showMessageDialog(this, "Veuillez saisir un nom de coupe.", "Erreur", 0);
                    break;
                }
                JOptionPane.showMessageDialog(this, "<html>Ce nom existe d\u00e9j\u00e0.<p>Veuillez en saisir un autre.</p></html>", "Erreur", 0);
                break;
            }
            case 2: {
                int choix = JOptionPane.showConfirmDialog(this, "Voulez - vous vraiment supprimer le plan de coupe '" + this.parent.getLePDC().getNom() + "' ?", "Suppression", 2);
                if (choix != 0) break;
                this.parent.supprimerPDC(this.parent.getSelectedPDC());
                this.setVisible(false);
                this.dispose();
            }
        }
        this.parent.MiseAJourBilanDonnees();
        this.parent.setProjetSauv(false);
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void choixCoupe(int codeAction) {
        this.action = codeAction;
        switch (this.action) {
            case 0: {
                this.setTitle("Plan de coupe > Nouveau");
                this.jLabelPlanDeCoupe.setText("Cr\u00e9ation d'un plan de coupe");
                this.FieldNom.setText("Nouveau Plan de coupe");
                this.FieldNom.selectAll();
                this.FieldNom.setEditable(true);
                this.RBAuto.setEnabled(true);
                this.RBPoids.setEnabled(true);
                this.RBAuto.setSelected(true);
                this.setStructure(0);
                break;
            }
            case 1: {
                this.setTitle("Plan de coupe > Modifier");
                this.jLabelPlanDeCoupe.setText("Modification d'un plan de coupe");
                this.FieldNom.setText(this.parent.getLePDC().getNom());
                this.FieldNom.selectAll();
                this.FieldNom.setEditable(true);
                this.RBAuto.setEnabled(true);
                this.RBPoids.setEnabled(true);
                this.setStructure(this.parent.getLePDC().getTypeStructure());
                break;
            }
            case 2: {
                this.FieldNom.setEditable(false);
                this.setTitle("Plan de coupe > Supprimer");
                this.jLabelPlanDeCoupe.setText("Suppression d'un plan de coupe");
                this.FieldNom.setText(this.parent.getLePDC().getNom());
                this.setStructure(this.parent.getLePDC().getTypeStructure());
                this.FieldNom.setEditable(false);
                this.RBAuto.setEnabled(false);
                this.RBPoids.setEnabled(false);
            }
        }
        this.nomAvant = this.FieldNom.getText();
    }

    private void validation() {
        String structure = "";
        switch (this.codestruct) {
            case 0: {
                structure = "Autostable";
                this.planDeCoupe = new CoupeAutostablePoids(this.FieldNom.getText());
                break;
            }
            case 1: {
                structure = "Poids";
                this.planDeCoupe = new CoupeAutostablePoids(this.FieldNom.getText());
                break;
            }
        }
        this.planDeCoupe.setTypeStructure(this.codestruct);
        this.planDeCoupe.setAffichageEnCours(0);
        this.parent.ajouterPDC(this.planDeCoupe);
        this.parent.getLePDC().miseAJourSaisie();
        this.parent.autoriserResultats();
        this.setVisible(false);
        this.dispose();
    }

    private boolean existePasNomPDC(String n) {
        if (n.equals("")) {
            return false;
        }
        return !this.parent.getProjet().verifieExistenceNomPDC(n);
    }

    public void setVisible(boolean b) {
        if (b) {
            this.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    public int getStructure() {
        if (this.RBAuto.isSelected()) {
            this.parent.getLePDC();
            return 0;
        }
        this.parent.getLePDC();
        return 1;
    }

    public void setStructure(int code) {
        switch (code) {
            case 0: {
                this.codestruct = 0;
                this.RBAuto.setSelected(true);
                break;
            }
            case 1: {
                this.codestruct = 1;
                this.RBPoids.setSelected(true);
            }
        }
    }

    public PlanDeCoupe getPlanDeCoupe() {
        return this.planDeCoupe;
    }

    public String getNom() {
        return this.planDeCoupe.getNom();
    }

    public boolean isOK() {
        return this.OK;
    }
}

