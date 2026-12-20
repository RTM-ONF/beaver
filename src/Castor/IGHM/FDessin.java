/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.CastorMain;
import Castor.IGHM.FDessin_this_windowAdapter;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Toolkit;
import java.awt.event.WindowEvent;
import javax.swing.JDialog;

public class FDessin
extends Frame {
    private JDialog parent;

    public FDessin(JDialog parent) {
        this.parent = parent;
        try {
            this.jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.parent = parent;
    }

    private void jbInit() throws Exception {
        this.setResizable(false);
        this.addWindowListener(new FDessin_this_windowAdapter(this));
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(new Dimension(700, 683));
        this.setLocation((screenSize.width - 700) / 2, (screenSize.height - 683) / 2);
        CastorMain grandParent = (CastorMain)this.parent.getParent();
        this.setIconImage(this.getToolkit().getImage(this.getClass().getResource(grandParent.getICONE())));
    }

    void this_windowClosing(WindowEvent e) {
        super.setVisible(false);
        this.dispose();
        this.parent.setVisible(true);
    }

    public void setVisible(boolean b) {
        this.toFront();
        super.setVisible(b);
    }
}

