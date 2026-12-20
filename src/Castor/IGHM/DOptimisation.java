/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.Donnee;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import java.awt.Color;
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
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.EtchedBorder;

public class DOptimisation
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private static int NBOPTIMISATION = 5;
    private int structure = 0;
    private Donnee donnee1 = new Donnee("erreur");
    private Donnee donnee2 = new Donnee("erreur");
    private boolean OK = false;
    private CastorMain parent;
    private Vector lesCoupes = new Vector();
    private JLabel jLabelMax2;
    private JLabel jLabelMin1;
    private JComboBox CBParam1;
    private JTextField FieldMax1;
    private JTextField FieldMin1;
    private JComboBox CBParam2;
    private JLabel jLabelParam2;
    private JTextField FieldMin2;
    private JLabel jLabelParam1;
    private JButton BCalculer;
    private JPanel Panel;
    private JTextField FieldMax2;
    private JButton BAnnuler;
    private JLabel jLabelMin2;
    private JLabel jLabelMax1;
    private JLabel jLabelUniteParam1Min;
    private JLabel jLabelUniteParam2Min;
    private JLabel jLabelUniteParam1Max;
    private JLabel jLabelUniteParam2Max;

    public DOptimisation(Frame parent, boolean modal) {
        super(parent, modal);
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = (CastorMain)parent;
    }

    public DOptimisation(Frame parent, boolean modal, int struct) {
        this(parent, modal);
        this.structure = struct;
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.jLabelParam1 = new JLabel();
        this.jLabelParam2 = new JLabel();
        this.CBParam1 = new JComboBox();
        this.CBParam2 = new JComboBox();
        this.jLabelMin1 = new JLabel();
        this.jLabelMax1 = new JLabel();
        this.FieldMin1 = new JTextField();
        this.FieldMax1 = new JTextField();
        this.jLabelMin2 = new JLabel();
        this.jLabelMax2 = new JLabel();
        this.FieldMin2 = new JTextField();
        this.FieldMax2 = new JTextField();
        this.jLabelUniteParam1Min = new JLabel();
        this.jLabelUniteParam2Min = new JLabel();
        this.jLabelUniteParam1Max = new JLabel();
        this.jLabelUniteParam2Max = new JLabel();
        this.BCalculer = new JButton();
        this.BAnnuler = new JButton();
        this.getContentPane().setLayout(new GridBagLayout());
        this.Panel.setLayout(new GridBagLayout());
        this.setTitle("Choix des param\u00e8tres d'optimisation");
        this.jLabelParam1.setText("Param\u00e8tre 1");
        this.jLabelParam2.setText("Param\u00e8tre 2");
        this.jLabelMin1.setText("Min");
        this.jLabelMax1.setText("Max");
        this.jLabelMin2.setText("Min");
        this.jLabelMax2.setText("Max");
        this.jLabelUniteParam2Min.setHorizontalAlignment(0);
        this.jLabelUniteParam2Min.setHorizontalTextPosition(0);
        this.jLabelUniteParam1Min.setText("");
        this.jLabelUniteParam2Min.setText("");
        this.jLabelUniteParam1Max.setText("");
        this.jLabelUniteParam2Max.setText("");
        this.BCalculer.setText("Calculer");
        this.BCalculer.setMnemonic('C');
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.setMnemonic('A');
        this.CBParam1.setMaximumSize(new Dimension(170, 21));
        this.CBParam1.setMinimumSize(new Dimension(170, 21));
        this.CBParam1.setPreferredSize(new Dimension(170, 21));
        this.CBParam1.setMaximumRowCount(8);
        this.CBParam2.setMinimumSize(new Dimension(170, 21));
        this.CBParam2.setPreferredSize(new Dimension(170, 21));
        this.FieldMin1.setMaximumSize(new Dimension(50, 21));
        this.FieldMin1.setMinimumSize(new Dimension(50, 21));
        this.FieldMin1.setPreferredSize(new Dimension(50, 21));
        this.FieldMin1.setHorizontalAlignment(0);
        this.FieldMax1.setMaximumSize(new Dimension(50, 21));
        this.FieldMax1.setMinimumSize(new Dimension(50, 21));
        this.FieldMax1.setPreferredSize(new Dimension(50, 21));
        this.FieldMax1.setHorizontalAlignment(0);
        this.FieldMin2.setMaximumSize(new Dimension(50, 21));
        this.FieldMin2.setMinimumSize(new Dimension(50, 21));
        this.FieldMin2.setPreferredSize(new Dimension(50, 21));
        this.FieldMin2.setHorizontalAlignment(0);
        this.FieldMax2.setMaximumSize(new Dimension(50, 21));
        this.FieldMax2.setMinimumSize(new Dimension(50, 21));
        this.FieldMax2.setPreferredSize(new Dimension(50, 21));
        this.FieldMax2.setHorizontalAlignment(0);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(651, 300));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.Panel.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.Panel.setMaximumSize(new Dimension(500, 150));
        this.Panel.setMinimumSize(new Dimension(500, 150));
        this.Panel.setPreferredSize(new Dimension(500, 150));
        this.CBParam1.setFont(new Font("MS Sans Serif", 1, 11));
        this.CBParam2.setFont(new Font("MS Sans Serif", 1, 11));
        this.CBParam2.setMaximumSize(new Dimension(170, 21));
        this.BCalculer.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DOptimisation.this.closeDialog(evt);
            }
        });
        this.CBParam1.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptimisation.this.CBParam1ActionPerformed(evt);
            }
        });
        this.CBParam2.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DOptimisation.this.CBParam2ActionPerformed(evt);
            }
        });
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DOptimisation.this.BAnnulerActionPerformed(e);
            }
        });
        this.BCalculer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                DOptimisation.this.BCalculerActionPerformed(e);
            }
        });
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.jLabelUniteParam1Min.setHorizontalAlignment(0);
        this.jLabelUniteParam1Min.setHorizontalTextPosition(0);
        this.Panel.add((Component)this.jLabelParam1, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 10), 0, 0));
        this.Panel.add((Component)this.jLabelParam2, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 10), 0, 0));
        this.Panel.add((Component)this.CBParam1, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 5), 0, 0));
        this.Panel.add((Component)this.CBParam2, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 5), 0, 0));
        this.Panel.add((Component)this.jLabelMin1, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.Panel.add((Component)this.jLabelMin2, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.Panel.add((Component)this.jLabelUniteParam2Max, new GridBagConstraints(8, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 10, 0));
        this.Panel.add((Component)this.jLabelUniteParam1Max, new GridBagConstraints(8, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 10, 0));
        this.Panel.add((Component)this.jLabelUniteParam2Min, new GridBagConstraints(4, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, -8, 0, 0), 15, 0));
        this.Panel.add((Component)this.jLabelUniteParam1Min, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, -8, 0, 0), 15, 0));
        this.Panel.add((Component)this.jLabelMax1, new GridBagConstraints(5, 0, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, 15, 0, 0), 0, 0));
        this.Panel.add((Component)this.jLabelMax2, new GridBagConstraints(5, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 15, 0, 0), 0, 0));
        this.Panel.add((Component)this.BCalculer, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(30, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(3, 2, 3, 1, 0.0, 0.0, 10, 0, new Insets(30, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.FieldMin1, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0, 15, 0, new Insets(0, 5, 0, 5), 0, 0));
        this.Panel.add((Component)this.FieldMin2, new GridBagConstraints(3, 1, 1, 1, 0.0, 0.0, 15, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.Panel.add((Component)this.FieldMax1, new GridBagConstraints(7, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 5, 0, 5), 6, 0));
        this.Panel.add((Component)this.FieldMax2, new GridBagConstraints(6, 1, 2, 1, 0.0, 0.0, 13, 0, new Insets(0, 5, 0, 5), 6, 0));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.pack();
        this.FieldMin1.setEditable(false);
        this.FieldMax1.setEditable(false);
        this.FieldMin2.setEditable(false);
        this.FieldMax2.setEditable(false);
        this.BCalculer.setEnabled(false);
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
            this.parent.affichageAide("OptSE");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    void BAnnulerActionPerformed(ActionEvent e) {
        this.OK = false;
        this.setVisible(false);
        this.dispose();
    }

    void BCalculerActionPerformed(ActionEvent e) {
        block11: {
            block15: {
                block12: {
                    if (!this.champsBons()) break block11;
                    JOptionPane.showMessageDialog(this, "<html>Les calculs d'optimisation peuvent prendre du temps.<P>Veuillez patienter.</P></html>", "Information", 1);
                    this.lesCoupes = new Vector();
                    if (!this.CBParam2.getSelectedItem().equals("Aucun") && !this.CBParam1.getSelectedItem().equals("Aucun")) break block12;
                    int index = 0;
                    double min = 0.0;
                    double max = 0.0;
                    if (this.CBParam2.getSelectedItem().equals("Aucun")) {
                        index = DOptimisation.recupIndexParam(this.CBParam1.getSelectedItem().toString());
                        min = new Double(this.FieldMin1.getText());
                        max = new Double(this.FieldMax1.getText());
                    } else {
                        index = DOptimisation.recupIndexParam(this.CBParam2.getSelectedItem().toString());
                        min = new Double(this.FieldMin2.getText());
                        max = new Double(this.FieldMax2.getText());
                    }
                    int i = 0;
                    while (i < NBOPTIMISATION) {
                        block14: {
                            block13: {
                                int n = this.parent.getLePDC().getTypeStructure();
                                this.parent.getLePDC();
                                if (n == 0) break block13;
                                int n2 = this.parent.getLePDC().getTypeStructure();
                                this.parent.getLePDC();
                                if (n2 != 1) break block14;
                            }
                            CoupeAutostablePoids planDeCoupe = new CoupeAutostablePoids();
                            ((PlanDeCoupe)planDeCoupe).setValues(this.parent.getLePDC().getValues());
                            this.monoOptimisation(i, index, min, max, planDeCoupe);
                            this.lesCoupes.add(i, planDeCoupe);
                        }
                        ++i;
                    }
                    break block15;
                }
                double min1 = new Double(this.FieldMin1.getText());
                double max1 = new Double(this.FieldMax1.getText());
                int index1 = DOptimisation.recupIndexParam(this.CBParam1.getSelectedItem().toString());
                double min2 = new Double(this.FieldMin2.getText());
                double max2 = new Double(this.FieldMax2.getText());
                int index2 = DOptimisation.recupIndexParam(this.CBParam2.getSelectedItem().toString());
                int i = 0;
                while (i < NBOPTIMISATION) {
                    block17: {
                        block16: {
                            int n = this.parent.getLePDC().getTypeStructure();
                            this.parent.getLePDC();
                            if (n == 0) break block16;
                            int n3 = this.parent.getLePDC().getTypeStructure();
                            this.parent.getLePDC();
                            if (n3 != 1) break block17;
                        }
                        CoupeAutostablePoids planDeCoupe = new CoupeAutostablePoids();
                        ((PlanDeCoupe)planDeCoupe).setValues(this.parent.getLePDC().getValues());
                        this.monoOptimisation(i, index1, min1, max1, planDeCoupe);
                        int j = 0;
                        while (j < NBOPTIMISATION) {
                            CoupeAutostablePoids laCoupe2 = new CoupeAutostablePoids();
                            ((PlanDeCoupe)laCoupe2).setValues(((PlanDeCoupe)planDeCoupe).getValues());
                            this.monoOptimisation(j, index2, min2, max2, laCoupe2);
                            this.lesCoupes.add(laCoupe2);
                            ++j;
                        }
                    }
                    ++i;
                }
            }
            this.setCursor(new Cursor(0));
            this.OK = true;
            this.parent.setProjetSauv(false);
            this.setVisible(false);
        }
    }

    private void monoOptimisation(int i, int index, double min, double max, PlanDeCoupe planDeCoupe) {
        double delta = (max - min) / (double)(NBOPTIMISATION - 1);
        if (planDeCoupe.getTypeStructure() == 0 || planDeCoupe.getTypeStructure() == 1) {
            switch (index) {
                case 1: {
                    planDeCoupe.setHautTotale(min + (double)i * delta);
                    break;
                }
                case 2: {
                    planDeCoupe.setEpaisVoile(min + (double)i * delta);
                    break;
                }
                case 3: {
                    planDeCoupe.setLongTalon(min + (double)i * delta);
                    break;
                }
                case 4: {
                    planDeCoupe.setEpaisSemelle(min + (double)i * delta);
                    break;
                }
                case 5: {
                    planDeCoupe.setFruitAmont(min + (double)i * delta);
                    break;
                }
                case 6: {
                    planDeCoupe.setFruitAval(min + (double)i * delta);
                    break;
                }
                case 7: {
                    planDeCoupe.setLongBavolet(min + (double)i * delta);
                    break;
                }
                case 8: {
                    planDeCoupe.setEpaisBeche(min + (double)i * delta);
                    break;
                }
                case 9: {
                    planDeCoupe.setHautBeche(min + (double)i * delta);
                    break;
                }
                case 10: {
                    planDeCoupe.setLongCuvette(min + (double)i * delta);
                    break;
                }
                case 11: {
                    planDeCoupe.setEpaisCuvette(min + (double)i * delta);
                }
            }
        }
    }

    private void CBParam1ActionPerformed(ActionEvent evt) {
        if (this.CBParam1.getSelectedIndex() != 0) {
            String donnee = "erreur";
            donnee = DOptimisation.recupParam((String)this.CBParam1.getSelectedItem());
            if (donnee.equals("FruitAmont") || donnee.equals("FruitAval") || donnee.equals("")) {
                this.jLabelUniteParam1Min.setText("m/m");
                this.jLabelUniteParam1Max.setText("m/m");
            } else {
                this.jLabelUniteParam1Min.setText("m");
                this.jLabelUniteParam1Max.setText("m");
            }
            this.FieldMin1.setEditable(true);
            this.FieldMax1.setEditable(true);
            this.donnee1 = new Donnee(donnee);
            int n = this.parent.getLePDC().getTypeStructure();
            this.parent.getLePDC();
            if (n == 0 && donnee.equals("EpaisseurSemelle")) {
                this.donnee1.setMin(0.1);
            }
            this.FieldMin1.setText(Double.toString(this.donnee1.getMin()));
            this.FieldMax1.setText(Double.toString(this.donnee1.getMax()));
        } else {
            this.jLabelUniteParam1Min.setText("");
            this.jLabelUniteParam1Max.setText("");
            this.FieldMin1.setEditable(false);
            this.FieldMax1.setEditable(false);
            this.FieldMin1.setText("");
            this.FieldMax1.setText("");
        }
        this.Panel.getRootPane().setDefaultButton(this.BCalculer);
        if (this.CBParam1.getSelectedIndex() == 0 && this.CBParam2.getSelectedIndex() == 0 || this.CBParam1.getSelectedItem().equals(this.CBParam2.getSelectedItem())) {
            this.BCalculer.setEnabled(false);
        } else {
            this.BCalculer.setEnabled(true);
        }
    }

    private void CBParam2ActionPerformed(ActionEvent evt) {
        if (this.CBParam2.getSelectedIndex() != 0) {
            String donnee = "erreur";
            donnee = DOptimisation.recupParam((String)this.CBParam2.getSelectedItem());
            if (donnee.equals("FruitAmont") || donnee.equals("FruitAval") || donnee.equals("")) {
                this.jLabelUniteParam2Min.setText("");
                this.jLabelUniteParam2Max.setText("");
            } else {
                this.jLabelUniteParam2Min.setText("m");
                this.jLabelUniteParam2Max.setText("m");
            }
            this.FieldMin2.setEditable(true);
            this.FieldMax2.setEditable(true);
            this.donnee2 = new Donnee(donnee);
            this.FieldMin2.setText(Double.toString(this.donnee2.getMin()));
            this.FieldMax2.setText(Double.toString(this.donnee2.getMax()));
        } else {
            this.jLabelUniteParam2Min.setText("");
            this.jLabelUniteParam2Max.setText("");
            this.FieldMin2.setEditable(false);
            this.FieldMax2.setEditable(false);
            this.FieldMin2.setText("");
            this.FieldMax2.setText("");
        }
        this.Panel.getRootPane().setDefaultButton(this.BCalculer);
        if (this.CBParam1.getSelectedIndex() == 0 && this.CBParam2.getSelectedIndex() == 0 || this.CBParam1.getSelectedItem().equals(this.CBParam2.getSelectedItem())) {
            this.BCalculer.setEnabled(false);
        } else {
            this.BCalculer.setEnabled(true);
        }
    }

    private static String recupParam(String choix) {
        String donnee = "";
        if (choix.equals("Hauteur totale (H)")) {
            donnee = "Hauteur";
        }
        if (choix.equals("Largeur au Sommet (BSUP)")) {
            donnee = "EpaisseurSommet";
        }
        if (choix.equals("Longueur Talon (BTAL)")) {
            donnee = "LongueurTalon";
        }
        if (choix.equals("Epaisseur Semelle (E)")) {
            donnee = "EpaisseurSemelle";
        }
        if (choix.equals("Fruit Amont (FRAM)")) {
            donnee = "FruitAmont";
        }
        if (choix.equals("Fruit Aval (FRAV)")) {
            donnee = "FruitAval";
        }
        if (choix.equals("Longueur bavolet (BAV)")) {
            donnee = "LongueurBavolet";
        }
        if (choix.equals("Epaisseur b\u00e8che (EB)")) {
            donnee = "EpaisseurBeche";
        }
        if (choix.equals("Hauteur b\u00e8che (HB)")) {
            donnee = "HauteurBeche";
        }
        if (choix.equals("Longueur cuvette (LC)")) {
            donnee = "LongueurCuvette";
        }
        if (choix.equals("Epaisseur Cuvette (EC)")) {
            donnee = "EpaisseurCuvette";
        }
        return donnee;
    }

    private static int recupIndexParam(String choix) {
        int donnee = 0;
        if (choix.equals("Hauteur totale (H)")) {
            donnee = 1;
        }
        if (choix.equals("Largeur au Sommet (BSUP)")) {
            donnee = 2;
        }
        if (choix.equals("Longueur Talon (BTAL)")) {
            donnee = 3;
        }
        if (choix.equals("Epaisseur Semelle (E)")) {
            donnee = 4;
        }
        if (choix.equals("Fruit Amont (FRAM)")) {
            donnee = 5;
        }
        if (choix.equals("Fruit Aval (FRAV)")) {
            donnee = 6;
        }
        if (choix.equals("Longueur bavolet (BAV)")) {
            donnee = 7;
        }
        if (choix.equals("Epaisseur b\u00e8che (EB)")) {
            donnee = 8;
        }
        if (choix.equals("Hauteur b\u00e8che (HB)")) {
            donnee = 9;
        }
        if (choix.equals("Longueur cuvette (LC)")) {
            donnee = 10;
        }
        if (choix.equals("Epaisseur Cuvette (EC)")) {
            donnee = 11;
        }
        return donnee;
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    private boolean champsBons() {
        boolean bon = true;
        if (this.CBParam1.getSelectedIndex() == 0 && this.CBParam2.getSelectedIndex() == 0) {
            bon = false;
            JOptionPane.showMessageDialog(this, "Choisir au moins un param\u00e8tre \u00e0 optimiser.", "Erreur", 0);
        }
        if (this.CBParam1.getSelectedIndex() != 0) {
            double d;
            try {
                d = Double.parseDouble(this.FieldMin1.getText());
                if (d < this.donnee1.getMin()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La valeur du param\u00e8tre '" + this.donnee1.getNom() + "' doit \u00eatre sup\u00e9rieure \u00e0 " + this.donnee1.getMin(), "Erreur", 0);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur du minimum de " + this.donnee1.getNom(), "erreur", 0);
                bon = false;
            }
            try {
                d = Double.parseDouble(this.FieldMax1.getText());
                if (d > this.donnee1.getMax()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La valeur du param\u00e8tre '" + this.donnee1.getNom() + "' doit \u00eatre inf\u00e9rieure \u00e0 " + this.donnee1.getMax(), "Erreur", 0);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur du maximum de " + this.donnee1.getNom(), "erreur", 0);
                bon = false;
            }
        }
        if (this.CBParam2.getSelectedIndex() != 0) {
            try {
                double d = Double.parseDouble(this.FieldMin2.getText());
                if (d < this.donnee2.getMin()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La valeur du param\u00e8tre '" + this.donnee2.getNom() + "' doit \u00eatre sup\u00e9rieure \u00e0 " + this.donnee2.getMin(), "Erreur", 0);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur du minimum de " + this.donnee2.getNom(), "erreur", 0);
                bon = false;
            }
            try {
                double d = Double.parseDouble(this.FieldMax2.getText());
                if (d > this.donnee2.getMax()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La valeur du param\u00e8tre '" + this.donnee2.getNom() + "' doit \u00eatre inf\u00e9rieure \u00e0 " + this.donnee2.getMax(), "Erreur", 0);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur du maximum de " + this.donnee2.getNom(), "erreur", 0);
                bon = false;
            }
        }
        if (this.CBParam1.getSelectedIndex() != 0) {
            try {
                double minp1 = Double.parseDouble(this.FieldMin1.getText());
                double maxp1 = Double.parseDouble(this.FieldMax1.getText());
                if (maxp1 < minp1) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La valeur du param\u00e8tre '" + this.donnee1.getNom() + "' doit \u00eatre sup\u00e9rieure \u00e0 ", "Erreur", 0);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur des valeurs de " + this.donnee1.getNom(), "erreur", 0);
                bon = false;
            }
        }
        if (this.CBParam2.getSelectedIndex() != 0) {
            try {
                double minp2 = Double.parseDouble(this.FieldMin2.getText());
                double maxp2 = Double.parseDouble(this.FieldMax2.getText());
                if (maxp2 < minp2) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La valeur du param\u00e8tre '" + this.donnee2.getNom() + "' doit \u00eatre sup\u00e9rieure \u00e0 ", "Erreur", 0);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur des valeurs de " + this.donnee2.getNom(), "erreur", 0);
                bon = false;
            }
        }
        return bon;
    }

    private void creerCombos() {
        Vector<String> comboText = new Vector<String>();
        comboText.add("Aucun");
        comboText.add("Hauteur totale (H)");
        comboText.add("Largeur au Sommet (BSUP)");
        comboText.add("Longueur Talon (BTAL)");
        comboText.add("Epaisseur Semelle (E)");
        switch (this.structure) {
            case 0: {
                comboText.add("Longueur bavolet (BAV)");
                if (this.parent.getLePDC().getEpaisBeche() != 0.0 && this.parent.getLePDC().getHautBeche() != 0.0) {
                    comboText.add("Epaisseur b\u00e8che (EB)");
                    comboText.add("Hauteur b\u00e8che (HB)");
                }
                if (this.parent.getLePDC().getLongCuvette() == 0.0 || this.parent.getLePDC().getEpaisCuvette() == 0.0) break;
                comboText.add("Longueur cuvette (LC)");
                comboText.add("Epaisseur Cuvette (EC)");
                break;
            }
            case 1: {
                comboText.add("Fruit Amont (FRAM)");
                comboText.add("Fruit Aval (FRAV)");
                comboText.add("Longueur bavolet (BAV)");
                if (this.parent.getLePDC().getEpaisBeche() != 0.0 && this.parent.getLePDC().getHautBeche() != 0.0) {
                    comboText.add("Epaisseur b\u00e8che (EB)");
                    comboText.add("Hauteur b\u00e8che (HB)");
                }
                if (this.parent.getLePDC().getLongCuvette() == 0.0 || this.parent.getLePDC().getEpaisCuvette() == 0.0) break;
                comboText.add("Longueur cuvette (LC)");
                comboText.add("Epaisseur Cuvette (EC)");
                break;
            }
        }
        this.CBParam1.setModel(new DefaultComboBoxModel(comboText));
        this.CBParam1.setSelectedIndex(0);
        this.CBParam2.setModel(new DefaultComboBoxModel(comboText));
        this.CBParam2.setSelectedIndex(0);
    }

    public void setStructure(int i) {
        this.structure = i;
        this.creerCombos();
    }

    public void setVisible(boolean b) {
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    public int getStructure() {
        return this.structure;
    }

    public boolean isOK() {
        return this.OK;
    }

    public Vector getLesCoupes() {
        return this.lesCoupes;
    }

    public String getParam1() {
        return (String)this.CBParam1.getSelectedItem();
    }

    public String getParam2() {
        return (String)this.CBParam2.getSelectedItem();
    }

    public String getMinParam1() {
        return this.FieldMin1.getText();
    }

    public String getMinParam2() {
        return this.FieldMin2.getText();
    }

    public String getMaxParam1() {
        return this.FieldMax1.getText();
    }

    public String getMaxParam2() {
        return this.FieldMax2.getText();
    }

    public static int getNbOptimisations() {
        return NBOPTIMISATION;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        }
        catch (Exception exception) {
            // empty catch block
        }
        new DOptimisation((Frame)new JFrame(), true).show();
    }

    public void setLesCoupes(Vector lesCoup) {
        this.lesCoupes = lesCoup;
    }
}

