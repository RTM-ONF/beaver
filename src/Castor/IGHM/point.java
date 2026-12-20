/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

public class point {
    private int abs = 0;
    private int ord = 0;

    public void setAbs(int x) {
        this.abs = x;
    }

    public void setOrd(int y) {
        this.ord = y;
    }

    public void setCoord(int x, int y) {
        this.abs = x;
        this.ord = y;
    }

    public int getAbs() {
        return this.abs;
    }

    public int getOrd() {
        return this.ord;
    }
}

