/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Donnees.Donnee;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;

public class MRemblai {
    private String nomMat = "";
    private Donnee cohesion = new Donnee("Cohesion");
    private double defautCohesion = this.cohesion.getDefaut();
    private double minCohesion = this.cohesion.getMin();
    private double maxCohesion = this.cohesion.getMax();
    private Donnee phi = new Donnee("AngleFrottementInterne");
    private double defautPhi = this.phi.getDefaut();
    private double minPhi = this.phi.getMin();
    private double maxPhi = this.phi.getMax();
    private Donnee deltaSolParem = new Donnee("AngleFrottementSolParement");
    private double defautDeltaSolParem = this.deltaSolParem.getDefaut();
    private double minDeltaSolParem = this.deltaSolParem.getMin();
    private double maxDeltaSolParem = this.deltaSolParem.getMax();
    private Donnee gamma = new Donnee("PoidsVolumique");
    private double defautGamma = this.gamma.getDefaut();
    private double minGamma = this.gamma.getMin();
    private double maxGamma = this.gamma.getMax();
    private Donnee gammaSat = new Donnee("PoidsVolumiqueSolSat");
    private double defautGammaSat = this.gammaSat.getDefaut();
    private double minGammaSat = this.gammaSat.getMin();
    private double maxGammaSat = this.gammaSat.getMax();

    public MRemblai() {
    }

    public MRemblai(String nom, double cohesion, double phi, double deltaSolParem, double gamma, double gammaSat) {
        this.nomMat = nom;
        this.cohesion.setValeur(cohesion);
        this.phi.setValeur(phi);
        this.deltaSolParem.setValeur(deltaSolParem);
        this.gamma.setValeur(gamma);
        this.gammaSat.setValeur(gammaSat);
    }

    public Hashtable getValues() {
        Hashtable<String, Object> h = new Hashtable<String, Object>();
        h.put("Nom", this.nomMat);
        h.put("Coh\u00e9sion", new Double(this.cohesion.getValeur()));
        h.put("Phi", new Double(this.phi.getValeur()));
        h.put("Delta sol parement", new Double(this.deltaSolParem.getValeur()));
        h.put("Gamma", new Double(this.gamma.getValeur()));
        h.put("Gamma saturation", new Double(this.gammaSat.getValeur()));
        return h;
    }

    public void setValues(Hashtable h) {
        try {
            this.nomMat = h.get("Nom").toString();
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Coh\u00e9sion");
            this.cohesion.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Phi");
            this.phi.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Delta sol parement");
            this.deltaSolParem.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Gamma");
            this.gamma.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Gamma saturation");
            this.gammaSat.setValeur(val);
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof MRemblai) {
            MRemblai m = (MRemblai)obj;
            return m.getCohesion() == this.getCohesion() && m.getDeltaSolParem() == this.getDeltaSolParem() && m.getGamma() == this.getGamma() && m.getGammaSat() == this.getGammaSat() && m.getPhi() == this.getPhi();
        }
        return false;
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) throws IOException, ClassNotFoundException {
        MRemblai leSol = (MRemblai)d.readObject();
        this.setValues(leSol.getValues());
    }

    public String getNom() {
        return this.nomMat;
    }

    public double getCohesion() {
        return this.cohesion.getValeur();
    }

    public double getPhi() {
        return this.phi.getValeur();
    }

    public double getDeltaSolParem() {
        return this.deltaSolParem.getValeur();
    }

    public double getGamma() {
        return this.gamma.getValeur();
    }

    public double getGammaSat() {
        return this.gammaSat.getValeur();
    }

    public double getDefautCohesion() {
        return this.defautCohesion;
    }

    public double getDefautPhi() {
        return this.defautPhi;
    }

    public double getDefautDeltaSolParem() {
        return this.defautDeltaSolParem;
    }

    public double getDefautGamma() {
        return this.defautGamma;
    }

    public double getDefautGammaSat() {
        return this.defautGammaSat;
    }

    public double getMaxCohesion() {
        return this.maxCohesion;
    }

    public double getMaxPhi() {
        return this.maxPhi;
    }

    public double getMaxDeltaSolParem() {
        return this.maxDeltaSolParem;
    }

    public double getMaxGamma() {
        return this.maxGamma;
    }

    public double getMaxGammaSat() {
        return this.maxGammaSat;
    }

    public double getMinCohesion() {
        return this.minCohesion;
    }

    public double getMinPhi() {
        return this.minPhi;
    }

    public double getMinDeltaSolParem() {
        return this.minDeltaSolParem;
    }

    public double getMinGamma() {
        return this.minGamma;
    }

    public double getMinGammaSat() {
        return this.minGammaSat;
    }

    public void setNom(String nomMat) {
        this.nomMat = nomMat;
    }

    public void setCohesion(double cohesion) {
        this.cohesion.setValeur(cohesion);
    }

    public void setPhi(double phi) {
        this.phi.setValeur(phi);
    }

    public void setDeltaSolParem(double deltaSolParem) {
        this.deltaSolParem.setValeur(deltaSolParem);
    }

    public void setGamma(double gamma) {
        this.gamma.setValeur(gamma);
    }

    public void setGammaSat(double gammaSat) {
        this.gammaSat.setValeur(gammaSat);
    }
}

