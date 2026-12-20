/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.IGHM.DFondation;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class DFondation_jLabel1_mouseAdapter
extends MouseAdapter {
    DFondation adaptee;

    DFondation_jLabel1_mouseAdapter(DFondation adaptee) {
        this.adaptee = adaptee;
    }

    public void mouseClicked(MouseEvent e) {
        this.adaptee.jLabel1_mouseClicked(e);
    }

    public void mouseEntered(MouseEvent e) {
        this.adaptee.jLabel1_mouseEntered(e);
    }

    public void mouseExited(MouseEvent e) {
        this.adaptee.jLabel1_mouseExited(e);
    }
}

