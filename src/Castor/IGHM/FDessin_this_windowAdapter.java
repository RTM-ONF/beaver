/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.IGHM.FDessin;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class FDessin_this_windowAdapter
extends WindowAdapter {
    FDessin adaptee;

    FDessin_this_windowAdapter(FDessin adaptee) {
        this.adaptee = adaptee;
    }

    public void windowClosing(WindowEvent e) {
        this.adaptee.this_windowClosing(e);
    }
}

