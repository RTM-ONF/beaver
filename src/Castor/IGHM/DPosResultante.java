/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.CastorMain;
import Castor.ES.FormatDonnee;
import Castor.IGHM.DOptionsSE;
import Castor.IGHM.DValidJustif;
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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class DPosResultante
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private CastorMain parent;
    private OptionsDeCalcul options;
    private PlanDeCoupe laCoupe;
    private double lBaseSemelle = 0.0;
    private JLabel jLabele;
    private JLabel jLabelTitrePosResultante;
    private JLabel jLabelPointVirgule;
    private JRadioButton RB100Pourcent;
    private JLabel jLabelX;
    private JRadioButton RBXPourcent;
    private JPanel Panel;
    private JTextField FieldSMaxSMin;
    private ButtonGroup BGPos;
    private JButton BAnnuler;
    private JRadioButton RB80Pourcent;
    private JLabel jLabelRapportMax;
    private JTextField FieldXInf;
    private JTextField FieldXSup;
    private JTextField FieldeInf;
    private JTextField FieldeSup;
    private JTextField FieldRatio;
    private JButton BValider;
    private JPanel PanelContrainte;
    private JLabel jLabelContrainte;
    private JRadioButton RB75Pourcent;
    private JLabel jLabelPourcentageSemelleComprime;
    private JLabel jLabelX75;
    private JLabel jLabelE75;
    private JLabel jLabelPourcent75;
    private JLabel jLabelX80;
    private JLabel jLabelE80;
    private JLabel jLabelPourcent80;
    private JLabel jLabelX100;
    private JLabel jLabelE100;
    private JLabel jLabelPourcent100;
    private DValidJustif DVJ;
    private DOptionsSE optionSE;

    public DPosResultante(Frame parent, DOptionsSE optionSE, boolean modal) {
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
        this.Panel = new JPanel();
        this.jLabelTitrePosResultante = new JLabel();
        this.BGPos = new ButtonGroup();
        this.RB75Pourcent = new JRadioButton();
        this.RB80Pourcent = new JRadioButton();
        this.RB100Pourcent = new JRadioButton();
        this.RBXPourcent = new JRadioButton();
        this.jLabelX75 = new JLabel();
        this.jLabelE75 = new JLabel();
        this.jLabelPourcent75 = new JLabel();
        this.jLabelX80 = new JLabel();
        this.jLabelE80 = new JLabel();
        this.jLabelPourcent80 = new JLabel();
        this.jLabelX100 = new JLabel();
        this.jLabelE100 = new JLabel();
        this.jLabelPourcent100 = new JLabel();
        this.PanelContrainte = new JPanel();
        this.jLabelContrainte = new JLabel();
        this.jLabelRapportMax = new JLabel();
        this.FieldSMaxSMin = new JTextField();
        this.BAnnuler = new JButton();
        this.BValider = new JButton();
        this.jLabelX = new JLabel();
        this.jLabelPointVirgule = new JLabel();
        this.jLabele = new JLabel();
        this.jLabelPourcentageSemelleComprime = new JLabel();
        this.FieldXInf = new JTextField();
        this.FieldXSup = new JTextField();
        this.FieldeInf = new JTextField();
        this.FieldeSup = new JTextField();
        this.FieldRatio = new JTextField();
        this.Panel.setLayout(new GridBagLayout());
        this.PanelContrainte.setLayout(new GridBagLayout());
        this.setTitle("Options de calcul de stabilit\u00e9 externe");
        this.jLabelTitrePosResultante.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelTitrePosResultante.setHorizontalAlignment(0);
        this.jLabelTitrePosResultante.setText("Position de la r\u00e9sultante");
        this.Panel.setMaximumSize(new Dimension(552, 379));
        this.Panel.setMinimumSize(new Dimension(552, 379));
        this.Panel.setPreferredSize(new Dimension(552, 379));
        this.PanelContrainte.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.PanelContrainte.setMaximumSize(new Dimension(310, 70));
        this.PanelContrainte.setMinimumSize(new Dimension(310, 70));
        this.PanelContrainte.setOpaque(false);
        this.PanelContrainte.setPreferredSize(new Dimension(310, 70));
        this.jLabelContrainte.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelContrainte.setHorizontalAlignment(0);
        this.jLabelContrainte.setText("Contrainte");
        this.jLabelRapportMax.setText("Maximum Admissible SigmaMax/SigmaMin");
        this.RB75Pourcent.setText("");
        this.jLabelX75.setText("B/4 < X < 3B/4;");
        this.jLabelE75.setText("-B/4< e < B/4");
        this.jLabelPourcent75.setText("75% semelle comprim\u00e9e");
        this.jLabelX80.setText("4B/15 < X < 11B/15;");
        this.jLabelE80.setText("-7B/30< e < 7B/30");
        this.jLabelPourcent80.setText("80% semelle comprim\u00e9e");
        this.RB100Pourcent.setText("");
        this.jLabelX100.setText("B/3 < X < 2B/3;");
        this.jLabelE100.setText("-B/6< e < B/6");
        this.jLabelPourcent100.setText("100% semelle comprim\u00e9e");
        this.jLabelX.setText("< X <");
        this.jLabelPointVirgule.setText(";");
        this.jLabele.setText("< e <");
        this.jLabelPourcentageSemelleComprime.setText(" % semelle comprim\u00e9e");
        this.FieldRatio.setMinimumSize(new Dimension(40, 21));
        this.FieldRatio.setPreferredSize(new Dimension(40, 21));
        this.FieldeSup.setMinimumSize(new Dimension(40, 21));
        this.FieldeSup.setPreferredSize(new Dimension(40, 21));
        this.FieldeInf.setMinimumSize(new Dimension(40, 21));
        this.FieldeInf.setPreferredSize(new Dimension(40, 21));
        this.FieldXSup.setMinimumSize(new Dimension(40, 21));
        this.FieldXSup.setPreferredSize(new Dimension(40, 21));
        this.FieldXInf.setMinimumSize(new Dimension(40, 21));
        this.FieldXInf.setPreferredSize(new Dimension(40, 21));
        this.FieldSMaxSMin.setMinimumSize(new Dimension(100, 21));
        this.FieldSMaxSMin.setPreferredSize(new Dimension(100, 21));
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setText("Annuler");
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Valider");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(552, 379));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DPosResultante.this.closeDialog(evt);
            }
        });
        this.RB80Pourcent.setText("");
        this.BGPos.add(this.RB75Pourcent);
        this.RB75Pourcent.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPosResultante.this.RB75PourcentActionPerformed(evt);
            }
        });
        this.BGPos.add(this.RB80Pourcent);
        this.RB80Pourcent.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPosResultante.this.RB80PourcentActionPerformed(evt);
            }
        });
        this.BGPos.add(this.RB100Pourcent);
        this.RB100Pourcent.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPosResultante.this.RB100PourcentActionPerformed(evt);
            }
        });
        this.BGPos.add(this.RBXPourcent);
        this.RBXPourcent.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPosResultante.this.RBXPourcentActionPerformed(evt);
            }
        });
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPosResultante.this.BAnnulerActionPerformed(evt);
            }
        });
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DPosResultante.this.BValiderActionPerformed(evt);
            }
        });
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.FieldRatio.addMouseListener(new MouseAdapter(){

            public void mouseClicked(MouseEvent e) {
                DPosResultante.this.FieldRadio_mouseClicked(e);
            }
        });
        this.FieldRatio.addKeyListener(new KeyAdapter(){

            public void keyTyped(KeyEvent e) {
                DPosResultante.this.FieldRatio_keyTyped(e);
            }

            public void keyReleased(KeyEvent e) {
                DPosResultante.this.FieldRatio_keyReleased(e);
            }
        });
        this.getContentPane().add((Component)this.Panel, "Center");
        this.Panel.add((Component)this.RBXPourcent, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), 0, 0));
        this.Panel.add((Component)this.jLabelX, new GridBagConstraints(2, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, -80, 20, 0), 0, 0));
        this.Panel.add((Component)this.jLabelPointVirgule, new GridBagConstraints(4, 4, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 6, 20, 0), 12, 0));
        this.Panel.add((Component)this.PanelContrainte, new GridBagConstraints(0, 5, 11, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 21, 0), 38, 5));
        this.Panel.add((Component)this.RB75Pourcent, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelX75, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelE75, new GridBagConstraints(5, 1, 9, 1, 0.0, 0.0, 17, 0, new Insets(0, 22, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelPourcent75, new GridBagConstraints(10, 1, 5, 1, 0.0, 0.0, 17, 0, new Insets(0, -30, 10, 0), 0, 0));
        this.Panel.add((Component)this.RB80Pourcent, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelX80, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelE80, new GridBagConstraints(5, 2, 9, 1, 0.0, 0.0, 17, 0, new Insets(0, 10, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelPourcent80, new GridBagConstraints(10, 2, 5, 1, 0.0, 0.0, 17, 0, new Insets(0, -30, 10, 0), 0, 0));
        this.Panel.add((Component)this.RB100Pourcent, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelX100, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelE100, new GridBagConstraints(5, 3, 7, 1, 0.0, 0.0, 17, 0, new Insets(0, 23, 10, 0), 0, 0));
        this.Panel.add((Component)this.FieldXSup, new GridBagConstraints(3, 4, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, -20, 20, 0), 0, 0));
        this.Panel.add((Component)this.FieldXInf, new GridBagConstraints(1, 4, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 20, 0), 0, 0));
        this.Panel.add((Component)this.FieldeSup, new GridBagConstraints(7, 4, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 20, 0), 0, 0));
        this.Panel.add((Component)this.FieldeInf, new GridBagConstraints(5, 4, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 20, 0), 0, 0));
        this.Panel.add((Component)this.jLabele, new GridBagConstraints(6, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), 0, 0));
        this.Panel.add((Component)this.jLabelTitrePosResultante, new GridBagConstraints(5, 0, 4, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 30, 0), 0, 0));
        this.Panel.add((Component)this.jLabelPourcent100, new GridBagConstraints(10, 3, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, -35, 10, 0), 0, 0));
        this.Panel.add((Component)this.jLabelPourcentageSemelleComprime, new GridBagConstraints(10, 4, 3, 1, 0.0, 0.0, 17, 0, new Insets(0, -20, 20, 0), 0, 0));
        this.Panel.add((Component)this.FieldRatio, new GridBagConstraints(9, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 20, 0), 0, 0));
        this.Panel.add((Component)this.BValider, new GridBagConstraints(5, 6, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, -22, 0, 22), 0, 0));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(8, 6, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, -11, 0, 12), 0, 0));
        this.PanelContrainte.add((Component)this.jLabelRapportMax, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelContrainte.add((Component)this.FieldSMaxSMin, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 10, 0, 0), 0, 0));
        this.PanelContrainte.add((Component)this.jLabelContrainte, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 13, 0, new Insets(2, 0, 18, 20), 9, 9));
        this.pack();
        this.FieldXInf.setEditable(false);
        this.FieldXSup.setEditable(false);
        this.FieldeInf.setEditable(false);
        this.FieldeSup.setEditable(false);
        this.FieldRatio.setEditable(false);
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
            this.parent.affichageAide("OptionsSE");
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.setVisible(false);
        this.dispose();
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        boolean okPartir = true;
        if (this.RB75Pourcent.isSelected()) {
            this.options.setChoixPosResultante(1);
            this.options.setRatioRequisSolComprimeFondation(75.0);
            this.options.setRapportMaxAdmissibleSigmaMaxMin(0.0);
        }
        if (this.RB80Pourcent.isSelected()) {
            this.options.setChoixPosResultante(2);
            this.options.setRatioRequisSolComprimeFondation(80.0);
            this.options.setRapportMaxAdmissibleSigmaMaxMin(0.0);
        }
        if (this.RB100Pourcent.isSelected()) {
            this.options.setChoixPosResultante(3);
            this.options.setRatioRequisSolComprimeFondation(100.0);
            this.options.setRapportMaxAdmissibleSigmaMaxMin(0.0);
        }
        if (this.RBXPourcent.isSelected()) {
            if (!this.FieldRatio.getText().equals("")) {
                this.options.setChoixPosResultante(4);
                this.options.setAbcisseEInf(new Double(this.FieldeInf.getText()));
                this.options.setAbcisseESup(new Double(this.FieldeSup.getText()));
                this.options.setAbcisseXInf(new Double(this.FieldXInf.getText()));
                this.options.setAbcisseXSup(new Double(this.FieldXSup.getText()));
                this.options.setRatioRequisSolComprimeFondation(new Double(this.FieldRatio.getText()));
                this.options.setRapportMaxAdmissibleSigmaMaxMin(0.0);
            } else {
                JOptionPane.showMessageDialog(this, "Le pourcentage est un nombre compris entre 0 et 100 (non compris).", "Erreur", 0);
                okPartir = false;
            }
        }
        if (this.options.getTypeCalculSE() == 201 && this.RB100Pourcent.isSelected()) {
            if (!this.FieldSMaxSMin.getText().equals("")) {
                this.options.setChoixPosResultante(3);
                this.options.setRatioRequisSolComprimeFondation(100.0);
                this.options.setRapportMaxAdmissibleSigmaMaxMin(new Double(this.FieldSMaxSMin.getText()));
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de contrainte maximale admissible.", "Erreur", 0);
                okPartir = false;
            }
        }
        if (okPartir) {
            this.setVisible(false);
            this.dispose();
        }
    }

    private void RB75PourcentActionPerformed(ActionEvent evt) {
        this.initialiserChamps(false);
        this.FieldSMaxSMin.setEditable(false);
        this.FieldSMaxSMin.setText("");
    }

    private void RB80PourcentActionPerformed(ActionEvent evt) {
        this.initialiserChamps(false);
        this.FieldSMaxSMin.setEditable(false);
        this.FieldSMaxSMin.setText("");
    }

    private void RB100PourcentActionPerformed(ActionEvent evt) {
        this.initialiserChamps(false);
        if (this.options.getTypeCalculSE() == 201) {
            this.FieldSMaxSMin.setEditable(true);
            this.FieldSMaxSMin.setText(String.valueOf(this.options.getRapportMaxAdmissibleSigmaMaxMin()));
        } else {
            this.FieldSMaxSMin.setEditable(false);
            this.FieldSMaxSMin.setText("");
        }
    }

    private void RBXPourcentActionPerformed(ActionEvent evt) {
        this.initialiserChamps(true);
        this.FieldSMaxSMin.setEditable(false);
        this.FieldSMaxSMin.setText("");
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    private void initialiserChamps(boolean b) {
        this.FieldRatio.setEditable(b);
        this.FieldXInf.setText("");
        this.FieldXSup.setText("");
        this.FieldeInf.setText("");
        this.FieldeSup.setText("");
        this.FieldRatio.setText("");
    }

    public void griserSMaxSMin(boolean b) {
        this.FieldSMaxSMin.setEditable(!b);
    }

    public void setVisible(boolean b) {
        if (b) {
            if (this.options.getChoixPosResultante() == 1) {
                this.initialiserChamps(false);
                this.RB75Pourcent.setSelected(true);
            }
            if (this.options.getChoixPosResultante() == 2) {
                this.initialiserChamps(false);
                this.RB80Pourcent.setSelected(true);
            }
            if (this.options.getChoixPosResultante() == 3) {
                this.initialiserChamps(false);
                this.RB100Pourcent.setSelected(true);
            }
            if (this.options.getChoixPosResultante() == 4) {
                this.initialiserChamps(true);
                this.FieldRatio.selectAll();
            }
            if (this.options.getTypeCalculSE() == 201 && this.options.getChoixPosResultante() == 3) {
                this.FieldSMaxSMin.setEditable(true);
                this.FieldSMaxSMin.setText(String.valueOf(this.options.getRapportMaxAdmissibleSigmaMaxMin()));
            } else {
                this.FieldSMaxSMin.setEditable(false);
                this.FieldSMaxSMin.setText("");
            }
            this.Panel.getRootPane().setDefaultButton(this.BValider);
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }

    public void setOptions(OptionsDeCalcul options) {
        this.options = options;
    }

    public OptionsDeCalcul getOptions() {
        return this.options;
    }

    private void initChamps(JTextField field, boolean grise) {
        field.setText("");
        field.setEditable(grise);
    }

    void FieldRadio_mouseClicked(MouseEvent e) {
        if (this.RBXPourcent.isSelected()) {
            this.initChamps(this.FieldXSup, false);
            this.initChamps(this.FieldXInf, false);
            this.initChamps(this.FieldeSup, false);
            this.initChamps(this.FieldeInf, false);
            this.initChamps(this.FieldRatio, true);
        }
    }

    void FieldRatio_keyTyped(KeyEvent e) {
        this.calculerChampsRatio();
    }

    void FieldRatio_keyReleased(KeyEvent e) {
        this.calculerChampsRatio();
    }

    public void calculerChampsRatio() {
        block5: {
            if (!this.FieldRatio.getText().equals("")) {
                try {
                    double valeurRatio = Double.parseDouble(this.FieldRatio.getText());
                    if (valeurRatio < 0.0 || valeurRatio >= 100.0) {
                        this.initialiserChamps(true);
                        JOptionPane.showMessageDialog(this, "Le pourcentage doit \u00eatre compris entre 0 et 100 (non compris).", "Erreur", 0);
                        break block5;
                    }
                    this.lBaseSemelle = this.parent.getLePDC().getLongBaseSemelle();
                    double XInf = this.options.calculerXInf(valeurRatio, this.lBaseSemelle);
                    double XSup = this.options.calculerXSup(valeurRatio, this.lBaseSemelle);
                    double eInf = XInf - this.lBaseSemelle / 2.0;
                    double eSup = XSup - this.lBaseSemelle / 2.0;
                    this.FieldeSup.setText(String.valueOf(FormatDonnee.FormatDouble(eSup)));
                    this.FieldeInf.setText(String.valueOf(FormatDonnee.FormatDouble(eInf)));
                    this.FieldXSup.setText(String.valueOf(FormatDonnee.FormatDouble(XSup)));
                    this.FieldXInf.setText(String.valueOf(FormatDonnee.FormatDouble(XInf)));
                }
                catch (NumberFormatException ex) {
                    this.FieldRatio.setText("");
                    JOptionPane.showMessageDialog(this, "Le pourcentage est un nombre compris entre 0 et 100.", "Erreur", 0);
                }
            } else {
                this.FieldeSup.setText("");
                this.FieldeInf.setText("");
                this.FieldXSup.setText("");
                this.FieldXInf.setText("");
            }
        }
    }
}

