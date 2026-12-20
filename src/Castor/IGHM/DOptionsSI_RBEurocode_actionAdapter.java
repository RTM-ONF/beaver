/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.IGHM.DOptionsSI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class DOptionsSI_RBEurocode_actionAdapter
implements ActionListener {
    private DOptionsSI adaptee;

    DOptionsSI_RBEurocode_actionAdapter(DOptionsSI adaptee) {
        this.adaptee = adaptee;
    }

    public void actionPerformed(ActionEvent e) {
        this.adaptee.RBEurocode_actionPerformed(e);
    }
}

