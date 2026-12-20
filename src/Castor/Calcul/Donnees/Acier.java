/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Donnees.Donnee;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;

public class Acier {
    private Donnee enrobage = new Donnee("Enrobage");
    private double defautEnrobage = this.enrobage.getDefaut();
    private double minEnrobage = this.enrobage.getMin();
    private double maxEnrobage = this.enrobage.getMax();
    private Donnee elasticiteFe = new Donnee("ElasticiteFe");
    private double defautElasticiteFe = this.elasticiteFe.getDefaut();
    private double minElasticiteFe = this.elasticiteFe.getMin();
    private double maxElasticiteFe = this.elasticiteFe.getMax();
    private Donnee poidsVolumique = new Donnee("PVAcier");
    private double defautPVAcier = this.poidsVolumique.getDefaut();
    private double minPVAcier = this.poidsVolumique.getMin();
    private double maxPVAcier = this.poidsVolumique.getMax();
    private int etatSurface = 1;
    public static final int RONDLISSE = 0;
    public static final int HAUTEADHERENCE = 1;
    private int DiamHAEC2 = 0;
    public static final int HA16 = 0;
    public static final int HA25 = 1;
    public static final int HA32 = 2;

    public Hashtable getValues() {
        Hashtable<String, Number> h = new Hashtable<String, Number>();
        h.put("Poids volumique", new Double(this.poidsVolumique.getValeur()));
        h.put("Enrobage", new Double(this.enrobage.getValeur()));
        h.put("Elasticit\u00e9 fer", new Double(this.elasticiteFe.getValeur()));
        h.put("Etat de surface", new Integer(this.etatSurface));
        h.put("Diam\u00e8tre", new Integer(this.DiamHAEC2));
        return h;
    }

    public void setValues(Hashtable h) {
        double val2;
        try {
            val2 = (Double)h.get("Poids volumique");
            this.poidsVolumique.setValeur(val2);
        }
        catch (NullPointerException val2) {
            // empty catch block
        }
        try {
            val2 = (Double)h.get("Enrobage");
            this.enrobage.setValeur(val2);
        }
        catch (NullPointerException val3) {
            // empty catch block
        }
        try {
            double val4 = (Double)h.get("Elasticit\u00e9 fer");
            this.elasticiteFe.setValeur(val4);
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.etatSurface = (Integer)h.get("Etat de surface");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.DiamHAEC2 = (Integer)h.get("Diam\u00e8tre");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
    }

    public double getEnrobage() {
        return this.enrobage.getValeur();
    }

    public double getElasticiteFe() {
        return this.elasticiteFe.getValeur();
    }

    public double getPoidsVolumique() {
        return this.poidsVolumique.getValeur();
    }

    public int getEtatSurface() {
        return this.etatSurface;
    }

    public int getDiamHAEC2() {
        return this.DiamHAEC2;
    }

    public void setElasticiteFe(double elasticiteFe) {
        this.elasticiteFe.setValeur(elasticiteFe);
    }

    public void setEnrobage(double enrobage) {
        this.enrobage.setValeur(enrobage);
    }

    public void setEtatSurface(int EtatSurface) {
        this.etatSurface = EtatSurface;
    }

    public void setDiamHAEC2(int DiamHAEC2) {
        this.DiamHAEC2 = DiamHAEC2;
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) throws IOException, ClassNotFoundException {
        Acier lAcier = (Acier)d.readObject();
        this.setValues(lAcier.getValues());
    }

    public double getDefautElasticiteFe() {
        return this.defautElasticiteFe;
    }

    public double getDefautPVAcier() {
        return this.defautPVAcier;
    }

    public double getMaxElasticiteFe() {
        return this.maxElasticiteFe;
    }

    public double getMaxPVAcier() {
        return this.maxPVAcier;
    }

    public double getMinElasticiteFe() {
        return this.minElasticiteFe;
    }

    public double getMinPVAcier() {
        return this.minPVAcier;
    }

    public double getDefautEnrobage() {
        return this.defautEnrobage;
    }

    public double getMaxEnrobage() {
        return this.maxEnrobage;
    }

    public double getMinEnrobage() {
        return this.minEnrobage;
    }
}

