/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.IGHM.DGeomPoids;
import java.awt.event.KeyEvent;

class KeyAdapter
extends java.awt.event.KeyAdapter {
    DGeomPoids adaptee;

    KeyAdapter(DGeomPoids adaptee) {
        this.adaptee = adaptee;
    }

    public void keyReleased(KeyEvent e) {
        this.adaptee.FieldE_keyReleased(e);
    }

    public void keyTyped(KeyEvent e) {
        this.adaptee.FieldE_keyTyped(e);
    }
}

