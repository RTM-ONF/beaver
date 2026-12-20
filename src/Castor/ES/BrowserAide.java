/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import Castor.CastorMain;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import javax.swing.JDialog;
import javax.swing.JEditorPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.event.HyperlinkEvent;
import javax.swing.event.HyperlinkListener;

public class BrowserAide
extends JDialog
implements HyperlinkListener {
    private JEditorPane htmlPane;
    private String initialURL;
    private CastorMain parent;

    public BrowserAide() {
        try {
            this.jbInit();
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public BrowserAide(String initialURL) {
        this.setTitle("Aide de Barto v 2.0 - F\u00e9vrier 2008");
        this.parent = this.parent;
        this.initialURL = initialURL;
        this.setModal(false);
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.lightGray);
        this.getContentPane().add((Component)topPanel, "North");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                BrowserAide.this.closeDialog(evt);
            }
        });
        try {
            this.htmlPane = new JEditorPane(initialURL);
            this.htmlPane.setEditable(false);
            this.htmlPane.addHyperlinkListener(this);
            this.htmlPane.addMouseListener(new MouseAdapter(){});
            JScrollPane scrollPane = new JScrollPane(this.htmlPane);
            this.getContentPane().add((Component)scrollPane, "Center");
        }
        catch (IOException ioe) {
            this.warnUser("Erreur dans l'aide HTML : " + initialURL.toString() + ": " + ioe);
        }
        Dimension screenSize = this.getToolkit().getScreenSize();
        int width = screenSize.width * 8 / 10;
        int height = screenSize.height * 8 / 10;
        this.setBounds(width / 8, height / 8, width, height);
    }

    private void closeDialog(WindowEvent evt) {
        this.setVisible(false);
        this.dispose();
    }

    public void setVisible(boolean b) {
        super.setVisible(b);
    }

    public void hyperlinkUpdate(HyperlinkEvent event) {
        if (event.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
            try {
                this.htmlPane.setPage(event.getURL());
            }
            catch (IOException ioe) {
                this.warnUser("Impossible d'atteindre le lien " + event.getURL().toExternalForm() + ": " + ioe);
            }
        }
    }

    private void warnUser(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur dans le fichier d'aide", 0);
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            new BrowserAide("http://www.apl.jhu.edu/~hall/");
        } else {
            new BrowserAide(args[0]);
        }
    }

    private void jbInit() throws Exception {
    }
}

