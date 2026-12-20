/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Donnees.Donnee;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;

public class SousPression {
    private Donnee pressionAmont = new Donnee("PressionAmont");
    private double defautPressionAmont = this.pressionAmont.getDefaut();
    private double minPressionAmont = this.pressionAmont.getMin();
    private double maxPressionAmont = this.pressionAmont.getMax();
    private Donnee pressionAval = new Donnee("PressionAval");
    private double defautPressionAval = this.pressionAval.getDefaut();
    private double minPressionAval = this.pressionAval.getMin();
    private double maxPressionAval = this.pressionAval.getMax();
    private static double poidsVolumique = 10.0;
    Donnee coeffSP = new Donnee("coeffSP");
    double defautCoeffSP = this.coeffSP.getDefaut();
    double minCoeffSP = this.coeffSP.getMin();
    double maxCoeffSP = this.coeffSP.getMax();
    Donnee hauteurAval = new Donnee("HauteurAval");
    double defautHauteurAval = this.hauteurAval.getDefaut();
    double minHauteurAval = this.hauteurAval.getMin();
    double maxHauteurAval = this.hauteurAval.getMax();
    Donnee nivEauAval = new Donnee("NivEauAval");
    double defautNivEauAval = this.nivEauAval.getDefaut();
    double minNivEauAval = this.nivEauAval.getMin();
    double maxNivEauAval = this.nivEauAval.getMax();
    public static final int METHODE1 = 1;
    public static final int METHODE2 = 2;
    private int methode = 1;

    public SousPression() {
        this.pressionAmont.setValeur(this.defautPressionAmont);
        this.pressionAval.setValeur(this.defautPressionAval);
        this.coeffSP.setValeur(this.defautCoeffSP);
        this.hauteurAval.setValeur(this.defautHauteurAval);
        this.nivEauAval.setValeur(this.defautNivEauAval);
    }

    public Hashtable getValues() {
        Hashtable<String, Double> h = new Hashtable<String, Double>();
        h.put("Pression amont", new Double(this.pressionAmont.getValeur()));
        h.put("Pression aval", new Double(this.pressionAval.getValeur()));
        return h;
    }

    public void setValues(Hashtable h) {
        double val;
        try {
            val = (Double)h.get("Pression amont");
            this.pressionAmont.setValeur(val);
        }
        catch (NullPointerException e) {
            this.pressionAmont.setValeur(0.0);
        }
        try {
            val = (Double)h.get("Pression aval");
            this.pressionAval.setValeur(val);
        }
        catch (NullPointerException e) {
            this.pressionAval.setValeur(0.0);
        }
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) throws IOException, ClassNotFoundException {
        SousPression laSousPression = (SousPression)d.readObject();
        this.setValues(laSousPression.getValues());
    }

    public void calculerSousPressions(double Coeff, double HauteurAtAmont, double HauteurAtAval, double NivAmont, double NivAval, int methode) {
        this.coeffSP.setValeur(Coeff);
        this.hauteurAval.setValeur(HauteurAtAval);
        this.nivEauAval.setValeur(NivAval);
        this.methode = methode;
        if (methode == 1) {
            this.pressionAmont.setValeur(Coeff * poidsVolumique * (HauteurAtAmont + NivAmont));
            this.pressionAval.setValeur(0.0);
        }
        if (methode == 2) {
            this.pressionAmont.setValeur(NivAmont * poidsVolumique + Coeff * poidsVolumique * HauteurAtAmont);
            this.pressionAval.setValeur(NivAval * poidsVolumique + Coeff * poidsVolumique * HauteurAtAval);
        }
    }

    public double getPressionAmont() {
        return this.pressionAmont.getValeur();
    }

    public double getPressionAval() {
        return this.pressionAval.getValeur();
    }

    public double getCoeffSP() {
        return this.coeffSP.getValeur();
    }

    public double getHauteurAval() {
        return this.hauteurAval.getValeur();
    }

    public double getNivEauAval() {
        return this.nivEauAval.getValeur();
    }

    public double getDefautPressionAmont() {
        return this.defautPressionAmont;
    }

    public double getDefautPressionAval() {
        return this.defautPressionAval;
    }

    public double getMaxPressionAmont() {
        return this.maxPressionAmont;
    }

    public double getMaxPressionAval() {
        return this.maxPressionAval;
    }

    public double getMinPressionAmont() {
        return this.minPressionAmont;
    }

    public double getMinPressionAval() {
        return this.minPressionAval;
    }

    public void setPressionAmont(double pressAmont) {
        this.pressionAmont.setValeur(pressAmont);
    }

    public void setPressionAval(double pressAval) {
        this.pressionAval.setValeur(pressAval);
    }

    public double getDefautCoeffSP() {
        return this.defautCoeffSP;
    }

    public double getDefautHauteurAval() {
        return this.defautHauteurAval;
    }

    public double getDefautNivEauAval() {
        return this.defautNivEauAval;
    }

    public double getMaxCoeffSP() {
        return this.maxCoeffSP;
    }

    public double getMaxHauteurAval() {
        return this.maxHauteurAval;
    }

    public double getMaxNivEauAval() {
        return this.maxNivEauAval;
    }

    public double getMinCoeffSP() {
        return this.minCoeffSP;
    }

    public double getMinHauteurAval() {
        return this.minHauteurAval;
    }

    public double getMinNivEauAval() {
        return this.minNivEauAval;
    }

    public int getMethode() {
        return this.methode;
    }

    public void setNivEauAval(double val) {
        this.nivEauAval.setValeur(val);
    }

    public void setHauteurAval(double val) {
        this.hauteurAval.setValeur(val);
    }

    public void setCoeffSP(double val) {
        this.coeffSP.setValeur(val);
    }

    public void setMethode(int methode) {
        this.methode = methode;
    }
}

