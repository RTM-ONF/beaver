/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.Donnee;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.SousPression;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;
import java.util.TreeMap;

public class CasDeCharge {
    public static final int DURABLE = 0;
    public static final int TRANSITOIRE = 1;
    public static final int ACCIDENTELLE = 2;
    public static final int EN_COURS_DE_CONSTRUCTION = 3;
    private String choixTheoriePoussee = "Rankine";
    private boolean verifELUMobSol = false;
    private boolean verifELSMobSol = true;
    private boolean verifELUGlissement = false;
    private boolean verifELURenversement = false;
    private boolean verifELSDecompSol = true;
    private String nom = "";
    private int situation = 0;
    private Donnee penteAtAmont = new Donnee("PenteAtAmont");
    private double defautPenteAtAmont = this.penteAtAmont.getDefaut();
    private double minPenteAtAmont = this.penteAtAmont.getMin();
    private double maxPenteAtAmont = this.penteAtAmont.getMax();
    private Donnee hautAtAmont = new Donnee("HAtAmont");
    private double defautHAtAmont = this.hautAtAmont.getDefaut();
    private double minHAtAmont = this.hautAtAmont.getMin();
    private double maxHAtAmont = this.hautAtAmont.getMax();
    private MRemblai leSol = new MRemblai();
    private Fondation laFondation = new Fondation();
    private Donnee hautEcoul = new Donnee("HEcoul");
    private double defautHEcoul = this.hautEcoul.getDefaut();
    private double minHEcoul = this.hautEcoul.getMin();
    private double maxHEcoul = this.hautEcoul.getMax();
    private Donnee coeffChoc = new Donnee("CoeffChoc");
    private double defautCoeffChoc = this.coeffChoc.getDefaut();
    private double minCoeffChoc = this.coeffChoc.getMin();
    private double maxCoeffChoc = this.coeffChoc.getMax();
    private Donnee poidsVolEcoul = new Donnee("PVEcoul");
    private double defautPVEcoul = this.poidsVolEcoul.getDefaut();
    private double minPVEcoul = this.poidsVolEcoul.getMin();
    private double maxPVEcoul = this.poidsVolEcoul.getMax();
    private boolean typeEcoulement = true;
    private boolean dejaugeage = false;
    private boolean sousPressionDefinie = false;
    public static final int SAISIE = 0;
    public static final int CALCULEE = 1;
    private int sousPressionCalcSais = 1;
    private SousPression laSousPression = new SousPression();

    public Hashtable getValues() {
        Hashtable<String, Object> h = new Hashtable<String, Object>();
        h.put("Nom", new String(this.nom));
        h.put("Situation", new Integer(this.situation));
        try {
            h.put("Pente atterrissement amont", new Double(this.penteAtAmont.getValeur()));
        }
        catch (NullPointerException e) {
            h.put("Pente atterrissement amont", new Double(0.0));
        }
        try {
            h.put("Hauteur atterrissement amont", new Double(this.hautAtAmont.getValeur()));
        }
        catch (NullPointerException e) {
            h.put("Hauteur atterrissement amont", new Double(0.0));
        }
        try {
            h.put("Materiau de remblai", this.leSol);
        }
        catch (NullPointerException e) {
            h.put("Materiau de remblai", new MRemblai());
        }
        try {
            h.put("Fondation", this.laFondation);
        }
        catch (NullPointerException e) {
            h.put("Fondation", new Fondation());
        }
        try {
            h.put("Hauteur ecoulement", new Double(this.hautEcoul.getValeur()));
        }
        catch (NullPointerException e) {
            h.put("Hauteur ecoulement", new Double(0.0));
        }
        try {
            h.put("Coefficient choc", new Double(this.coeffChoc.getValeur()));
        }
        catch (NullPointerException e) {
            h.put("Coefficient choc", new Double(0.0));
        }
        try {
            h.put("Poids volumique ecoulement", new Double(this.poidsVolEcoul.getValeur()));
        }
        catch (NullPointerException e) {
            h.put("Poids volumique ecoulement", new Double(0.0));
        }
        try {
            h.put("Type ecoulement", new Boolean(this.typeEcoulement));
        }
        catch (NullPointerException e) {
            h.put("Type ecoulement", new Boolean(true));
        }
        try {
            h.put("Dejaugeage", new Boolean(this.dejaugeage));
        }
        catch (NullPointerException e) {
            h.put("Dejaugeage", new Boolean(true));
        }
        try {
            h.put("Sous-pression definie", new Boolean(this.sousPressionDefinie));
        }
        catch (NullPointerException e) {
            h.put("Sous-pression definie", new Boolean(false));
        }
        try {
            h.put("Sous-pression", this.laSousPression);
        }
        catch (NullPointerException e) {
            h.put("Sous-pression", new SousPression());
        }
        try {
            h.put("verifELSMobSol", new Boolean(this.verifELSMobSol));
        }
        catch (NullPointerException e) {
            h.put("verifELSMobSol", new Boolean(false));
        }
        try {
            h.put("verifELUMobSol", new Boolean(this.verifELUMobSol));
        }
        catch (NullPointerException e) {
            h.put("verifELUMobSol", new Boolean(false));
        }
        try {
            h.put("verifELUGlissement", new Boolean(this.verifELUGlissement));
        }
        catch (NullPointerException e) {
            h.put("verifELUGlissement", new Boolean(false));
        }
        try {
            h.put("verifELURenversement", new Boolean(this.verifELURenversement));
        }
        catch (NullPointerException e) {
            h.put("verifELURenversement", new Boolean(false));
        }
        try {
            h.put("verifELSDecompSol", new Boolean(this.verifELSDecompSol));
        }
        catch (NullPointerException e) {
            h.put("verifELSDecompSol", new Boolean(false));
        }
        return h;
    }

    public void setValues(Hashtable h) {
        try {
            this.nom = String.valueOf(h.get("Nom"));
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.situation = (Integer)h.get("Situation");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Pente atterrissement amont");
            this.penteAtAmont.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Hauteur atterrissement amont");
            this.hautAtAmont.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            this.leSol = (MRemblai)h.get("Materiau de remblai");
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            this.laFondation = (Fondation)h.get("Fondation");
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Hauteur ecoulement");
            this.hautEcoul.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Poids volumique ecoulement");
            this.poidsVolEcoul.setValeur(val);
        }
        catch (NullPointerException val) {
            // empty catch block
        }
        try {
            double val = (Double)h.get("Coefficient choc");
            this.coeffChoc.setValeur(val);
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.typeEcoulement = (Boolean)h.get("Type ecoulement");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.dejaugeage = (Boolean)h.get("Dejaugeage");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.sousPressionDefinie = (Boolean)h.get("Sous-pression definie");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.laSousPression = (SousPression)h.get("Sous-pression");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.verifELUMobSol = (Boolean)h.get("verifELUMobSol");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.verifELSMobSol = (Boolean)h.get("verifELSMobSol");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.verifELUGlissement = (Boolean)h.get("verifELUGlissement");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.verifELURenversement = (Boolean)h.get("verifELURenversement");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.verifELSDecompSol = (Boolean)h.get("verifELSDecompSol");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) throws IOException, ClassNotFoundException {
        CasDeCharge leCasDeCharge = (CasDeCharge)d.readObject();
        this.setValues(leCasDeCharge.getValues());
    }

    public String toString() {
        String s;
        switch (this.situation) {
            case 0: {
                s = "DURABLE";
                break;
            }
            case 1: {
                s = "TRANSITOIRE";
                break;
            }
            case 2: {
                s = "ACCIDENTELLE";
                break;
            }
            case 3: {
                s = "EN COURS DE CONSTRUCTION";
                break;
            }
            default: {
                s = "code de situation erron\u00e9";
            }
        }
        return s;
    }

    public void miseAJourResultats(StabiliteExterne laStabExt) {
        TreeMap leResDetaille = laStabExt.getResDetailleELUMobSol();
        this.setVerifELUMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
        leResDetaille = laStabExt.getResDetailleELURenversement();
        this.setVerifELURenversement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
        leResDetaille = laStabExt.getResDetailleELUGlissement();
        this.setVerifELUGlissement((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
        if (this.getSituation() == 0 || this.getSituation() == 1 || this.getSituation() == 3 && this.isTypeEcoulement()) {
            leResDetaille = laStabExt.getResDetailleELSDecompSol();
            this.setVerifELSDecompSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
            leResDetaille = laStabExt.getResDetailleELSMobSol();
            this.setVerifELSMobSol((Boolean)leResDetaille.get("Verification de l'etat d'equilibre"));
        }
    }

    public String getNom() {
        return this.nom;
    }

    public int getSituation() {
        return this.situation;
    }

    public double getPenteAtAmont() {
        return this.penteAtAmont.getValeur();
    }

    public MRemblai getLeSol() {
        return this.leSol;
    }

    public Fondation getLaFondation() {
        return this.laFondation;
    }

    public double getCoeffChoc() {
        return this.coeffChoc.getValeur();
    }

    public SousPression getSousPression() {
        return this.laSousPression;
    }

    public double getDefautCoeffChoc() {
        return this.defautCoeffChoc;
    }

    public double getDefautHAtAmont() {
        return this.defautHAtAmont;
    }

    public double getDefautHEcoul() {
        return this.defautHEcoul;
    }

    public double getDefautPenteAtAmont() {
        return this.defautPenteAtAmont;
    }

    public double getDefautPVEcoul() {
        return this.defautPVEcoul;
    }

    public double getMaxCoeffChoc() {
        return this.maxCoeffChoc;
    }

    public double getMaxHAtAmont() {
        return this.maxHAtAmont;
    }

    public double getMaxHEcoul() {
        return this.maxHEcoul;
    }

    public double getMaxPenteAtAmont() {
        return this.maxPenteAtAmont;
    }

    public double getMaxPVEcoul() {
        return this.maxPVEcoul;
    }

    public double getMinCoeffChoc() {
        return this.minCoeffChoc;
    }

    public double getMinHAtAmont() {
        return this.minHAtAmont;
    }

    public double getMinHEcoul() {
        return this.minHEcoul;
    }

    public double getMinPenteAtAmont() {
        return this.minPenteAtAmont;
    }

    public double getMinPVEcoul() {
        return this.minPVEcoul;
    }

    public boolean isDejaugeage() {
        return this.dejaugeage;
    }

    public boolean isSousPressionDefinie() {
        return this.sousPressionDefinie;
    }

    public boolean isTypeEcoulement() {
        return this.typeEcoulement;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setLaFondation(Fondation laFondation) {
        this.laFondation = laFondation;
    }

    public void setSousPressionDefinie(boolean sousPressionDefinie) {
        this.sousPressionDefinie = sousPressionDefinie;
    }

    public void setSousPression(SousPression laSousPression) {
        this.laSousPression = laSousPression;
    }

    public void setLeSol(MRemblai leSol) {
        this.leSol = leSol;
    }

    public void setPenteAtAmont(double PenteAtAmont) {
        this.penteAtAmont.setValeur(PenteAtAmont);
    }

    public void setSituation(int situation) {
        this.situation = situation;
    }

    public void setTypeEcoulement(boolean TypeEcoulement) {
        this.typeEcoulement = TypeEcoulement;
    }

    public boolean getTypeEcoulement() {
        return this.typeEcoulement;
    }

    public void setDejaugeage(boolean dejaugeage) {
        this.dejaugeage = dejaugeage;
    }

    public void setCoeffChoc(double coeffChoc) {
        this.coeffChoc.setValeur(coeffChoc);
    }

    public boolean isVerifELSDecompSol() {
        return this.verifELSDecompSol;
    }

    public boolean isVerifELSMobSol() {
        return this.verifELSMobSol;
    }

    public boolean isVerifELUGlissement() {
        return this.verifELUGlissement;
    }

    public boolean isVerifELUMobSol() {
        return this.verifELUMobSol;
    }

    public boolean isVerifELURenversement() {
        return this.verifELURenversement;
    }

    public void setVerifELSDecompSol(boolean verifELSDecompSol) {
        this.verifELSDecompSol = verifELSDecompSol;
    }

    public void setVerifELSMobSol(boolean verifELSMobSol) {
        this.verifELSMobSol = verifELSMobSol;
    }

    public void setVerifELUGlissement(boolean verifELUGlissement) {
        this.verifELUGlissement = verifELUGlissement;
    }

    public void setVerifELUMobSol(boolean verifELUMobSol) {
        this.verifELUMobSol = verifELUMobSol;
    }

    public void setVerifELURenversement(boolean verifELURenversement) {
        this.verifELURenversement = verifELURenversement;
    }

    public double getHautEcoul() {
        return this.hautEcoul.getValeur();
    }

    public double getPoidsVolEcoul() {
        return this.poidsVolEcoul.getValeur();
    }

    public double getHautAtAmont() {
        return this.hautAtAmont.getValeur();
    }

    public void setPoidsVolEcoul(double poidsVolEcoul) {
        this.poidsVolEcoul.setValeur(poidsVolEcoul);
    }

    public void setHautAtAmont(double hautAtAmont) {
        this.hautAtAmont.setValeur(hautAtAmont);
    }

    public void setHautEcoul(double hautEcoul) {
        this.hautEcoul.setValeur(hautEcoul);
    }

    public String getChoixTheoriePoussee() {
        return this.choixTheoriePoussee;
    }

    public void setChoixTheoriePoussee(String choixTheoriePoussee) {
        this.choixTheoriePoussee = choixTheoriePoussee;
    }

    public int getSousPressionCalcSais() {
        return this.sousPressionCalcSais;
    }

    public void setSousPressionCalcSais(int sousPressionCalcSais) {
        this.sousPressionCalcSais = sousPressionCalcSais;
    }
}

