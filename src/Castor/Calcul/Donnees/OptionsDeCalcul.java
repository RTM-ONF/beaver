/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;

public class OptionsDeCalcul {
    public static final int CHOIX1 = 1;
    public static final int CHOIX2 = 2;
    public static final int CHOIX3 = 3;
    public static final int LIBRE = 4;
    public static final int EAU = 100;
    public static final int LAVE = 101;
    public static final int FASC62 = 200;
    public static final int FASC62_BARRAGE_CORRECTION = 201;
    public static final int EX_BAPOLEX = 202;
    public static final int COMMUNES = 300;
    public static final int DIFFERENTES = 301;
    public static final int BAEL = 400;
    public static final int EUROCODE = 401;
    private int typeLiquide = 100;
    private int donneesFondations = 300;
    private int donneesMRemblai = 300;
    private int typeCalculSE = 200;
    private int typeCalculSI = 400;
    private int choixPosResultante = 1;
    private double rapportMaxAdmissibleSigmaMaxMin = 0.0;
    private double ratioRequisSolComprimeFondation = 0.0;
    private double abcisseXInf = 0.0;
    private double abcisseXSup = 0.0;
    private double abcisseEInf = 0.0;
    private double abcisseESup = 0.0;

    public double calculerXInf(double valeurRatio, double lBaseSemelle) {
        return valeurRatio * lBaseSemelle / 300.0;
    }

    public double calculerXSup(double valeurRatio, double lBaseSemelle) {
        return (1.0 - valeurRatio / 300.0) * lBaseSemelle;
    }

    public int getTypeLiquide() {
        return this.typeLiquide;
    }

    public int getTypeCalculSE() {
        return this.typeCalculSE;
    }

    public int getTypeCalculSI() {
        return this.typeCalculSI;
    }

    public double getRapportMaxAdmissibleSigmaMaxMin() {
        return this.rapportMaxAdmissibleSigmaMaxMin;
    }

    public double getRatioRequisSolComprimeFondation() {
        return this.ratioRequisSolComprimeFondation;
    }

    public int getDonneesMRemblai() {
        return this.donneesMRemblai;
    }

    public int getDonneesFondations() {
        return this.donneesFondations;
    }

    public int getChoixPosResultante() {
        return this.choixPosResultante;
    }

    public void setChoixPosResultante(int choixPosResultante) {
        this.choixPosResultante = choixPosResultante;
    }

    public void setDonneesFondations(int donneesFondations) {
        this.donneesFondations = donneesFondations;
    }

    public void setDonneesMRemblai(int donneesMRemblai) {
        this.donneesMRemblai = donneesMRemblai;
    }

    public void setRapportMaxAdmissibleSigmaMaxMin(double rapportMaxAdmissibleSigmaMaxMin) {
        this.rapportMaxAdmissibleSigmaMaxMin = rapportMaxAdmissibleSigmaMaxMin;
    }

    public void setRatioRequisSolComprimeFondation(double ratioRequisSolComprimeFondation) {
        this.ratioRequisSolComprimeFondation = ratioRequisSolComprimeFondation;
    }

    public void setTypeCalculSE(int typeCalculSE) {
        this.typeCalculSE = typeCalculSE;
    }

    public void setTypeCalculSI(int typeCalculSI) {
        this.typeCalculSI = typeCalculSI;
    }

    public void setTypeLiquide(int typeLiquide) {
        this.typeLiquide = typeLiquide;
    }

    public Hashtable getValues() {
        Hashtable<String, Number> h = new Hashtable<String, Number>();
        h.put("typeLiquide", new Integer(this.typeLiquide));
        h.put("Donnees fondations", new Integer(this.donneesFondations));
        h.put("Donnees materiau de remblai", new Integer(this.donneesMRemblai));
        h.put("typeCalculSE", new Integer(this.typeCalculSE));
        h.put("typeCalculSI", new Integer(this.typeCalculSI));
        h.put("rapportMaxAdmissibleSigmaMaxMin", new Double(this.rapportMaxAdmissibleSigmaMaxMin));
        h.put("ratioRequisSolComprimeFondation", new Double(this.ratioRequisSolComprimeFondation));
        h.put("XInf", new Double(this.abcisseXInf));
        h.put("XSup", new Double(this.abcisseXSup));
        h.put("eInf", new Double(this.abcisseEInf));
        h.put("eSup", new Double(this.abcisseESup));
        return h;
    }

    public void setValues(Hashtable h) {
        try {
            this.typeLiquide = (Integer)h.get("typeLiquide");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.donneesFondations = (Integer)h.get("Donnees fondations");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.donneesMRemblai = (Integer)h.get("Donnees materiau de remblai");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.typeCalculSE = (Integer)h.get("typeCalculSE");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.typeCalculSI = (Integer)h.get("typeCalculSI");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.rapportMaxAdmissibleSigmaMaxMin = (Double)h.get("rapportMaxAdmissibleSigmaMaxMin");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.ratioRequisSolComprimeFondation = (Double)h.get("ratioRequisSolComprimeFondation");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.abcisseXInf = (Double)h.get("XInf");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.abcisseXSup = (Double)h.get("XSup");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.abcisseEInf = (Double)h.get("eInf");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.abcisseESup = (Double)h.get("eSup");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
    }

    public String getOptionsStabExt() {
        return "<P>Justification de la stabilit\u00e9 externe: " + this.toString(this.typeCalculSE) + "</P>";
    }

    public String getOptionsStabInt() {
        String lStr = this.typeCalculSI == 400 ? "<P>Justification de la stabilit\u00e9 interne: " + this.toString(this.typeCalculSI) + " 99</P>" : "<P>Justification de la stabilit\u00e9 interne: " + this.toString(this.typeCalculSI) + "</P>";
        return lStr;
    }

    public String getTypeFondations() {
        if (this.donneesFondations == 300) {
            return "Communes";
        }
        return "Diff\u00e9rentes";
    }

    public String getTypeMateriaux() {
        if (this.donneesMRemblai == 300) {
            return "Communes";
        }
        return "Diff\u00e9rentes";
    }

    public String getDonnees(boolean avecInterne) {
        String s = "";
        s = String.valueOf(s) + "<p>Donn\u00e9es de fondation: " + this.getTypeFondations() + "</p>";
        s = String.valueOf(s) + "<p>Donn\u00e9es de materiau de remblai: " + this.getTypeMateriaux() + "</p>";
        s = String.valueOf(s) + this.getOptionsStabExt();
        if (avecInterne) {
            s = String.valueOf(s) + this.getOptionsStabInt();
        }
        if (this.typeCalculSE != 200) {
            s = String.valueOf(s) + "<p>Position de la r\u00e9sultante / Pourcentage de semelle comprim\u00e9e: </p>" + this.toString(this.choixPosResultante) + "</p>";
        }
        if (this.choixPosResultante == 4) {
            s = String.valueOf(s) + "<p>" + this.abcisseXInf + " &lt; Abscisse &lt; " + this.abcisseXSup + "</p>";
            s = String.valueOf(s) + "<p>" + this.abcisseEInf + " &lt; Excentricit\u00e9 &lt; " + this.abcisseESup + "</p>";
            s = String.valueOf(s) + "<p>" + this.ratioRequisSolComprimeFondation + "% semelle comprim\u00e9e</p>";
        }
        if (this.ratioRequisSolComprimeFondation == 100.0 && this.typeCalculSE == 201 && this.rapportMaxAdmissibleSigmaMaxMin != 0.0) {
            s = String.valueOf(s) + "<p> &#963<SUB>max</SUB> / &#963<SUB>min</SUB> maximum admissible: " + this.rapportMaxAdmissibleSigmaMaxMin + "</p>";
        }
        return s;
    }

    public String toString(int valeurConstante) {
        String s;
        switch (valeurConstante) {
            case 1: {
                s = "<p>B/4 &lt; Abscisse &lt; 3B/4,-B/4 &lt; Excentricit\u00e9 &lt; B/4, 75% semelle comprim\u00e9e</p>";
                break;
            }
            case 2: {
                s = "<p>4B/15 &lt; Abscisse &lt; 11B/15,-7B/30 &lt; Excentricit\u00e9 &lt; 7B/30, 80% semelle comprim\u00e9e</p>";
                break;
            }
            case 3: {
                s = "B/3 &lt; Abscisse &lt; 2B/3,-B/6 &lt; Excentricit\u00e9 &lt; B/6, 100% semelle comprim\u00e9e</p>";
                break;
            }
            case 4: {
                s = "LIBRE";
                break;
            }
            case 100: {
                s = "EAU";
                break;
            }
            case 101: {
                s = "LAVE";
                break;
            }
            case 202: {
                s = "Ex_Bapolex";
                break;
            }
            case 200: {
                s = "Fascicule 62";
                break;
            }
            case 201: {
                s = "Fascicule 62 adapt\u00e9";
                break;
            }
            case 300: {
                s = "Communes";
                break;
            }
            case 301: {
                s = "Diff\u00e9rentes";
                break;
            }
            case 400: {
                s = "BAEL";
                break;
            }
            case 401: {
                s = "EUROCODE";
                break;
            }
            default: {
                s = "La valeur " + valeurConstante + " n'a pas de correspondance .";
            }
        }
        return s;
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) throws IOException, ClassNotFoundException {
        OptionsDeCalcul options = (OptionsDeCalcul)d.readObject();
        this.setValues(options.getValues());
    }

    public double getAbcisseEInf() {
        return this.abcisseEInf;
    }

    public double getAbcisseESup() {
        return this.abcisseESup;
    }

    public double getAbcisseXInf() {
        return this.abcisseXInf;
    }

    public double getAbcisseXSup() {
        return this.abcisseXSup;
    }

    public void setAbcisseXSup(double abcisseXSup) {
        this.abcisseXSup = abcisseXSup;
    }

    public void setAbcisseXInf(double abcisseXInf) {
        this.abcisseXInf = abcisseXInf;
    }

    public void setAbcisseESup(double abcisseESup) {
        this.abcisseESup = abcisseESup;
    }

    public void setAbcisseEInf(double abcisseEInf) {
        this.abcisseEInf = abcisseEInf;
    }
}

