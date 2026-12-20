/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Donnee {
    private double valeur = 0.0;
    private String unite = "";
    private String nom = "";
    private double max = 0.0;
    private double min = 0.0;
    private double defaut = 0.0;
    private boolean possedeMax = false;
    private boolean possedeMin = false;
    private boolean possedeDefaut = false;

    public Donnee() {
    }

    public Donnee(String n) {
        this.nom = n;
        this.lireDonnees(n);
    }

    private void lireDonnees(String n) {
        Document document = null;
        DocumentBuilderFactory fabrique = null;
        try {
            fabrique = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = fabrique.newDocumentBuilder();
            File f = new File("Datas.xml");
            document = builder.parse(f);
            Element racine = document.getDocumentElement();
            NodeList noeud = racine.getChildNodes();
            int i = 0;
            while (i < noeud.getLength() && !noeud.item(i).getNodeName().equals(n)) {
                ++i;
            }
            Node donnee = noeud.item(i);
            NodeList no = donnee.getChildNodes();
            this.possedeDefaut = Boolean.valueOf(no.item(1).getChildNodes().item(0).getNodeValue());
            this.valeur = this.possedeDefaut ? (this.defaut = Double.parseDouble(no.item(3).getChildNodes().item(0).getNodeValue())) : 0.0;
            this.possedeMin = Boolean.valueOf(no.item(5).getChildNodes().item(0).getNodeValue());
            if (this.possedeMin) {
                this.min = Double.parseDouble(no.item(7).getChildNodes().item(0).getNodeValue());
            }
            this.possedeMax = Boolean.valueOf(no.item(9).getChildNodes().item(0).getNodeValue());
            if (this.possedeMax) {
                this.max = Double.parseDouble(no.item(11).getChildNodes().item(0).getNodeValue());
            }
            this.unite = no.item(13).getChildNodes().item(0).getNodeValue();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double getDefaut() {
        return this.defaut;
    }

    public double getMax() {
        return this.max;
    }

    public double getMin() {
        return this.min;
    }

    public String getNom() {
        return this.nom;
    }

    public String getUnite() {
        return this.unite;
    }

    public double getValeur() {
        return this.valeur;
    }

    public void setDefaut(double defaut) {
        this.defaut = defaut;
    }

    public void setMax(double max) {
        this.max = max;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public boolean isPossedeDefaut() {
        return this.possedeDefaut;
    }

    public boolean isPossedeMax() {
        return this.possedeMax;
    }

    public boolean isPossedeMin() {
        return this.possedeMin;
    }

    public void setPossedeMin(boolean possedeMin) {
        this.possedeMin = possedeMin;
    }

    public void setPossedeMax(boolean possedeMax) {
        this.possedeMax = possedeMax;
    }

    public void setPossedeDefaut(boolean possedeDefaut) {
        this.possedeDefaut = possedeDefaut;
    }
}

