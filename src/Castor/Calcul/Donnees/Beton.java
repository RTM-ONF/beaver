/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Donnees.Donnee;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;

public class Beton {
    OptionsDeCalcul options = new OptionsDeCalcul();
    public int temp = this.options.getTypeCalculSI();
    private Donnee fc28 = new Donnee("fc28");
    private double defautfc28 = this.fc28.getDefaut();
    private double minfc28 = this.fc28.getMin();
    private double maxfc28 = this.fc28.getMax();
    private Donnee poidsVolumique = new Donnee("PVBeton");
    private double defautPVBeton = this.poidsVolumique.getDefaut();
    private double minPVBeton = this.poidsVolumique.getMin();
    private double maxPVBeton = this.poidsVolumique.getMax();
    private int typeFissuration = TRESPREJUDICIABLE;
    public static int PREJUDICIABLE = 0;
    public static int TRESPREJUDICIABLE = 1;

    public Beton() {
        try {
            this.jbInit();
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Hashtable getValues() {
        Hashtable<String, Number> h = new Hashtable<String, Number>();
        h.put("Poids volumique", new Double(this.poidsVolumique.getValeur()));
        h.put("Fc28", new Double(this.fc28.getValeur()));
        h.put("Type fissuration", new Integer(this.typeFissuration));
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
            val2 = (Double)h.get("Fc28");
            this.fc28.setValeur(val2);
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.typeFissuration = new Integer(h.get("Type fissuration").toString());
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
    }

    public double getFc28() {
        return this.fc28.getValeur();
    }

    public double getPoidsVolumique() {
        return this.poidsVolumique.getValeur();
    }

    public int getTypeFissuration() {
        return this.typeFissuration;
    }

    public void setPoidsVolumique(double poidsVolumique) {
        this.poidsVolumique.setValeur(poidsVolumique);
    }

    public void setTypeFissuration(int TypeFissuration) {
        this.typeFissuration = TypeFissuration;
    }

    public void setFc28(double fc28) {
        this.fc28.setValeur(fc28);
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) throws IOException, ClassNotFoundException {
        Beton leBeton = (Beton)d.readObject();
        this.setValues(leBeton.getValues());
    }

    public double getDefautfc28() {
        return this.defautfc28;
    }

    public double getDefautPVBeton() {
        return this.defautPVBeton;
    }

    public double getMaxfc28() {
        return this.maxfc28;
    }

    public double getMaxPVBeton() {
        return this.maxPVBeton;
    }

    public double getMinfc28() {
        return this.minfc28;
    }

    public double getMinPVBeton() {
        return this.minPVBeton;
    }

    private void jbInit() throws Exception {
    }
}

