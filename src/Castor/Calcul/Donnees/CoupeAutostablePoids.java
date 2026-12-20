/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.Donnee;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;

public class CoupeAutostablePoids
extends PlanDeCoupe {
    private Donnee epaisBeche = new Donnee("EpaisseurBeche");
    private double defautepaisBeche = this.epaisBeche.getDefaut();
    private double maxepaisBeche = this.epaisBeche.getMax();
    private double minepaisBeche = this.epaisBeche.getMin();
    private Donnee epaisCuvette = new Donnee("EpaisseurCuvette");
    private double defautepaisCuvette = this.epaisCuvette.getDefaut();
    private double maxepaisCuvette = this.epaisCuvette.getMax();
    private double minepaisCuvette = this.epaisCuvette.getMin();
    private Donnee epaisSemelle = new Donnee("EpaisseurSemelle");
    private double defautepaisSemelle = this.epaisSemelle.getDefaut();
    private double maxepaisSemelle = this.epaisSemelle.getMax();
    private double minepaisSemelle = this.epaisSemelle.getMin();
    private Donnee epaisVoile = new Donnee("EpaisseurSommet");
    private double defautEpaisVoile = this.epaisVoile.getDefaut();
    private double maxEpaisVoile = this.epaisVoile.getMax();
    private double minEpaisVoile = this.epaisVoile.getMin();
    private Donnee fruitAmont = new Donnee("FruitAmont");
    private double defautfruitAmont = this.fruitAmont.getDefaut();
    private double maxfruitAmont = this.fruitAmont.getMax();
    private double minfruitAmont = this.fruitAmont.getMin();
    private Donnee fruitAval = new Donnee("FruitAval");
    private double defautfruitAval = this.fruitAval.getDefaut();
    private double maxfruitAval = this.fruitAval.getMax();
    private double minfruitAval = this.fruitAval.getMin();
    private Donnee hautBeche = new Donnee("HauteurBeche");
    private double defauthautBeche = this.hautBeche.getDefaut();
    private double maxhautBeche = this.hautBeche.getMax();
    private double minhautBeche = this.hautBeche.getMin();
    private Donnee hautTotale = new Donnee("Hauteur");
    private double defauthautTotale = this.hautTotale.getDefaut();
    private double maxhautTotale = this.hautTotale.getMax();
    private double minhautTotale = this.hautTotale.getMin();
    private Donnee longBavolet = new Donnee("LongueurBavolet");
    private double defautlongBavolet = this.longBavolet.getDefaut();
    private double maxlongBavolet = this.longBavolet.getMax();
    private double minlongBavolet = this.longBavolet.getMin();
    private Donnee longCuvette = new Donnee("LongueurCuvette");
    private double defautlongCuvette = this.longCuvette.getDefaut();
    private double maxlongCuvette = this.longCuvette.getMax();
    private double minlongCuvette = this.longCuvette.getMin();
    private Donnee longTalon = new Donnee("LongueurTalon");
    private double defautlongTalon = this.longTalon.getDefaut();
    private double maxlongTalon = this.longTalon.getMax();
    private double minlongTalon = this.longTalon.getMin();
    private boolean typeCuvette = false;
    private double longBaseSemelle = 0.0;

    public CoupeAutostablePoids() {
        this.calculerLongBaseSemelle();
    }

    public CoupeAutostablePoids(String nom) {
        super(nom);
        this.calculerLongBaseSemelle();
    }

    public Hashtable getValues() {
        Hashtable h = super.getValues();
        h.put("Epaisseur b\u00e8che", new Double(this.epaisBeche.getValeur()));
        h.put("Epaisseur cuvette", new Double(this.epaisCuvette.getValeur()));
        h.put("Epaisseur semelle", new Double(this.epaisSemelle.getValeur()));
        h.put("Epaisseur voile", new Double(this.epaisVoile.getValeur()));
        h.put("Fruit amont", new Double(this.fruitAmont.getValeur()));
        h.put("Fruit aval", new Double(this.fruitAval.getValeur()));
        h.put("Hauteur b\u00e8che", new Double(this.hautBeche.getValeur()));
        h.put("Hauteur totale", new Double(this.hautTotale.getValeur()));
        h.put("Longueur bavolet", new Double(this.longBavolet.getValeur()));
        h.put("Longueur cuvette", new Double(this.longCuvette.getValeur()));
        h.put("Longueur talon", new Double(this.longTalon.getValeur()));
        h.put("Type cuvette", new Boolean(this.typeCuvette));
        return h;
    }

    public void setValues(Hashtable h) {
        double val2;
        super.setValues(h);
        try {
            val2 = (Double)h.get("Epaisseur b\u00e8che");
            this.epaisBeche.setValeur(val2);
        }
        catch (NullPointerException val2) {
            // empty catch block
        }
        try {
            val2 = (Double)h.get("Epaisseur cuvette");
            this.epaisCuvette.setValeur(val2);
        }
        catch (NullPointerException val3) {
            // empty catch block
        }
        try {
            double val4 = (Double)h.get("Epaisseur semelle");
            this.epaisSemelle.setValeur(val4);
        }
        catch (NullPointerException val4) {
            // empty catch block
        }
        try {
            double val5 = (Double)h.get("Epaisseur voile");
            this.epaisVoile.setValeur(val5);
        }
        catch (NullPointerException val5) {
            // empty catch block
        }
        try {
            double val6 = (Double)h.get("Fruit amont");
            this.fruitAmont.setValeur(val6);
        }
        catch (NullPointerException val6) {
            // empty catch block
        }
        try {
            double val7 = (Double)h.get("Fruit aval");
            this.fruitAval.setValeur(val7);
        }
        catch (NullPointerException val7) {
            // empty catch block
        }
        try {
            double val8 = (Double)h.get("Hauteur b\u00e8che");
            this.hautBeche.setValeur(val8);
        }
        catch (NullPointerException val8) {
            // empty catch block
        }
        try {
            double val9 = (Double)h.get("Hauteur totale");
            this.hautTotale.setValeur(val9);
        }
        catch (NullPointerException val9) {
            // empty catch block
        }
        try {
            double val10 = (Double)h.get("Longueur bavolet");
            this.longBavolet.setValeur(val10);
        }
        catch (NullPointerException val10) {
            // empty catch block
        }
        try {
            double val11 = (Double)h.get("Longueur cuvette");
            this.longCuvette.setValeur(val11);
        }
        catch (NullPointerException val11) {
            // empty catch block
        }
        try {
            double val12 = (Double)h.get("Longueur talon");
            this.longTalon.setValeur(val12);
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        try {
            this.typeCuvette = (Boolean)h.get("Type cuvette");
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        this.calculerLongBaseSemelle();
    }

    public void calculerLongBaseSemelle() {
        this.longBaseSemelle = this.longBavolet.getValeur() + (this.hautTotale.getValeur() - this.epaisSemelle.getValeur()) * this.fruitAval.getValeur() + this.epaisVoile.getValeur() + (this.hautTotale.getValeur() - this.epaisSemelle.getValeur()) * this.fruitAmont.getValeur() + this.longTalon.getValeur();
    }

    public double calculerLongueurSemelle() {
        return this.longBavolet.getValeur() + this.longTalon.getValeur() + this.epaisVoile.getValeur() + (this.fruitAmont.getValeur() + this.fruitAval.getValeur()) * (this.hautTotale.getValeur() - this.epaisSemelle.getValeur());
    }

    public TreeMap verifDonneesAvantCalcul() {
        TreeMap<String, String> resultats = new TreeMap<String, String>();
        String erreur = "";
        String tab = "  - ";
        Vector listeCDC = new Vector(this.getLesCDC().values());
        int j = 0;
        while (j < listeCDC.size()) {
            CasDeCharge casDeCharge = (CasDeCharge)listeCDC.get(j);
            erreur = "<html>";
            if (casDeCharge.getHautAtAmont() > this.getHautTotale()) {
                erreur = String.valueOf(erreur) + tab + "Hauteur d'atterrissement sup\u00e9rieure \u00e0 la hauteur de l'ouvrage.<p></p>";
            }
            if (casDeCharge.getHautEcoul() > this.getHautTotale() - this.getEpaisSemelle() && (casDeCharge.getSituation() != 3 || casDeCharge.isTypeEcoulement())) {
                erreur = String.valueOf(erreur) + tab + "Hauteur d'\u00e9coulement sup\u00e9rieure \u00e0 l'ouvrage.<p></p>";
            }
            if (Math.atan(casDeCharge.getPenteAtAmont()) >= Math.tan(Math.toRadians(casDeCharge.getLeSol().getPhi()))) {
                erreur = String.valueOf(erreur) + tab + "La pente de l'atterrissement doit \u00eatre inf\u00e9rieure \u00e0 <p>la tangente de l'angle de frottement interne d\u00e9fini pour le mat\u00e9riau de remblai.</p><p></p>";
            }
            if (casDeCharge.getSousPression().getNivEauAval() > this.getHautTotale()) {
                erreur = String.valueOf(erreur) + tab + "Niveau d'eau \u00e0 l'aval sup\u00e9rieur \u00e0 l'ouvrage.<p></p>";
            } else if (casDeCharge.getSousPression().getHauteurAval() + casDeCharge.getSousPression().getNivEauAval() > this.getHautTotale()) {
                erreur = String.valueOf(erreur) + tab + "A l'aval, hauteur d'atterrissement avec niveau d'eau sup\u00e9rieur \u00e0 l'ouvrage.<p></p>";
            }
            if (erreur.length() != "<html>".length()) {
                resultats.put(casDeCharge.getNom(), String.valueOf(erreur) + "</html>");
            }
            ++j;
        }
        return resultats;
    }

    public double getEpaisBeche() {
        return this.epaisBeche.getValeur();
    }

    public double getEpaisCuvette() {
        return this.epaisCuvette.getValeur();
    }

    public double getEpaisSemelle() {
        return this.epaisSemelle.getValeur();
    }

    public double getEpaisVoile() {
        return this.epaisVoile.getValeur();
    }

    public double getFruitAmont() {
        return this.fruitAmont.getValeur();
    }

    public double getFruitAval() {
        return this.fruitAval.getValeur();
    }

    public double getHautBeche() {
        return this.hautBeche.getValeur();
    }

    public double getHautTotale() {
        return this.hautTotale.getValeur();
    }

    public double getLongBavolet() {
        return this.longBavolet.getValeur();
    }

    public double getLongCuvette() {
        return this.longCuvette.getValeur();
    }

    public double getLongTalon() {
        return this.longTalon.getValeur();
    }

    public boolean getTypeCuvette() {
        return this.typeCuvette;
    }

    public void setHautTotale(double val) {
        this.hautTotale.setValeur(val);
        this.calculerLongBaseSemelle();
    }

    public void writeObject(XMLEncoder e) throws IOException {
        e.writeObject(this);
    }

    public void readObject(XMLDecoder d) {
        CoupeAutostablePoids laCoupeAutostablePoids = (CoupeAutostablePoids)d.readObject();
        this.setValues(laCoupeAutostablePoids.getValues());
    }

    public double getDefautepaisSemelle() {
        return this.defautepaisSemelle;
    }

    public double getDefautEpaisVoile() {
        return this.defautEpaisVoile;
    }

    public double getDefauthautTotale() {
        return this.defauthautTotale;
    }

    public double getDefautlongBavolet() {
        return this.defautlongBavolet;
    }

    public double getDefautlongTalon() {
        return this.defautlongTalon;
    }

    public double getMaxepaisSemelle() {
        return this.maxepaisSemelle;
    }

    public double getMaxEpaisVoile() {
        return this.maxEpaisVoile;
    }

    public double getMaxhautTotale() {
        return this.maxhautTotale;
    }

    public double getMaxlongBavolet() {
        return this.maxlongBavolet;
    }

    public double getMaxlongTalon() {
        return this.maxlongTalon;
    }

    public double getMinepaisSemelle() {
        if (this.getTypeStructure() == 0) {
            return 0.1;
        }
        return this.minepaisSemelle;
    }

    public double getMinEpaisVoile() {
        return this.minEpaisVoile;
    }

    public double getMinhautTotale() {
        return this.minhautTotale;
    }

    public double getMinlongBavolet() {
        return this.minlongBavolet;
    }

    public double getMinlongTalon() {
        return this.minlongTalon;
    }

    public double getDefautepaisBeche() {
        return this.defautepaisBeche;
    }

    public double getDefautepaisCuvette() {
        return this.defautepaisCuvette;
    }

    public double getDefautfruitAmont() {
        return this.defautfruitAmont;
    }

    public double getDefautfruitAval() {
        return this.defautfruitAval;
    }

    public double getDefauthautBeche() {
        return this.defauthautBeche;
    }

    public double getDefautlongCuvette() {
        return this.defautlongCuvette;
    }

    public double getMaxepaisBeche() {
        return this.maxepaisBeche;
    }

    public double getMaxepaisCuvette() {
        return this.maxepaisCuvette;
    }

    public double getMaxfruitAmont() {
        return this.maxfruitAmont;
    }

    public double getMaxfruitAval() {
        return this.maxfruitAval;
    }

    public double getMaxhautBeche() {
        return this.maxhautBeche;
    }

    public double getMaxlongCuvette() {
        return this.maxlongCuvette;
    }

    public double getMinepaisBeche() {
        return this.minepaisBeche;
    }

    public double getMinepaisCuvette() {
        return this.minepaisCuvette;
    }

    public double getMinfruitAmont() {
        return this.minfruitAmont;
    }

    public double getMinfruitAval() {
        return this.minfruitAval;
    }

    public double getMinhautBeche() {
        return this.minhautBeche;
    }

    public double getMinlongCuvette() {
        return this.minlongCuvette;
    }

    public void setEpaisBeche(double epaisBeche) {
        this.epaisBeche.setValeur(epaisBeche);
    }

    public void setEpaisCuvette(double epaisCuvette) {
        this.epaisCuvette.setValeur(epaisCuvette);
    }

    public void setEpaisSemelle(double epaisSemelle) {
        this.epaisSemelle.setValeur(epaisSemelle);
        this.calculerLongBaseSemelle();
    }

    public void setEpaisVoile(double epaisVoile) {
        this.epaisVoile.setValeur(epaisVoile);
        this.calculerLongBaseSemelle();
    }

    public void setFruitAmont(double fruitAmont) {
        this.fruitAmont.setValeur(fruitAmont);
        this.calculerLongBaseSemelle();
    }

    public void setFruitAval(double fruitAval) {
        this.fruitAval.setValeur(fruitAval);
        this.calculerLongBaseSemelle();
    }

    public void setHautBeche(double hautBeche) {
        this.hautBeche.setValeur(hautBeche);
    }

    public void setLongCuvette(double longCuvette) {
        this.longCuvette.setValeur(longCuvette);
    }

    public void setLongBavolet(double longBavolet) {
        this.longBavolet.setValeur(longBavolet);
        this.calculerLongBaseSemelle();
    }

    public void setLongTalon(double longTalon) {
        this.longTalon.setValeur(longTalon);
        this.calculerLongBaseSemelle();
    }

    public double getLongBaseSemelle() {
        return this.longBaseSemelle;
    }

    public void setLongBaseSemelle(double longBaseSemelle) {
        this.longBaseSemelle = longBaseSemelle;
    }
}

