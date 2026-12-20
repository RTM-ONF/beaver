/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.CastorMain;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;

public class DAPropos
extends JDialog {
    private CastorMain parent;
    private Container cont;
    private JLabel jLabelTxtAPropos;
    private JButton BValider;

    public DAPropos(Frame parent, boolean modal) {
        super(parent, modal);
        try {
            this.parent = (CastorMain)parent;
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void jbInit() {
        this.jLabelTxtAPropos = new JLabel();
        this.BValider = new JButton();
        this.cont = this.getContentPane();
        this.setTitle("A Propos de Barto");
        this.addWindowListener(new WindowAdapter(){

            public void windowClosing(WindowEvent evt) {
                DAPropos.this.closeDialog(evt);
            }
        });
        String str = "<p> Le logiciel Barto a \u00e9t\u00e9 d\u00e9velopp\u00e9 par le Cemagref de Grenoble, unit\u00e9 ETNA, pour l\u2019office National des For\u00eats, D\u00e9l\u00e9gation National aux actions RTM, dans le cadre d\u2019une convention de prestation de services.<br>";
        str = String.valueOf(str) + "Les droits d\u2019usage et de diffusion sont d\u00e9finis par cette convention et sont rappel\u00e9s dans la documentation accompagnant le logiciel.<br>";
        str = String.valueOf(str) + "En particulier, le logiciel et sa documentation sont la propri\u00e9t\u00e9 de l'ONF/RTM.</p></HTML>";
        this.jLabelTxtAPropos.setText("<HTML><br><br><p align='CENTER'><b>BARTO, version " + this.parent.getVersion() + "  - F\u00e9vrier 2008</b></P><br>" + str);
        this.BValider.setFont(new Font("MS Sans Serif", 1, 11));
        this.BValider.setText("Retour \u00e0 Barto");
        this.BValider.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent evt) {
                DAPropos.this.BValiderActionPerformed(evt);
            }
        });
        this.cont.add((Component)this.jLabelTxtAPropos, "North");
        this.cont.add((Component)this.BValider, "South");
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(400, 300));
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
    }

    private void BValiderActionPerformed(ActionEvent evt) {
        this.setVisible(false);
        this.dispose();
    }

    private void closeDialog(WindowEvent evt) {
        this.BValiderActionPerformed(null);
    }
}

