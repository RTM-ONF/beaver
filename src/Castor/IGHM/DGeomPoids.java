/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.CastorMain;
import Castor.ES.FormatDonnee;
import Castor.IGHM.FDessin;
import Castor.IGHM.KeyAdapter;
import Castor.IGHM.dessin;
import java.awt.Color;
import java.awt.Component;
import java.awt.DefaultKeyboardFocusManager;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.KeyEventDispatcher;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Hashtable;
import java.util.Vector;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;

public class DGeomPoids
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private CastorMain parent;
    private boolean OK = false;
    private boolean modeVisualisation = false;
    private JPanel PanelIndisp;
    private JTextField FieldBSUP;
    private JLabel jLabelImage;
    private JLabel jLabelBAV;
    private JLabel jLabelUniteEB;
    private JLabel jLabelFRAM;
    private JTextField FieldBAV;
    private ButtonGroup BGForme;
    private JButton BAnnuler;
    private JLabel jLabelHB;
    private JLabel jLabelLC;
    private JPanel PanelDessin;
    private JTextField FieldCoupe;
    private JLabel jLabelH;
    private JLabel jLabelFormAvSousCuvette;
    private JLabel jLabelFRAV;
    private JLabel jLabelUniteEC;
    private JLabel jLabelPlanDeCoupe;
    private JPanel PanelAutres;
    private JTextField FieldEB;
    private JLabel jLabelUniteH;
    private JLabel jLabelUniteHB;
    private JLabel jLabelReferences;
    private JLabel jLabelDonnees;
    private JLabel jLabelUniteBSUP;
    private JTextField FieldFRAM;
    private JLabel jLabelCroquis;
    private JTextField FieldHB;
    private JLabel jLabelUniteLC;
    private JPanel Panel;
    private JPanel PanelDonnees;
    private JLabel jLabelEC;
    private JTextField FieldEC;
    private JRadioButton RBTrap;
    private JLabel jLabelUniteBTAL;
    private JTextField FieldFRAV;
    private JPanel PanelReferences;
    private JTextField FieldStructure;
    private JTextField FieldH;
    private JLabel jLabelBSUP;
    private JPanel PanelForme;
    private JTextField FieldLC;
    private JRadioButton RBRect;
    private JButton BValider;
    private JButton BVisualiser;
    private JLabel jLabelUniteBAV;
    private JLabel jLabelStructure;
    private JLabel jLabelEB;
    private JLabel jLabelUniteE;
    private JLabel jLabelBTAL;
    private JLabel jLabelE;
    private JLabel jLabelUniteFRAM;
    private JLabel jLabelUniteFRAV;
    private JTextField FieldBTAL;
    private JTextField FieldE;
    private JLabel jLabelBSEM;
    private JLabel jLabelValeurBSEM;
    private CoupeAutostablePoids coupe;
    private Vector donneesInit;
    private Vector donneesFinal;

    public DGeomPoids(Frame parent, boolean modal) {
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
        this.BGForme = new ButtonGroup();
        this.PanelReferences = new JPanel();
        this.jLabelReferences = new JLabel();
        this.jLabelPlanDeCoupe = new JLabel();
        this.jLabelStructure = new JLabel();
        this.FieldStructure = new JTextField();
        this.FieldCoupe = new JTextField();
        this.PanelDessin = new JPanel();
        this.jLabelCroquis = new JLabel();
        this.jLabelImage = new JLabel();
        this.BVisualiser = new JButton();
        this.BValider = new JButton();
        this.BAnnuler = new JButton();
        this.PanelForme = new JPanel();
        this.jLabelFormAvSousCuvette = new JLabel();
        this.RBRect = new JRadioButton();
        this.RBTrap = new JRadioButton();
        this.PanelDonnees = new JPanel();
        this.jLabelDonnees = new JLabel();
        this.PanelIndisp = new JPanel();
        this.jLabelH = new JLabel();
        this.jLabelBSUP = new JLabel();
        this.jLabelFRAV = new JLabel();
        this.jLabelFRAM = new JLabel();
        this.FieldH = new JTextField();
        this.FieldBSUP = new JTextField();
        this.FieldFRAM = new JTextField();
        this.FieldFRAV = new JTextField();
        this.jLabelUniteE = new JLabel();
        this.jLabelUniteBTAL = new JLabel();
        this.jLabelUniteH = new JLabel();
        this.jLabelUniteBSUP = new JLabel();
        this.jLabelBTAL = new JLabel();
        this.FieldBTAL = new JTextField();
        this.jLabelUniteFRAM = new JLabel();
        this.jLabelE = new JLabel();
        this.FieldE = new JTextField();
        this.jLabelUniteFRAV = new JLabel();
        this.PanelAutres = new JPanel();
        this.jLabelBAV = new JLabel();
        this.jLabelEB = new JLabel();
        this.jLabelHB = new JLabel();
        this.FieldBAV = new JTextField();
        this.FieldEB = new JTextField();
        this.FieldHB = new JTextField();
        this.jLabelUniteBAV = new JLabel();
        this.jLabelUniteEB = new JLabel();
        this.jLabelUniteLC = new JLabel();
        this.jLabelLC = new JLabel();
        this.jLabelEC = new JLabel();
        this.FieldLC = new JTextField();
        this.jLabelUniteHB = new JLabel();
        this.FieldEC = new JTextField();
        this.jLabelUniteEC = new JLabel();
        this.jLabelBSEM = new JLabel();
        this.jLabelValeurBSEM = new JLabel();
        this.Panel = new JPanel();
        this.getContentPane().setLayout(new GridBagLayout());
        this.setTitle("Donn\u00e9es g\u00e9om\u00e9triques d'un barrage poids");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DGeomPoids.this.closeDialog(evt);
            }
        });
        this.PanelReferences.setLayout(new GridBagLayout());
        this.PanelReferences.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.jLabelReferences.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelReferences.setText("R\u00e9f\u00e9rences");
        this.Panel.setLayout(new GridBagLayout());
        this.jLabelPlanDeCoupe.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelPlanDeCoupe.setText("Plan de coupe");
        this.PanelIndisp.setMinimumSize(new Dimension(450, 400));
        this.PanelIndisp.setPreferredSize(new Dimension(450, 400));
        this.jLabelE.setText("E : Epaisseur semelle");
        this.jLabelE.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelBTAL.setText("BTAL : Longueur du talon");
        this.jLabelBTAL.setFont(new Font("MS Sans Serif", 0, 11));
        this.FieldCoupe.setMinimumSize(new Dimension(200, 21));
        this.FieldCoupe.setPreferredSize(new Dimension(200, 21));
        this.FieldCoupe.setName("Coupe");
        this.FieldH.setMaximumSize(new Dimension(70, 21));
        this.FieldH.setMinimumSize(new Dimension(70, 21));
        this.FieldH.setPreferredSize(new Dimension(70, 21));
        this.FieldH.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyReleased(KeyEvent e) {
                DGeomPoids.this.FieldH_keyReleased(e);
            }

            public void keyTyped(KeyEvent e) {
                DGeomPoids.this.FieldH_keyTyped(e);
            }
        });
        this.FieldH.setName("Hauteur");
        this.FieldBSUP.setMaximumSize(new Dimension(70, 21));
        this.FieldBSUP.setMinimumSize(new Dimension(70, 21));
        this.FieldBSUP.setPreferredSize(new Dimension(70, 21));
        this.FieldBSUP.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyReleased(KeyEvent e) {
                DGeomPoids.this.FieldBSUP_keyReleased(e);
            }

            public void keyTyped(KeyEvent e) {
                DGeomPoids.this.FieldBSUP_keyTyped(e);
            }
        });
        this.FieldBSUP.setName("BSUP");
        this.FieldFRAM.setMaximumSize(new Dimension(70, 21));
        this.FieldFRAM.setMinimumSize(new Dimension(70, 21));
        this.FieldFRAM.setPreferredSize(new Dimension(70, 21));
        this.FieldFRAM.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyReleased(KeyEvent e) {
                DGeomPoids.this.FieldFRAM_keyReleased(e);
            }

            public void keyTyped(KeyEvent e) {
                DGeomPoids.this.FieldFRAM_keyTyped(e);
            }
        });
        this.FieldFRAM.setName("FRAM");
        this.FieldFRAV.setMaximumSize(new Dimension(70, 21));
        this.FieldFRAV.setMinimumSize(new Dimension(70, 21));
        this.FieldFRAV.setPreferredSize(new Dimension(70, 21));
        this.FieldFRAV.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyReleased(KeyEvent e) {
                DGeomPoids.this.FieldFRAV_keyReleased(e);
            }

            public void keyTyped(KeyEvent e) {
                DGeomPoids.this.FieldFRAV_keyTyped(e);
            }
        });
        this.FieldFRAV.setName("FRAV");
        this.FieldBTAL.setMaximumSize(new Dimension(70, 21));
        this.FieldBTAL.setMinimumSize(new Dimension(70, 21));
        this.FieldBTAL.setPreferredSize(new Dimension(70, 21));
        this.FieldBTAL.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyReleased(KeyEvent e) {
                DGeomPoids.this.FieldBTAL_keyReleased(e);
            }

            public void keyTyped(KeyEvent e) {
                DGeomPoids.this.FieldBTAL_keyTyped(e);
            }
        });
        this.FieldBTAL.setName("BTAL");
        this.FieldBAV.setMaximumSize(new Dimension(70, 21));
        this.FieldBAV.setMinimumSize(new Dimension(70, 21));
        this.FieldBAV.setPreferredSize(new Dimension(70, 21));
        this.FieldBAV.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyReleased(KeyEvent e) {
                DGeomPoids.this.FieldBAV_keyReleased(e);
            }
        });
        this.FieldBAV.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyTyped(KeyEvent e) {
                DGeomPoids.this.FieldBAV_keyTyped(e);
            }
        });
        this.FieldBAV.setName("BAV");
        this.FieldEB.setMaximumSize(new Dimension(70, 21));
        this.FieldEB.setMinimumSize(new Dimension(70, 21));
        this.FieldEB.setPreferredSize(new Dimension(70, 21));
        this.FieldEB.setName("EB");
        this.FieldHB.setMaximumSize(new Dimension(70, 21));
        this.FieldHB.setMinimumSize(new Dimension(70, 21));
        this.FieldHB.setPreferredSize(new Dimension(70, 21));
        this.FieldHB.setName("HB");
        this.FieldLC.setMaximumSize(new Dimension(70, 21));
        this.FieldLC.setMinimumSize(new Dimension(70, 21));
        this.FieldLC.setPreferredSize(new Dimension(70, 21));
        this.jLabelValeurBSEM.setName("BSEM");
        this.jLabelValeurBSEM.setMaximumSize(new Dimension(70, 21));
        this.jLabelValeurBSEM.setMinimumSize(new Dimension(70, 21));
        this.jLabelValeurBSEM.setPreferredSize(new Dimension(70, 21));
        this.jLabelValeurBSEM.setRequestFocusEnabled(true);
        this.jLabelValeurBSEM.setText("0.0 m");
        this.FieldLC.setName("LongCuvette");
        this.FieldLC.addMouseListener(new MouseAdapter(){

            public void mouseClicked(MouseEvent evt) {
                DGeomPoids.this.FieldECMouseClicked(evt);
            }
        });
        this.FieldEC.setMaximumSize(new Dimension(70, 21));
        this.FieldEC.setMinimumSize(new Dimension(70, 21));
        this.FieldEC.setOpaque(true);
        this.FieldEC.setPreferredSize(new Dimension(70, 21));
        this.FieldEC.addMouseListener(new MouseAdapter(){

            public void mouseExited(MouseEvent evt) {
                DGeomPoids.this.FieldECMouseExited(evt);
            }

            public void mouseClicked(MouseEvent evt) {
                DGeomPoids.this.FieldECMouseClicked(evt);
            }
        });
        this.FieldEC.setName("EpCuvette");
        this.FieldStructure.setMinimumSize(new Dimension(200, 21));
        this.FieldStructure.setPreferredSize(new Dimension(200, 21));
        this.FieldStructure.setName("Structure");
        this.FieldE.setMaximumSize(new Dimension(70, 21));
        this.FieldE.setMinimumSize(new Dimension(70, 21));
        this.FieldE.setPreferredSize(new Dimension(70, 21));
        this.FieldE.addKeyListener(new KeyAdapter(this));
        this.FieldE.addKeyListener(new java.awt.event.KeyAdapter(){

            public void keyReleased(KeyEvent e) {
                DGeomPoids.this.FieldE_keyReleased(e);
            }

            public void keyTyped(KeyEvent e) {
                DGeomPoids.this.FieldE_keyTyped(e);
            }
        });
        this.FieldE.setName("ESem");
        this.PanelReferences.add((Component)this.jLabelStructure, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelReferences.add((Component)this.FieldStructure, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelReferences.add((Component)this.FieldCoupe, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 0, 10, 0), 0, 0));
        this.PanelReferences.add((Component)this.jLabelPlanDeCoupe, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, 0, 10, 10), 0, 0));
        this.PanelReferences.add((Component)this.jLabelReferences, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(1, 50, 20, 0), 0, 0));
        this.Panel.add((Component)this.BAnnuler, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 15, 0, new Insets(11, 55, 19, 181), 0, 0));
        this.Panel.add((Component)this.BValider, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 13, 0, new Insets(12, 51, 18, 9), 0, 0));
        this.jLabelStructure.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelStructure.setText("Structure");
        this.FieldStructure.setEditable(false);
        this.FieldStructure.setText("Poids");
        this.FieldCoupe.setFont(new Font("MS Sans Serif", 1, 11));
        this.PanelDessin.setLayout(new GridBagLayout());
        this.PanelDessin.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.jLabelCroquis.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelCroquis.setHorizontalAlignment(0);
        this.jLabelCroquis.setText("Croquis type");
        this.jLabelImage.setIcon(new ImageIcon(this.getClass().getResource(CastorMain.IMAGE_POIDS_RECT)));
        this.PanelDessin.add((Component)this.jLabelImage, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 10, 0), 0, 0));
        this.PanelDessin.add((Component)this.jLabelCroquis, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 15, 0), 0, 0));
        this.PanelDessin.add((Component)this.BVisualiser, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 15, 0), 0, 0));
        this.Panel.add((Component)this.PanelDonnees, new GridBagConstraints(1, 0, 1, 2, 1.0, 1.0, 11, 0, new Insets(0, 30, 0, 10), 64, 46));
        this.BVisualiser.setFont(new Font("MS Sans Serif", 1, 11));
        this.BVisualiser.setMnemonic('I');
        this.BVisualiser.setText("Visualiser");
        this.BVisualiser.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DGeomPoids.this.BVisualiserActionPerformed(evt);
            }
        });
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setMnemonic('V');
        this.BValider.setText("Valider");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DGeomPoids.this.BValiderActionPerformed(evt);
            }
        });
        this.BAnnuler.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAnnuler.setMnemonic('A');
        this.BAnnuler.setText("Annuler");
        this.BAnnuler.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DGeomPoids.this.BAnnulerActionPerformed(evt);
            }
        });
        this.PanelForme.setLayout(new GridBagLayout());
        this.jLabelFormAvSousCuvette.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelFormAvSousCuvette.setHorizontalAlignment(0);
        this.jLabelFormAvSousCuvette.setText("Forme de l'encorbellement");
        this.jLabelFormAvSousCuvette.setEnabled(false);
        this.RBRect.setFont(new Font("MS Sans Serif", 0, 12));
        this.RBRect.setText("Rectangulaire");
        this.RBRect.setSelected(true);
        this.RBRect.setEnabled(false);
        this.BGForme.add(this.RBRect);
        this.RBRect.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DGeomPoids.this.RBRectActionPerformed(evt);
            }
        });
        this.RBTrap.setFont(new Font("MS Sans Serif", 0, 12));
        this.RBTrap.setText("Trap\u00e9zo\u00efdale");
        this.RBTrap.setEnabled(false);
        this.BGForme.add(this.RBTrap);
        this.RBTrap.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DGeomPoids.this.RBTrapActionPerformed(evt);
            }
        });
        this.PanelForme.add((Component)this.RBRect, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelForme.add((Component)this.jLabelFormAvSousCuvette, new GridBagConstraints(0, 0, 2, 1, 0.0, 0.0, 10, 0, new Insets(0, 20, 0, 0), 15, 0));
        this.PanelForme.add((Component)this.RBTrap, new GridBagConstraints(1, 1, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, -2, 0, 12), 15, 0));
        this.PanelDonnees.setLayout(new GridBagLayout());
        this.PanelDonnees.setBorder(new EtchedBorder(0, Color.white, Color.black));
        this.jLabelDonnees.setFont(new Font("MS Sans Serif", 1, 12));
        this.jLabelDonnees.setHorizontalAlignment(0);
        this.jLabelDonnees.setText("Donn\u00e9es");
        this.PanelIndisp.setLayout(new GridBagLayout());
        this.jLabelH.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelH.setText("H : Hauteur totale");
        this.jLabelBSUP.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelBSUP.setText("BSUP : Largeur au sommet");
        this.PanelIndisp.add((Component)this.jLabelH, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.jLabelBSUP, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.jLabelBTAL, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.jLabelE, new GridBagConstraints(0, 5, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.FieldE, new GridBagConstraints(1, 5, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.FieldH, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.FieldBTAL, new GridBagConstraints(1, 4, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.FieldBSUP, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.jLabelUniteBTAL, new GridBagConstraints(2, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelIndisp.add((Component)this.jLabelUniteH, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelIndisp.add((Component)this.jLabelUniteBSUP, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelIndisp.add((Component)this.jLabelUniteE, new GridBagConstraints(2, 5, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.jLabelFRAV.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelFRAV.setText("FRAV : Fruit \u00e0 l'Aval");
        this.jLabelFRAM.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelFRAM.setText("FRAM : Fruit \u00e0 l'Amont");
        this.jLabelUniteE.setText("m");
        this.jLabelUniteBTAL.setText("m");
        this.jLabelUniteH.setText("m");
        this.jLabelUniteBSUP.setText("m");
        this.jLabelBTAL.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelBTAL.setText("BTAL : Longueur du talon");
        this.jLabelBSEM.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelBSEM.setText("BSEM : Longueur de semelle");
        this.PanelIndisp.add((Component)this.FieldFRAM, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 0, 0), 0, 0));
        this.jLabelUniteFRAM.setText("m/m");
        this.PanelIndisp.add((Component)this.jLabelUniteFRAM, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.jLabelE.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelE.setText("E : Epaisseur semelle");
        this.PanelIndisp.add((Component)this.FieldFRAV, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 17, 2, new Insets(0, 10, 0, 0), 0, 0));
        this.jLabelUniteFRAV.setText("m/m");
        this.PanelIndisp.add((Component)this.jLabelUniteFRAV, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.jLabelFRAM, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelIndisp.add((Component)this.jLabelFRAV, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelDonnees.add((Component)this.PanelIndisp, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), -165, -272));
        this.PanelAutres.setLayout(new GridBagLayout());
        this.jLabelBAV.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelBAV.setText("BAV : Longueur du bavolet");
        this.jLabelEB.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelEB.setText("EB : Epaisseur b\u00eache");
        this.PanelAutres.add((Component)this.jLabelBAV, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 13, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.FieldBAV, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 25, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.FieldHB, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 25, 10, 0), 0, 0));
        this.PanelAutres.add((Component)this.jLabelUniteBAV, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelAutres.add((Component)this.jLabelUniteEB, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelAutres.add((Component)this.jLabelUniteLC, new GridBagConstraints(2, 3, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelAutres.add((Component)this.FieldLC, new GridBagConstraints(1, 3, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 25, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.jLabelUniteHB, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelAutres.add((Component)this.FieldEC, new GridBagConstraints(1, 4, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 25, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.jLabelUniteEC, new GridBagConstraints(2, 4, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 10, 0, 0), 15, 0));
        this.PanelAutres.add((Component)this.jLabelEB, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0, 13, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.jLabelHB, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 13, 2, new Insets(0, 0, 10, 0), 0, 0));
        this.PanelAutres.add((Component)this.jLabelLC, new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0, 13, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.jLabelEC, new GridBagConstraints(0, 4, 1, 1, 0.0, 0.0, 13, 2, new Insets(0, 0, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.FieldEB, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0, 10, 2, new Insets(0, 25, 0, 0), 0, 0));
        this.PanelAutres.add((Component)this.jLabelValeurBSEM, new GridBagConstraints(1, 5, 1, 3, 0.0, 0.0, 16, 0, new Insets(0, 11, 0, 5), 12, 7));
        this.PanelAutres.add((Component)this.jLabelBSEM, new GridBagConstraints(0, 5, 1, 2, 0.0, 0.0, 10, 2, new Insets(0, 0, 0, 0), 0, 13));
        this.PanelDonnees.add((Component)this.PanelForme, new GridBagConstraints(0, 3, 1, 1, 1.0, 1.0, 11, 0, new Insets(-20, 0, 20, 0), 0, 0));
        this.PanelDonnees.add((Component)this.jLabelDonnees, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0, 10, 0, new Insets(20, 0, 0, 0), 0, 0));
        this.PanelDonnees.add((Component)this.PanelAutres, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 11, 0, new Insets(3, 0, 18, 0), -10, 24));
        this.jLabelHB.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelHB.setText("HB : Hauteur b\u00eache");
        this.jLabelUniteBAV.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelUniteBAV.setText("m");
        this.jLabelUniteEB.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelUniteEB.setText("m");
        this.jLabelUniteLC.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelUniteLC.setText("m");
        this.jLabelLC.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelLC.setText("LC : Longueur encorbellement");
        this.jLabelEC.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelEC.setText("EC : Epaisseur encorbellement");
        this.jLabelUniteHB.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelUniteHB.setText("m");
        this.jLabelUniteEC.setFont(new Font("MS Sans Serif", 0, 11));
        this.jLabelUniteEC.setText("m");
        this.Panel.add((Component)this.PanelDessin, new GridBagConstraints(0, 1, 1, 1, 1.0, 1.0, 17, 0, new Insets(0, 0, 0, 0), 88, 0));
        this.Panel.add((Component)this.PanelReferences, new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0, 11, 0, new Insets(0, 0, 0, 0), 39, 50));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(0, 2, 0, 0, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), -49, -47));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(729, 559));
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
        switch (ke.getKeyCode()) {
            case 27: {
                this.BAnnulerActionPerformed(null);
                break;
            }
            case 112: {
                break;
            }
            case 9: {
                String s = "class javax.swing.JTextField";
                String s1 = "class javax.swing.JRadioButton";
                String LC = "LongCuvette";
                if (ke.getComponent().getClass().toString().equals(s)) {
                    JTextField j = (JTextField)ke.getComponent();
                    j.selectAll();
                    if (ke.getComponent().getName().toString().equals(LC)) {
                        this.validTypeCuvette();
                    }
                }
                if (!ke.getComponent().getClass().toString().equals(s1)) break;
                this.validTypeCuvette();
                if (this.validTypeCuvette()) break;
                this.BValider.requestFocus();
            }
        }
    }

    public void keyTyped(KeyEvent ke) {
        this.calculBSEM();
    }

    private void calculBSEM() {
        double btal = 0.0;
        double bav = 0.0;
        double bsup = 0.0;
        double fram = 0.0;
        double frav = 0.0;
        double hTotale = 0.0;
        double eSem = 0.0;
        if (!this.FieldBTAL.getText().equals("")) {
            try {
                btal = Double.parseDouble(this.FieldBTAL.getText());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (!this.FieldBAV.getText().equals("")) {
            try {
                bav = Double.parseDouble(this.FieldBAV.getText());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (!this.FieldBSUP.getText().equals("")) {
            try {
                bsup = Double.parseDouble(this.FieldBSUP.getText());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (!this.FieldFRAM.getText().equals("")) {
            try {
                fram = Double.parseDouble(this.FieldFRAM.getText());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (!this.FieldFRAV.getText().equals("")) {
            try {
                frav = Double.parseDouble(this.FieldFRAV.getText());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (!this.FieldH.getText().equals("")) {
            try {
                hTotale = Double.parseDouble(this.FieldH.getText());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (!this.FieldE.getText().equals("")) {
            try {
                eSem = Double.parseDouble(this.FieldE.getText());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        double bsem = bav + btal + bsup + (fram + frav) * (hTotale - eSem);
        this.jLabelValeurBSEM.setText(String.valueOf(String.valueOf(FormatDonnee.FormatDouble(bsem))) + " m");
    }

    private void BVisualiserActionPerformed(ActionEvent evt) {
        this.FieldH.requestFocus();
        this.FieldH.selectAll();
        if (this.champsBons()) {
            double EB = new Double(this.FieldEB.getText());
            double EC = new Double(this.FieldEC.getText());
            double E = new Double(this.FieldE.getText());
            double BSUP = new Double(this.FieldBSUP.getText());
            double FRAM = new Double(this.FieldFRAM.getText());
            double FRAV = new Double(this.FieldFRAV.getText());
            double HB = new Double(this.FieldHB.getText());
            double H = new Double(this.FieldH.getText());
            double BAV = new Double(this.FieldBAV.getText());
            double LC = new Double(this.FieldLC.getText());
            double BTAL = new Double(this.FieldBTAL.getText());
            FDessin j = new FDessin(this);
            j.setSize(500, 500);
            dessin d = new dessin();
            d.setParent(this.parent);
            j.add(d);
            this.setModal(false);
            this.setVisible(false);
            j.setTitle("Visualisation de la coupe '" + this.FieldCoupe.getText() + "'");
            this.modeVisualisation = true;
            j.setVisible(true);
            this.dispose();
            this.parent.setEnabled(false);
            j.toFront();
            d.go((Graphics2D)j.getGraphics(), E, EB, HB, EC, LC, BSUP, BTAL, BAV, H, FRAM, FRAV, 1, this.getTypeCuvette());
        }
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        if (this.champsBons()) {
            this.donneesFinal = new Vector();
            this.recupDonnees(this.donneesFinal);
            if (!this.comparDonnees(this.donneesInit, this.donneesFinal)) {
                this.parent.getLePDC().miseAJourSaisie();
                this.parent.autoriserResultats();
                Hashtable h = this.coupe.getValues();
                h.put("Epaisseur b\u00e8che", new Double(this.FieldEB.getText()));
                h.put("Epaisseur cuvette", new Double(this.FieldEC.getText()));
                h.put("Epaisseur semelle", new Double(this.FieldE.getText()));
                h.put("Epaisseur voile", new Double(this.FieldBSUP.getText()));
                h.put("Fruit amont", new Double(this.FieldFRAM.getText()));
                h.put("Fruit aval", new Double(this.FieldFRAV.getText()));
                h.put("Hauteur b\u00e8che", new Double(this.FieldHB.getText()));
                h.put("Hauteur totale", new Double(this.FieldH.getText()));
                h.put("Longueur bavolet", new Double(this.FieldBAV.getText()));
                h.put("Longueur cuvette", new Double(this.FieldLC.getText()));
                h.put("Longueur talon", new Double(this.FieldBTAL.getText()));
                h.put("Type cuvette", new Boolean(this.getTypeCuvette()));
                this.coupe.setValues(h);
                this.parent.setProjetSauv(false);
            }
            this.parent.getLePDC().setAffichageEnCours(1);
            this.parent.MiseAJourBilanDonnees();
            this.OK = true;
            this.FieldH.requestFocus();
            this.FieldH.selectAll();
            this.setVisible(false);
            this.dispose();
        }
    }

    private void BAnnulerActionPerformed(ActionEvent evt) {
        this.FieldH.setText("");
        this.FieldBSUP.setText("");
        this.FieldFRAM.setText("");
        this.FieldFRAV.setText("");
        this.FieldLC.setText("");
        this.FieldEC.setText("");
        this.FieldBAV.setText("");
        this.FieldEB.setText("");
        this.FieldHB.setText("");
        this.FieldBTAL.setText("");
        this.FieldE.setText("");
        this.RBRect.setSelected(true);
        this.jLabelImage.setIcon(new ImageIcon(this.getClass().getResource(CastorMain.IMAGE_POIDS_RECT)));
        this.OK = false;
        this.FieldH.requestFocus();
        this.FieldH.selectAll();
        this.setVisible(false);
        this.dispose();
    }

    private void RBRectActionPerformed(ActionEvent evt) {
        this.jLabelImage.setIcon(new ImageIcon(this.getClass().getResource(CastorMain.IMAGE_POIDS_RECT)));
    }

    private void RBTrapActionPerformed(ActionEvent evt) {
        this.jLabelImage.setIcon(new ImageIcon(this.getClass().getResource(CastorMain.IMAGE_POIDS_TRAP)));
    }

    private void FieldECMouseClicked(MouseEvent evt) {
        this.validTypeCuvette();
    }

    private void FieldECMouseExited(MouseEvent evt) {
        this.validTypeCuvette();
    }

    private boolean champsBons() {
        double d;
        boolean bon = true;
        if (bon) {
            try {
                d = Double.parseDouble(this.FieldH.getText());
                if (d < this.coupe.getMinhautTotale() || d > this.coupe.getMaxhautTotale()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La hauteur totale doit \u00eatre comprise entre " + this.coupe.getMinhautTotale() + " m et " + this.coupe.getMaxhautTotale() + " m.", "Erreur", 0);
                    this.FieldH.requestFocusInWindow();
                    this.FieldH.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de hauteur totale.", "Erreur", 0);
                bon = false;
                this.FieldH.requestFocusInWindow();
                this.FieldH.selectAll();
            }
        }
        if (bon) {
            try {
                d = Double.parseDouble(this.FieldBSUP.getText());
                if (d < this.coupe.getMinEpaisVoile() || d > this.coupe.getMaxEpaisVoile()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La largeur au sommet doit \u00eatre comprise entre " + this.coupe.getMinEpaisVoile() + " m et " + this.coupe.getMaxEpaisVoile() + " m.", "Erreur", 0);
                    this.FieldBSUP.requestFocusInWindow();
                    this.FieldBSUP.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de largeur au sommet.", "Erreur", 0);
                bon = false;
                this.FieldBSUP.requestFocusInWindow();
                this.FieldBSUP.selectAll();
            }
        }
        if (bon) {
            try {
                double d2 = Double.parseDouble(this.FieldFRAM.getText());
                if (d2 < this.coupe.getMinfruitAmont() || d2 > this.coupe.getMaxfruitAmont()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "Le fruit \u00e0 l'amont doit \u00eatre compris entre " + this.coupe.getMinfruitAmont() + " m/m et " + this.coupe.getMaxfruitAmont() + " m/m.", "Erreur", 0);
                    this.FieldFRAM.requestFocusInWindow();
                    this.FieldFRAM.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de fruit \u00e0 l'amont.", "Erreur", 0);
                bon = false;
                this.FieldFRAM.requestFocusInWindow();
                this.FieldFRAM.selectAll();
            }
        }
        if (bon) {
            try {
                double d3 = Double.parseDouble(this.FieldFRAV.getText());
                if (d3 < this.coupe.getMinfruitAval() || d3 > this.coupe.getMaxfruitAval()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "Le fruit \u00e0 l'aval doit \u00eatre compris entre " + this.coupe.getMinfruitAval() + " m/m et " + this.coupe.getMaxfruitAval() + " m/m.", "Erreur", 0);
                    this.FieldFRAV.requestFocusInWindow();
                    this.FieldFRAV.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de fruit \u00e0 l'aval.", "Erreur", 0);
                bon = false;
                this.FieldFRAV.requestFocusInWindow();
                this.FieldFRAV.selectAll();
            }
        }
        if (bon) {
            try {
                double d4 = Double.parseDouble(this.FieldBTAL.getText());
                if (d4 < this.coupe.getMinlongTalon() || d4 > this.coupe.getMaxlongTalon()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La longueur du talon doit \u00eatre comprise entre " + this.coupe.getMinlongTalon() + " m et " + this.coupe.getMaxlongTalon() + " m.", "Erreur", 0);
                    this.FieldBTAL.requestFocusInWindow();
                    this.FieldBTAL.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de longueur de talon.", "Erreur", 0);
                bon = false;
                this.FieldBTAL.requestFocusInWindow();
                this.FieldBTAL.selectAll();
            }
        }
        if (bon) {
            try {
                double d5 = Double.parseDouble(this.FieldE.getText());
                if (d5 < this.coupe.getMinepaisSemelle() || d5 > this.coupe.getMaxepaisSemelle()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'\u00e9paisseur de la semelle doit \u00eatre comprise entre " + this.coupe.getMinepaisSemelle() + " m et " + this.coupe.getMaxepaisSemelle() + " m.", "Erreur", 0);
                    this.FieldE.requestFocusInWindow();
                    this.FieldE.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'\u00e9paisseur de semelle.", "Erreur", 0);
                bon = false;
                this.FieldE.requestFocusInWindow();
                this.FieldE.selectAll();
            }
        }
        if (bon) {
            try {
                double d6 = Double.parseDouble(this.FieldBAV.getText());
                if (d6 < this.coupe.getMinlongBavolet() || d6 > this.coupe.getMaxlongBavolet()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La longueur du bavolet doit \u00eatre comprise entre " + this.coupe.getMinlongBavolet() + " m et " + this.coupe.getMaxlongBavolet() + " m.", "Erreur", 0);
                    this.FieldBAV.requestFocusInWindow();
                    this.FieldBAV.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de longueur de bavolet.", "Erreur", 0);
                bon = false;
                this.FieldBAV.requestFocusInWindow();
                this.FieldBAV.selectAll();
            }
        }
        if (bon) {
            try {
                double d7 = Double.parseDouble(this.FieldEB.getText());
                if (d7 < this.coupe.getMinepaisBeche() || d7 > this.coupe.getMaxepaisBeche()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'\u00e9paisseur de la b\u00eache doit \u00eatre comprise entre " + this.coupe.getMinepaisBeche() + " m et " + this.coupe.getMaxepaisBeche() + " m.", "Erreur", 0);
                    this.FieldEB.requestFocusInWindow();
                    this.FieldEB.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'\u00e9paisseur de b\u00eache.", "Erreur", 0);
                bon = false;
                this.FieldEB.requestFocusInWindow();
                this.FieldEB.selectAll();
            }
        }
        if (bon) {
            try {
                double d8 = Double.parseDouble(this.FieldHB.getText());
                if (d8 < this.coupe.getMinhautBeche() || d8 > this.coupe.getMaxhautBeche()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La hauteur de la b\u00eache doit \u00eatre comprise entre " + this.coupe.getMinhautBeche() + " m et " + this.coupe.getMaxhautBeche() + " m.", "Erreur", 0);
                    this.FieldHB.requestFocusInWindow();
                    this.FieldHB.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de hauteur de b\u00eache.", "Erreur", 0);
                bon = false;
                this.FieldHB.requestFocusInWindow();
                this.FieldHB.selectAll();
            }
        }
        if (bon) {
            try {
                double d9 = Double.parseDouble(this.FieldLC.getText());
                if (d9 < this.coupe.getMinlongCuvette() || d9 > this.coupe.getMaxlongCuvette()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "La longueur de l'encorbellement doit \u00eatre comprise entre " + this.coupe.getMinlongCuvette() + " m et " + this.coupe.getMaxlongCuvette() + " m.", "Erreur", 0);
                    this.FieldLC.requestFocusInWindow();
                    this.FieldLC.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur de longueur d'encorbellement.", "Erreur", 0);
                bon = false;
                this.FieldLC.requestFocusInWindow();
                this.FieldLC.selectAll();
            }
        }
        if (bon) {
            try {
                double d10 = Double.parseDouble(this.FieldEC.getText());
                if (d10 < this.coupe.getMinepaisCuvette() || d10 > this.coupe.getMaxepaisCuvette()) {
                    bon = false;
                    JOptionPane.showMessageDialog(this, "L'\u00e9paisseur de l'encorbellement doit \u00eatre comprise entre " + this.coupe.getMinepaisCuvette() + " m et " + this.coupe.getMaxepaisCuvette() + " m.", "Erreur", 0);
                    this.FieldEC.requestFocusInWindow();
                    this.FieldEC.selectAll();
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir une valeur d'\u00e9paisseur d'encorbellement.", "Erreur", 0);
                bon = false;
                this.FieldEC.requestFocusInWindow();
                this.FieldEC.selectAll();
            }
        }
        if (bon) {
            double EC = Double.parseDouble(this.FieldEC.getText());
            double LC = Double.parseDouble(this.FieldLC.getText());
            if (EC == 0.0 && LC != 0.0 || EC != 0.0 && LC == 0.0) {
                JOptionPane.showMessageDialog(this, "Un encorbellement se d\u00e9finit par une hauteur et une \u00e9paisseur non nulles.", "Erreur", 0);
                bon = false;
                if (EC == 0.0 && LC != 0.0) {
                    this.FieldEC.requestFocusInWindow();
                    this.FieldEC.selectAll();
                }
                if (EC != 0.0 && LC == 0.0) {
                    this.FieldLC.requestFocusInWindow();
                    this.FieldLC.selectAll();
                }
            }
            double EB = Double.parseDouble(this.FieldEB.getText());
            double HB = Double.parseDouble(this.FieldHB.getText());
            if (bon && (EB == 0.0 && HB != 0.0 || EB != 0.0 && HB == 0.0)) {
                JOptionPane.showMessageDialog(this, "Une b\u00eache se d\u00e9finit par une hauteur et une \u00e9paisseur non nulles.", "Erreur", 0);
                bon = false;
                if (EB == 0.0 && HB != 0.0) {
                    this.FieldEB.requestFocusInWindow();
                    this.FieldEB.selectAll();
                }
                if (EB != 0.0 && HB == 0.0) {
                    this.FieldHB.requestFocusInWindow();
                    this.FieldHB.selectAll();
                }
            }
        }
        return bon;
    }

    private boolean validTypeCuvette() {
        double EC = 0.0;
        if (!this.FieldEC.getText().equals("")) {
            EC = Double.parseDouble(this.FieldEC.getText());
        }
        double LC = 0.0;
        if (!this.FieldLC.getText().equals("")) {
            LC = Double.parseDouble(this.FieldLC.getText());
        }
        if (EC != 0.0 && LC != 0.0) {
            this.autoriseTypeCuvette(true);
            return true;
        }
        this.autoriseTypeCuvette(false);
        return false;
    }

    private void autoriseTypeCuvette(boolean cuvette) {
        this.jLabelFormAvSousCuvette.setEnabled(cuvette);
        this.RBRect.setEnabled(cuvette);
        this.RBTrap.setEnabled(cuvette);
    }

    private void closeDialog(WindowEvent evt) {
        this.BAnnulerActionPerformed(null);
    }

    public void setCoupe(CoupeAutostablePoids c) {
        this.coupe = c;
        this.FieldH.setText(Double.toString(c.getHautTotale()));
        this.FieldBSUP.setText(Double.toString(c.getEpaisVoile()));
        this.FieldFRAM.setText(Double.toString(c.getFruitAmont()));
        this.FieldFRAV.setText(Double.toString(c.getFruitAval()));
        this.FieldBTAL.setText(Double.toString(c.getLongTalon()));
        this.FieldE.setText(Double.toString(c.getEpaisSemelle()));
        this.FieldLC.setText(Double.toString(c.getLongCuvette()));
        this.FieldEC.setText(Double.toString(c.getEpaisCuvette()));
        this.FieldBAV.setText(Double.toString(c.getLongBavolet()));
        this.FieldEB.setText(Double.toString(c.getEpaisBeche()));
        this.FieldHB.setText(Double.toString(c.getHautBeche()));
        this.FieldCoupe.setText(c.getNom());
        if (c.getTypeCuvette()) {
            this.RBTrap.setSelected(true);
        } else {
            this.RBRect.setSelected(true);
        }
        String[] coupes = new String[]{""};
        coupes[0] = c.getNom();
        this.FieldCoupe.setEditable(false);
        this.calculBSEM();
    }

    public CoupeAutostablePoids getCoupe() {
        return this.coupe;
    }

    public boolean getTypeCuvette() {
        return !this.RBRect.isSelected();
    }

    private void recupDonnees(Vector listeDonnees) {
        listeDonnees.removeAllElements();
        listeDonnees.addElement(new Double(this.FieldH.getText()));
        listeDonnees.addElement(new Double(this.FieldBSUP.getText()));
        listeDonnees.addElement(new Double(this.FieldFRAM.getText()));
        listeDonnees.addElement(new Double(this.FieldFRAV.getText()));
        listeDonnees.addElement(new Double(this.FieldBTAL.getText()));
        listeDonnees.addElement(new Double(this.FieldE.getText()));
        listeDonnees.addElement(new Double(this.FieldBAV.getText()));
        listeDonnees.addElement(new Double(this.FieldEB.getText()));
        listeDonnees.addElement(new Double(this.FieldHB.getText()));
        listeDonnees.addElement(new Double(this.FieldLC.getText()));
        listeDonnees.addElement(new Double(this.FieldEC.getText()));
        if (this.RBTrap.isEnabled()) {
            if (this.RBTrap.isSelected()) {
                listeDonnees.addElement(new Double(1.0));
            } else {
                listeDonnees.addElement(new Double(0.0));
            }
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

    public void setVisible(boolean b) {
        this.parent.setEnabled(!b);
        if (b) {
            if (!this.modeVisualisation) {
                this.Panel.getRootPane().setDefaultButton(this.BValider);
                if (this.coupe.getTypeCuvette()) {
                    this.RBTrapActionPerformed(null);
                }
                if (Double.parseDouble(this.FieldLC.getText()) != 0.0) {
                    this.validTypeCuvette();
                } else {
                    this.validTypeCuvette();
                }
                this.FieldH.requestFocus();
                this.FieldH.selectAll();
                this.donneesInit = new Vector();
                this.recupDonnees(this.donneesInit);
            } else {
                this.modeVisualisation = false;
            }
        }
        super.setVisible(b);
    }

    public boolean isOK() {
        return this.OK;
    }

    void FieldBTAL_keyReleased(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldBTAL_keyTyped(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldH_keyReleased(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldH_keyTyped(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldE_keyReleased(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldE_keyTyped(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldBSUP_keyReleased(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldBSUP_keyTyped(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldBAV_keyReleased(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldBAV_keyTyped(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldFRAM_keyReleased(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldFRAM_keyTyped(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldFRAV_keyReleased(KeyEvent e) {
        this.calculBSEM();
    }

    void FieldFRAV_keyTyped(KeyEvent e) {
        this.calculBSEM();
    }
}

