/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.CastorMain;
import Castor.ES.ExampleFileFilter;
import Castor.ES.Export;
import Castor.IGHM.DCasDeCharge;
import Castor.IGHM.ListeCDCTableModel;
import Castor.IGHM.TableSorter;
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
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class DBilanCDC
extends JDialog
implements KeyListener,
KeyEventDispatcher {
    private boolean focusModifier = false;
    private boolean focusExporter = false;
    private boolean focusSupprimer = false;
    private TableSorter Model;
    private String directory;
    private DCasDeCharge DCDC;
    private CastorMain parent;
    private JButton BSupprimer;
    private JLabel jLabelNomPDC;
    private JScrollPane ScrollPane;
    private JButton BModifier;
    private JTable TableListe;
    private JButton BAjouter;
    private JPanel Panel;
    private JTextField FieldNomPDC;
    private JButton BQuitter;
    private JButton BExporter = new JButton();

    public DBilanCDC(Frame parent, boolean modal, ListeCDCTableModel model, String dossier, DCasDeCharge DCDC) {
        super(parent, modal);
        this.parent = (CastorMain)parent;
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.Model = new TableSorter(model);
        this.TableListe.setSelectionMode(0);
        this.Model.addTableModelListener(this.TableListe);
        this.Model.addMouseListenerToHeaderInTable(this.TableListe);
        this.TableListe.setModel(this.Model);
        this.directory = dossier;
        this.DCDC = DCDC;
    }

    private void jbInit() {
        this.Panel = new JPanel();
        this.jLabelNomPDC = new JLabel();
        this.FieldNomPDC = new JTextField();
        this.ScrollPane = new JScrollPane();
        this.TableListe = new JTable();
        this.BAjouter = new JButton();
        this.BModifier = new JButton();
        this.BSupprimer = new JButton();
        this.BQuitter = new JButton();
        this.BExporter = new JButton();
        this.getContentPane().setLayout(new GridBagLayout());
        this.Panel.setLayout(new GridBagLayout());
        this.setResizable(true);
        this.setTitle("Bilan des cas de charge");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DBilanCDC.this.closeDialog(evt);
            }
        });
        this.jLabelNomPDC.setFont(new Font("MS Sans Serif", 1, 11));
        this.jLabelNomPDC.setText("Plan de coupe");
        this.FieldNomPDC.setMaximumSize(new Dimension(120, 21));
        this.FieldNomPDC.setMinimumSize(new Dimension(120, 21));
        this.FieldNomPDC.setPreferredSize(new Dimension(120, 21));
        this.FieldNomPDC.setEditable(false);
        this.FieldNomPDC.setText("Plan de coupe en cours");
        this.TableListe.setModel(new DefaultTableModel(new Object[][]{new Object[4], new Object[4], new Object[4], new Object[4]}, new String[]{"Title 1", "Title 2", "Title 3", "Title 4"}));
        this.TableListe.addFocusListener(new FocusAdapter(){

            public void focusLost(FocusEvent evt) {
                DBilanCDC.this.TableListeFocusLost(evt);
            }
        });
        this.TableListe.addMouseListener(new MouseAdapter(){

            public void mouseClicked(MouseEvent evt) {
                DBilanCDC.this.TableListeMouseClicked(evt);
            }
        });
        this.BAjouter.setFont(new Font("MS Sans Serif", 1, 11));
        this.BAjouter.setText("Ajouter");
        this.BAjouter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DBilanCDC.this.BAjouterActionPerformed(evt);
            }
        });
        this.BModifier.setFont(new Font("MS Sans Serif", 1, 11));
        this.BModifier.setText("Modifier");
        this.BModifier.addMouseListener(new MouseAdapter(){

            public void mouseEntered(MouseEvent e) {
                DBilanCDC.this.BModifier_mouseEntered(e);
            }

            public void mouseExited(MouseEvent e) {
                DBilanCDC.this.BModifier_mouseExited(e);
            }
        });
        this.BModifier.setEnabled(false);
        this.BModifier.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DBilanCDC.this.BModifierActionPerformed(evt);
            }
        });
        this.BSupprimer.setFont(new Font("MS Sans Serif", 1, 11));
        this.BSupprimer.setText("Supprimer");
        this.BSupprimer.addMouseListener(new MouseAdapter(){

            public void mouseExited(MouseEvent e) {
                DBilanCDC.this.BSupprimer_mouseExited(e);
            }

            public void mouseEntered(MouseEvent e) {
                DBilanCDC.this.BSupprimer_mouseEntered(e);
            }
        });
        this.BSupprimer.setEnabled(false);
        this.BSupprimer.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DBilanCDC.this.BSupprimerActionPerformed(evt);
            }
        });
        this.BQuitter.setText("Quitter");
        this.BQuitter.setFont(new Font("MS Sans Serif", 1, 11));
        this.BQuitter.setMaximumSize(new Dimension(97, 25));
        this.BQuitter.setMinimumSize(new Dimension(97, 25));
        this.BQuitter.setPreferredSize(new Dimension(97, 25));
        this.BQuitter.setToolTipText("<html>Aucune modification ne sera prise en compte.</html>");
        this.BQuitter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DBilanCDC.this.BQuitterActionPerformed(evt);
            }
        });
        this.BExporter.setFont(new Font("MS Sans Serif", 1, 11));
        this.BExporter.setMaximumSize(new Dimension(150, 25));
        this.BExporter.setMinimumSize(new Dimension(150, 25));
        this.BExporter.setPreferredSize(new Dimension(150, 25));
        this.BExporter.setToolTipText("Exporte les cas de charge s\u00e9lectionn\u00e9s en format texte.");
        this.BExporter.setText("Exporter vers Excel");
        this.BExporter.addMouseListener(new MouseAdapter(){

            public void mouseExited(MouseEvent e) {
                DBilanCDC.this.BExporter_mouseExited(e);
            }

            public void mouseEntered(MouseEvent e) {
                DBilanCDC.this.BExporter_mouseEntered(e);
            }
        });
        this.BExporter.setEnabled(false);
        this.BExporter.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DBilanCDC.this.BExporterActionPerformed(evt);
            }
        });
        this.getContentPane().add((Component)this.BAjouter, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(5, 10, 20, 10), 0, 0));
        this.getContentPane().add((Component)this.BModifier, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(5, 10, 20, 10), 0, 0));
        this.getContentPane().add((Component)this.ScrollPane, new GridBagConstraints(0, 1, 0, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 26, 0), 534, 112));
        this.ScrollPane.getViewport().add((Component)this.TableListe, null);
        this.getContentPane().add((Component)this.BSupprimer, new GridBagConstraints(2, 2, 1, 1, 0.0, 0.0, 10, 0, new Insets(5, 10, 20, 10), 0, 0));
        this.getContentPane().add((Component)this.Panel, new GridBagConstraints(-1, -1, 1, 1, 0.0, 0.0, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.FieldNomPDC, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, -25, 10, 0), 0, 0));
        this.getContentPane().add((Component)this.jLabelNomPDC, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0, 17, 0, new Insets(0, -10, 10, 0), 0, 0));
        this.getContentPane().add((Component)this.BQuitter, new GridBagConstraints(2, 3, 2, 1, 0.0, 0.0, 17, 0, new Insets(0, 40, 0, 0), 0, 0));
        this.getContentPane().add((Component)this.BExporter, new GridBagConstraints(3, 2, 1, 1, 0.0, 0.0, 13, 0, new Insets(5, 0, 20, 20), 0, 0));
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(600, 350));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
        this.addKeyListener(this);
        DefaultKeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
    }

    public boolean dispatchKeyEvent(KeyEvent ke) {
        if (this.isVisible() && !this.DCDC.isVisible() && ke.getID() == 402) {
            this.keyReleased(ke);
        }
        return false;
    }

    public void keyPressed(KeyEvent ke) {
    }

    public void keyReleased(KeyEvent ke) {
        if (ke.getKeyCode() == 27) {
            this.BQuitterActionPerformed(null);
        }
        ke.getKeyCode();
        if (!this.focusExporter && ke.getKeyCode() == 127) {
            this.BSupprimerActionPerformed(null);
        }
    }

    public void keyTyped(KeyEvent ke) {
    }

    private void TableListeFocusLost(FocusEvent evt) {
        if (!(this.focusSupprimer || this.focusModifier || this.focusExporter)) {
            this.BSupprimer.setEnabled(false);
            this.BModifier.setEnabled(false);
            this.BExporter.setEnabled(false);
        }
    }

    void BModifier_mouseEntered(MouseEvent e) {
        this.focusModifier = true;
    }

    void BModifier_mouseExited(MouseEvent e) {
        this.focusModifier = false;
    }

    void BSupprimer_mouseExited(MouseEvent e) {
        this.focusSupprimer = false;
    }

    void BSupprimer_mouseEntered(MouseEvent e) {
        this.focusSupprimer = true;
    }

    void BExporter_mouseExited(MouseEvent e) {
        this.focusExporter = false;
    }

    void BExporter_mouseEntered(MouseEvent e) {
        this.focusExporter = true;
    }

    private void BExporterActionPerformed(ActionEvent evt) {
        JFileChooser Ouvrir = new JFileChooser(this.directory);
        ExampleFileFilter filtre = new ExampleFileFilter();
        filtre.addExtension("txt");
        filtre.setDescription("Cas de charge");
        Ouvrir.setFileFilter(filtre);
        Ouvrir.setDialogTitle("Export cas de charge");
        CasDeCharge cdc = (CasDeCharge)this.parent.getLePDC().getLesCDC().get((String)this.TableListe.getValueAt(this.TableListe.getSelectedRow(), 0));
        String nomFichier = String.valueOf(cdc.getNom()) + ".txt";
        Ouvrir.setSelectedFile(new File(nomFichier));
        int choix = Ouvrir.showSaveDialog(this);
        if (choix == 0 && !nomFichier.equals("")) {
            nomFichier = Ouvrir.getSelectedFile().getName();
            if (!nomFichier.endsWith(".txt")) {
                nomFichier = String.valueOf(nomFichier) + ".txt";
            }
            this.setCursor(new Cursor(3));
            String res = Export.ExporterCDC(cdc);
            this.setCursor(new Cursor(0));
            try {
                String dir = String.valueOf(Ouvrir.getSelectedFile().getParent()) + "\\";
                FileWriter w = new FileWriter(String.valueOf(dir) + nomFichier);
                w.write(res);
                ((Writer)w).close();
            }
            catch (IOException e) {
                JOptionPane.showMessageDialog(this.parent, e.getMessage(), "Erreur", 0);
            }
        }
    }

    private void BModifierActionPerformed(ActionEvent evt) {
        this.DCDC.setCDC((CasDeCharge)this.parent.getLePDC().getLesCDC().get((String)this.TableListe.getValueAt(this.TableListe.getSelectedRow(), 0)));
        this.DCDC.setOptions(this.parent.getLePDC().getOptions());
        this.DCDC.setFenOrigine(1);
        this.DCDC.setModification(true);
        this.DCDC.setVisible(true);
        this.parent.faireModelCDC();
        this.Model.setModel(this.parent.getModelCDC());
        this.TableListe.setModel(this.Model);
        this.BSupprimer.setEnabled(false);
        this.BModifier.setEnabled(false);
    }

    private void BSupprimerActionPerformed(ActionEvent evt) {
        String nom = (String)this.TableListe.getValueAt(this.TableListe.getSelectedRow(), 0);
        int choixSup = JOptionPane.showConfirmDialog(this, "Voulez - vous vraiment supprimer le cas de charge '" + nom + "' ?", "Suppression", 0);
        if (choixSup == 0) {
            this.parent.getLePDC().removeCdc(nom);
            this.parent.faireModelCDC();
            this.Model.setModel(this.parent.getModelCDC());
            this.TableListe.setModel(this.Model);
            this.BSupprimer.setEnabled(false);
            this.BModifier.setEnabled(false);
            this.parent.MiseAJourBilanDonnees();
            this.parent.setProjetSauv(false);
        }
    }

    private void BQuitterActionPerformed(ActionEvent evt) {
        this.BSupprimer.setEnabled(false);
        this.BModifier.setEnabled(false);
        this.parent.autoriserCalculs();
        this.parent.getLePDC().setStabExtCalc(false);
        this.parent.getLePDC().setStabIntCalc(false);
        this.parent.getLePDC().setStabOpt(false);
        this.parent.getLePDC().setStabComp(false);
        this.parent.autoriserResultats();
        this.parent.MiseAJourBilanDonnees();
        this.parent.setProjetSauv(false);
        this.DCDC.setQuitteParValider(false);
        this.BQuitter.setEnabled(true);
        this.setVisible(false);
        this.dispose();
    }

    private void BAjouterActionPerformed(ActionEvent evt) {
        this.DCDC.setOptions(this.parent.getLePDC().getOptions());
        this.DCDC.setCDC(new CasDeCharge());
        this.DCDC.setModification(false);
        this.DCDC.setVisible(true);
        this.DCDC.setFenOrigine(1);
        this.parent.faireModelCDC();
        this.Model.setModel(this.parent.getModelCDC());
        this.TableListe.setModel(this.Model);
    }

    private void TableListeMouseClicked(MouseEvent evt) {
        if (this.TableListe.getSelectedRow() != this.TableListe.getRowCount() - 1) {
            this.BSupprimer.setEnabled(true);
            this.BModifier.setEnabled(true);
            this.BExporter.setEnabled(true);
        } else {
            this.BSupprimer.setEnabled(false);
            this.BModifier.setEnabled(false);
            this.BExporter.setEnabled(false);
        }
        if (evt.getClickCount() == 2 && evt.getButton() == 1) {
            if (this.TableListe.getSelectedRow() == this.TableListe.getRowCount() - 1) {
                this.DCDC.setOptions(this.parent.getLePDC().getOptions());
                this.DCDC.setCDC(new CasDeCharge());
                this.DCDC.setModification(false);
                this.DCDC.setVisible(true);
                this.DCDC.setFenOrigine(1);
                this.parent.faireModelCDC();
                this.Model.setModel(this.parent.getModelCDC());
                this.TableListe.setModel(this.Model);
            } else {
                this.DCDC.setCDC((CasDeCharge)this.parent.getLePDC().getLesCDC().get((String)this.TableListe.getValueAt(this.TableListe.getSelectedRow(), 0)));
                this.DCDC.setOptions(this.parent.getLePDC().getOptions());
                this.DCDC.setModification(true);
                this.DCDC.setVisible(true);
                this.DCDC.setFenOrigine(1);
                this.parent.faireModelCDC();
                this.Model.setModel(this.parent.getModelCDC());
                this.TableListe.setModel(this.Model);
                this.BSupprimer.setEnabled(false);
                this.BModifier.setEnabled(false);
                this.BExporter.setEnabled(false);
            }
        }
    }

    private void closeDialog(WindowEvent evt) {
        this.BQuitterActionPerformed(null);
    }

    public void setVisible(boolean b) {
        if (b) {
            this.getRootPane().setDefaultButton(this.BQuitter);
            this.parent.faireModelCDC();
            this.TableListe.clearSelection();
            this.FieldNomPDC.setText(this.parent.getLePDC().getNom());
            this.BExporter.setEnabled(false);
        }
        if (this.DCDC.isQuitteParValider()) {
            this.repaint();
        }
        this.parent.setEnabled(!b);
        super.setVisible(b);
    }
}

