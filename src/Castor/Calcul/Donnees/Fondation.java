/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Donnees.Donnee;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;

public class Fondation {
    private String nomFond = "";
    private Donnee angleFrot = new Donnee("AngleFrottement");
    double defautAngleFrot = this.angleFrot.getDefaut();
    double minAngleFrot = this.angleFrot.getMin();
    double maxAngleFrot = this.angleFrot.getMax();
    private Donnee sigmaRupture = new Donnee("ContrainteRuptureSol");
    double defautSigmaRupture = this.sigmaRupture.getDefaut();
    double minSigmaRupture = this.sigmaRupture.getMin();
    double maxSigmaRupture = this.sigmaRupture.getMax();

    public Hashtable getValues() {
        Hashtable<String, Object> h = new Hashtable<String, Object>();
        h.put("Nom", this.nomFond);
        h.put("Angle frottement", new Double(this.angleFrot.getValeur()));
        h.put("Sigma rupture", new Double(this.sigmaRupture.getValeur()));
        return h;
    }

    public void setValues(Hashtable h) {
        try {
            this.nomFond = (String)h.get("Nom");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Angle frottement");
            this.angleFrot.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Sigma rupture");
            this.sigmaRupture.setValeur(val);
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) throws IOException, ClassNotFoundException {
        Fondation laFondation = (Fondation)d.readObject();
        this.setValues(laFondation.getValues());
    }

    public boolean equals(Object obj) {
        if (obj instanceof Fondation) {
            Fondation f = (Fondation)obj;
            return f.getAngleFrot() == this.getAngleFrot() && f.getSigmaRupture() == this.getSigmaRupture();
        }
        return false;
    }

    public String getNom() {
        return this.nomFond;
    }

    public double getSigmaRupture() {
        return this.sigmaRupture.getValeur();
    }

    public double getAngleFrot() {
        return this.angleFrot.getValeur();
    }

    public double getDefautSigmaRupture() {
        return this.defautSigmaRupture;
    }

    public double getDefautAngleFrot() {
        return this.defautAngleFrot;
    }

    public double getMaxSigmaRupture() {
        return this.maxSigmaRupture;
    }

    public double getMaxAngleFrot() {
        return this.maxAngleFrot;
    }

    public double getMinSigmaRupture() {
        return this.minSigmaRupture;
    }

    public double getMinAngleFrot() {
        return this.minAngleFrot;
    }

    public void setNom(String noFond) {
        this.nomFond = noFond;
    }

    public void setSigmaRupture(double sigmaRupture) {
        this.sigmaRupture.setValeur(sigmaRupture);
    }

    public void setAngleFrot(double angleFrot) {
        this.angleFrot.setValeur(angleFrot);
    }
}

