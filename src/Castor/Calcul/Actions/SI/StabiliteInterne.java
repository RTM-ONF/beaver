/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.ChoixTheoriePous;
import Castor.Calcul.Actions.SE.ELSMobSol;
import Castor.Calcul.Actions.SE.ELUMobSol;
import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Actions.SI.ELSFrottement;
import Castor.Calcul.Actions.SI.ELSPoutresClassiques;
import Castor.Calcul.Actions.SI.ELSReduction;
import Castor.Calcul.Actions.SI.ELUFrottement;
import Castor.Calcul.Actions.SI.ELUPoutresClassiques;
import Castor.Calcul.Actions.SI.ELUReduction;
import Castor.Calcul.Actions.SI.PoutresConsoles;
import Castor.Calcul.Donnees.Acier;
import Castor.Calcul.Donnees.Beton;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;

public class StabiliteInterne {
    public static int HUMIDE = 0;
    public static int SATURE = 1;
    protected StabiliteExterne stabiliteExterne = new StabiliteExterne();
    private StabiliteExterne stabiliteExterneCalul;
    protected ELSMobSol elsMobSol = new ELSMobSol();
    protected ELUMobSol eluMobSol = new ELUMobSol();
    protected ELSFrottement elsFrot = new ELSFrottement();
    protected ELUFrottement eluFrot = new ELUFrottement();
    protected ELSReduction elsReduc = new ELSReduction();
    protected ELUReduction eluReduc = new ELUReduction();
    protected ELSPoutresClassiques elsSature = new ELSPoutresClassiques();
    protected ELSPoutresClassiques elsHumide = new ELSPoutresClassiques();
    protected ELUPoutresClassiques eluHumide = new ELUPoutresClassiques();
    protected ELUPoutresClassiques eluSature = new ELUPoutresClassiques();
    protected PoutresConsoles pontConsHumide = new PoutresConsoles();
    protected PoutresConsoles pontConsSature = new PoutresConsoles();
    protected PlanDeCoupe laCoupe;
    protected CasDeCharge leCDC;
    protected Acier leAcier;
    protected Beton leBeton;
    protected OptionsDeCalcul options;
    private Vector sectionTalon = new Vector();
    private Vector sectionVoile = new Vector();
    private Vector sectionBavolet = new Vector();
    private TreeMap leResDetailleActions = new TreeMap();
    private TreeMap leResDetailleVoile = new TreeMap();
    private TreeMap leResDetailleTalon = new TreeMap();
    private TreeMap leResDetailleBavolet = new TreeMap();
    private double nuAcier = 1.0;
    private double gammaBeton = 1.5;
    private double gammaS = 1.15;
    private double teta = 1.0;
    private double fbuSectAcier = 0.0;
    private double ftBeton = 0.0;
    private double sigmaSu = 0.0;
    private double sigmaAcierLimite = 0.0;
    private double hauteurSection = 0.0;
    private double hauteurUtile = 0.0;
    private double longueurElement = 0.0;

    public StabiliteInterne() {
        try {
            this.jbInit();
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public StabiliteInterne(StabiliteExterne stabiliteExterne, Vector sectionTalon, Vector sectionVoile, Vector sectionBavolet) {
        this.stabiliteExterne = stabiliteExterne;
        this.sectionTalon = sectionTalon;
        this.sectionVoile = sectionVoile;
        this.sectionBavolet = sectionBavolet;
        this.laCoupe = stabiliteExterne.laCoupe;
        this.leCDC = stabiliteExterne.leCDC;
        this.leAcier = stabiliteExterne.laCoupe.getLeAcier();
        this.leBeton = stabiliteExterne.laCoupe.getLeBeton();
        this.options = stabiliteExterne.options;
        this.stabiliteExterneCalul = new ChoixTheoriePous(this.laCoupe, this.leCDC).getTheorie().equals("Coulomb") ? new StabiliteExterne(this.laCoupe, this.leCDC, this.options, true) : stabiliteExterne;
        this.stabiliteExterneCalul.verifierStabiliteExterne();
        this.stabiliteExterneCalul.miseAJourResDetaille();
        this.calculPreliminaires();
        stabiliteExterne.verifierStabiliteExterne();
    }

    protected void calculPreliminaires() {
        this.calculNuAcier();
        this.calculGammaBetAcier();
        this.calculerFbu();
        this.calculerFtBeton();
        this.calculSigmaSu();
        this.calculerSigmaAcierLimite();
    }

    private void calculSigmaSu() {
        this.sigmaSu = this.leAcier.getElasticiteFe() / this.gammaS;
    }

    private void calculGammaBetAcier() {
        if (this.options.getTypeCalculSI() == 400) {
            if (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) {
                this.gammaBeton = 1.15;
                this.gammaS = 1.0;
                this.teta = 0.85;
            }
        } else if (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) {
            this.gammaBeton = 1.2;
            this.gammaS = 1.0;
            this.teta = 0.85;
        }
    }

    private void calculNuAcier() {
        this.nuAcier = this.leAcier.getEtatSurface() == 0 ? 1.0 : 1.6;
    }

    private void calculerFbu() {
        this.fbuSectAcier = this.options.getTypeCalculSI() == 400 ? (this.leCDC.getSituation() == 3 ? 0.72675 * this.leBeton.getFc28() / (0.85 * this.gammaBeton) : 0.85 * this.leBeton.getFc28() / (this.teta * this.gammaBeton)) : (this.leCDC.getSituation() == 3 ? (0.854 * this.leBeton.getFc28() - 1.17) / this.gammaBeton : 0.85 * this.leBeton.getFc28() / this.gammaBeton);
    }

    private void calculerFtBeton() {
        this.ftBeton = this.options.getTypeCalculSI() == 400 ? (this.leCDC.getSituation() == 3 ? 0.6 + 0.0513 * this.leBeton.getFc28() : 0.6 + 0.06 * this.leBeton.getFc28()) : (this.leCDC.getSituation() == 3 ? Math.exp(0.38 * (1.0 - Math.pow(2.0, 0.5))) * 0.3 * Math.pow(this.leBeton.getFc28(), 0.6666666666666666) : 0.3 * Math.pow(this.leBeton.getFc28(), 0.6666666666666666));
    }

    private void calculerSigmaAcierLimite() {
        double max = Math.max(110.0 * Math.pow(this.nuAcier * this.ftBeton, 0.5), 0.5 * this.leAcier.getElasticiteFe());
        if (this.leBeton.getTypeFissuration() == Beton.PREJUDICIABLE) {
            this.sigmaAcierLimite = Math.min(2.0 * this.leAcier.getElasticiteFe() / 3.0, max);
        }
        if (this.leBeton.getTypeFissuration() == Beton.TRESPREJUDICIABLE) {
            this.sigmaAcierLimite = 0.8 * Math.min(2.0 * this.leAcier.getElasticiteFe() / 3.0, max);
        }
        if (this.options.getTypeCalculSI() == 401) {
            if (this.leAcier.getEtatSurface() == 1) {
                if (this.leAcier.getDiamHAEC2() == 0) {
                    this.sigmaAcierLimite = 240.0;
                } else if (this.leAcier.getDiamHAEC2() == 1) {
                    this.sigmaAcierLimite = 200.0;
                } else if (this.leAcier.getDiamHAEC2() == 2) {
                    this.sigmaAcierLimite = 160.0;
                }
            } else if (this.leAcier.getEtatSurface() == 0) {
                this.sigmaAcierLimite = 0.8 * this.leAcier.getElasticiteFe();
            }
        }
    }

    public void verifierStabiliteInterne() {
        double position;
        int i;
        if (!this.sectionVoile.isEmpty()) {
            i = 0;
            while (i < this.sectionVoile.size()) {
                position = new Double(this.sectionVoile.get(i).toString());
                this.calculerSectionDansVoile(position);
                this.miseAJourResDetaille(0, position);
                ++i;
            }
            this.leResDetailleActions.put(new Integer(0).toString(), this.leResDetailleVoile);
        }
        if (!this.sectionTalon.isEmpty()) {
            i = 0;
            while (i < this.sectionTalon.size()) {
                position = new Double(this.sectionTalon.get(i).toString());
                this.calculerSectionDansTalon(position);
                this.miseAJourResDetaille(1, position);
                ++i;
            }
            this.leResDetailleActions.put(new Integer(1).toString(), this.leResDetailleTalon);
        }
        if (!this.sectionBavolet.isEmpty()) {
            i = 0;
            while (i < this.sectionBavolet.size()) {
                position = new Double(this.sectionBavolet.get(i).toString());
                this.calculerSectionDansBavolet(position);
                this.miseAJourResDetaille(2, position);
                ++i;
            }
            this.leResDetailleActions.put(new Integer(2).toString(), this.leResDetailleBavolet);
        }
    }

    private void calculerSectionDansVoile(double i) {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            this.elsMobSol = this.stabiliteExterneCalul.elsMobSol;
            this.elsFrot = new ELSFrottement(this.elsMobSol, i, 0);
            this.elsReduc = new ELSReduction(this.elsFrot, this.options);
        }
        this.eluMobSol = this.stabiliteExterneCalul.eluMobSol;
        this.eluFrot = new ELUFrottement(this.eluMobSol, i, 0);
        this.eluReduc = new ELUReduction(this.eluFrot, this.options);
        double hVoilei = this.laCoupe.getHautTotale() - this.laCoupe.getEpaisSemelle() - i;
        this.hauteurSection = this.laCoupe.getEpaisVoile() + (this.laCoupe.getFruitAmont() + this.laCoupe.getFruitAval()) * hVoilei;
        this.hauteurUtile = this.hauteurSection - this.leAcier.getEnrobage();
        this.longueurElement = this.laCoupe.getHautTotale() - this.laCoupe.getEpaisSemelle();
        if (this.hauteurUtile < this.longueurElement) {
            this.eluHumide = new ELUPoutresClassiques(this, HUMIDE);
            this.eluSature = new ELUPoutresClassiques(this, SATURE);
            if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
                this.elsHumide = new ELSPoutresClassiques(this, this.eluHumide, HUMIDE);
                this.elsSature = new ELSPoutresClassiques(this, this.eluSature, SATURE);
            }
        } else {
            this.pontConsHumide = new PoutresConsoles(this, true);
            this.pontConsSature = new PoutresConsoles(this, false);
        }
    }

    private void calculerSectionDansTalon(double i) {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            ELSMobSol elsMobSol = this.stabiliteExterneCalul.elsMobSol;
            this.elsFrot = new ELSFrottement(elsMobSol, i, 1);
            this.elsReduc = new ELSReduction(this.elsFrot, this.options);
        }
        ELUMobSol eluMobSol = this.stabiliteExterneCalul.eluMobSol;
        this.eluFrot = new ELUFrottement(eluMobSol, i, 1);
        this.eluReduc = new ELUReduction(this.eluFrot, this.options);
        this.longueurElement = this.laCoupe.getLongTalon();
        this.hauteurSection = this.laCoupe.getEpaisSemelle();
        this.hauteurUtile = this.hauteurSection - this.leAcier.getEnrobage();
        if (this.hauteurUtile < this.longueurElement) {
            this.eluHumide = new ELUPoutresClassiques(this, HUMIDE);
            this.eluSature = new ELUPoutresClassiques(this, SATURE);
            if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
                this.elsHumide = new ELSPoutresClassiques(this, this.eluHumide, HUMIDE);
                this.elsSature = new ELSPoutresClassiques(this, this.eluSature, SATURE);
            }
        } else {
            this.pontConsHumide = new PoutresConsoles(this, true);
            this.pontConsSature = new PoutresConsoles(this, false);
        }
    }

    private void calculerSectionDansBavolet(double i) {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            ELSMobSol elsMobSol = this.stabiliteExterneCalul.elsMobSol;
            this.elsFrot = new ELSFrottement(elsMobSol, i, 2);
            this.elsReduc = new ELSReduction(this.elsFrot, this.options);
        }
        ELUMobSol eluMobSol = this.stabiliteExterneCalul.eluMobSol;
        this.eluFrot = new ELUFrottement(eluMobSol, i, 2);
        this.eluReduc = new ELUReduction(this.eluFrot, this.options);
        this.hauteurSection = this.laCoupe.getEpaisSemelle();
        this.hauteurUtile = this.hauteurSection - this.leAcier.getEnrobage();
        this.longueurElement = this.laCoupe.getLongBavolet();
        if (this.hauteurUtile < this.longueurElement) {
            this.eluHumide = new ELUPoutresClassiques(this, HUMIDE);
            this.eluSature = new ELUPoutresClassiques(this, SATURE);
            if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
                this.elsHumide = new ELSPoutresClassiques(this, this.eluHumide, HUMIDE);
                this.elsSature = new ELSPoutresClassiques(this, this.eluSature, SATURE);
            }
        } else {
            this.pontConsHumide = new PoutresConsoles(this, true);
            this.pontConsSature = new PoutresConsoles(this, false);
        }
    }

    public void miseAJourResDetaille(int section, double position) {
        switch (section) {
            case 0: {
                Hashtable hVoile = new Hashtable();
                this.remplirListe(0, hVoile, this.laCoupe.getHautTotale() - this.laCoupe.getEpaisSemelle());
                this.leResDetailleVoile.put(new Double(position), hVoile);
                break;
            }
            case 1: {
                Hashtable hTalon = new Hashtable();
                this.remplirListe(1, hTalon, this.laCoupe.getLongTalon());
                this.leResDetailleTalon.put(new Double(position), hTalon);
                break;
            }
            case 2: {
                Hashtable hBavolet = new Hashtable();
                this.remplirListe(2, hBavolet, this.laCoupe.getLongBavolet());
                this.leResDetailleBavolet.put(new Double(position), hBavolet);
            }
        }
    }

    private void remplirListe(int section, Hashtable h, double valeurLimite) {
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            h.put("ELSReduc", this.elsReduc);
        }
        h.put("ELUReduc", this.eluReduc);
        if (this.hauteurUtile < this.longueurElement) {
            h.put("Methode", new Integer(0));
            h.put("ELUHumide", this.eluHumide);
            if (this.options.getTypeCalculSE() != 202) {
                h.put("ELUSature", this.eluSature);
            }
            if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
                h.put("ELSHumide", this.elsHumide);
                if (this.options.getTypeCalculSE() != 202) {
                    h.put("ELSSature", this.elsSature);
                }
                if (!this.leCDC.isDejaugeage() && this.options.getTypeCalculSE() != 202) {
                    if (Math.max(this.elsHumide.getSection1(), this.elsHumide.getSection2()) > Math.max(this.elsSature.getSection1(), this.elsSature.getSection2())) {
                        h.put("HumideOuSature", new Integer(0));
                        this.remplirPoutresClassiquesELS(section, h, this.elsHumide);
                    } else {
                        h.put("HumideOuSature", new Integer(1));
                        this.remplirPoutresClassiquesELS(section, h, this.elsSature);
                    }
                } else if (this.options.getTypeCalculSE() == 202) {
                    h.put("HumideOuSature", new Integer(0));
                    this.remplirPoutresClassiquesELS(section, h, this.elsHumide);
                } else {
                    h.put("HumideOuSature", new Integer(1));
                    this.remplirPoutresClassiquesELS(section, h, this.elsSature);
                }
            } else if (!this.leCDC.isDejaugeage() && this.options.getTypeCalculSE() != 202) {
                if (Math.max(this.eluHumide.getSection1(), this.eluHumide.getSection2()) > Math.max(this.eluSature.getSection1(), this.eluSature.getSection2())) {
                    h.put("HumideOuSature", new Integer(0));
                    this.remplirPoutresClassiquesELU(section, h, this.eluHumide);
                } else {
                    h.put("HumideOuSature", new Integer(1));
                    this.remplirPoutresClassiquesELU(section, h, this.eluSature);
                }
            } else if (this.options.getTypeCalculSE() == 202) {
                h.put("HumideOuSature", new Integer(0));
                this.remplirPoutresClassiquesELU(section, h, this.eluHumide);
            } else {
                h.put("HumideOuSature", new Integer(1));
                this.remplirPoutresClassiquesELU(section, h, this.eluSature);
            }
        } else {
            h.put("Methode", new Integer(1));
            h.put("PoutresHumide", this.pontConsHumide);
            h.put("PoutresSature", this.pontConsSature);
            if (this.options.getTypeCalculSE() == 202) {
                h.put("HumideOuSature", new Integer(0));
                this.remplirPoutresConsoles(section, h, this.pontConsHumide);
            } else if (this.pontConsHumide.getSectionPoutresConsoles() >= this.pontConsSature.getSectionPoutresConsoles()) {
                h.put("HumideOuSature", new Integer(0));
                this.remplirPoutresConsoles(section, h, this.pontConsHumide);
            } else {
                h.put("HumideOuSature", new Integer(1));
                this.remplirPoutresConsoles(section, h, this.pontConsSature);
            }
        }
    }

    private void remplirPoutresConsoles(int section, Hashtable h, PoutresConsoles pontCons) {
        switch (pontCons.getTypeResultat()) {
            case 0: {
                h.put("TypeResultat", "<P>Contrainte tangente sup\u00e9rieure \u00e0 sa valeur limite; Redimensionner.</P>");
                h.put("CommentaireSection", "<P>Pas de calcul de section d'acier</P>");
                h.put("Section1", new Double(FormatDonnee.FormatDouble(pontCons.getSection1())));
                h.put("Section2", new Double(FormatDonnee.FormatDouble(pontCons.getSection2())));
                break;
            }
            case 1: {
                h.put("TypeResultat", "<P>Contrainte tangente inf\u00e9rieure \u00e0 sa valeur limite</P>");
                switch (section) {
                    case 0: {
                        if (pontCons.getMomentGu() > 0.0) {
                            h.put("CommentaireSection", "<P>Section d'acier \u00e0 l'amont de</P><P>avec armatures r\u00e9parties de</P>");
                            break;
                        }
                        h.put("CommentaireSection", "<P>Section d'acier en aval de</P><P>avec armatures r\u00e9parties de</P>");
                        break;
                    }
                    case 1: {
                        if (pontCons.getMomentGu() > 0.0) {
                            h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure de</P><P>avec armatures r\u00e9parties de</P>");
                            break;
                        }
                        h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure de</P><P>avec armatures r\u00e9parties de</P>");
                        break;
                    }
                    case 2: {
                        if (pontCons.getMomentGu() > 0.0) {
                            h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure de</P><P>avec armatures r\u00e9parties de</P>");
                            break;
                        }
                        h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure de</P><P>avec armatures r\u00e9parties de</P>");
                        break;
                    }
                }
                h.put("Section1", new Double(FormatDonnee.FormatDouble(pontCons.getSection1())));
                h.put("Section2", new Double(FormatDonnee.FormatDouble(pontCons.getSection2())));
                h.put("Armatures", new Double(FormatDonnee.FormatDouble(pontCons.getArmatureRepartie())));
                break;
            }
        }
    }

    private void remplirPoutresClassiquesELU(int section, Hashtable h, ELUPoutresClassiques eluPoutres) {
        String chaine = "";
        String comparAlphaValide = "<P>Alpha inf\u00e9rieur ou \u00e9gal \u00e0 alphaLimite</P>";
        switch (eluPoutres.getMethodeCalcul()) {
            case 0: {
                chaine = String.valueOf(chaine) + "<P>Flexion simple</p>";
                if (eluPoutres.isComparaisonAlphaLimite()) {
                    chaine = String.valueOf(chaine) + comparAlphaValide;
                    h.put("TypeResultat", chaine);
                    switch (section) {
                        case 0: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section en amont</P><P>Section en aval</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier en amont</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier en aval</P>");
                            break;
                        }
                        case 1: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                            break;
                        }
                        case 2: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                            break;
                        }
                    }
                    h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                    h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                    break;
                }
                chaine = String.valueOf(chaine) + "<P>Alpha > alphaLimite</P>";
                h.put("TypeResultat", String.valueOf(chaine) + "<P>Section de b\u00e9ton insuffisante : Redimensionner</P>");
                h.put("CommentaireSection", "<P>Pas de calcul de section d'acier</P>");
                h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                break;
            }
            case 1: {
                chaine = "<P>Flexion compos\u00e9e de traction</P>";
                if (eluPoutres.isSectionComportement()) {
                    chaine = String.valueOf(chaine) + "<P>Section enti\u00e8rement tendue</P>";
                    h.put("TypeResultat", chaine);
                    switch (section) {
                        case 0: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section en amont</P><P>Section en aval</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier en amont</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier en aval</P>");
                            break;
                        }
                        case 1: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                            break;
                        }
                        case 2: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                            break;
                        }
                    }
                    h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                    h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                    break;
                }
                chaine = String.valueOf(chaine) + "<P>Section partiellement tendue</P>";
                if (eluPoutres.isComparaisonAlphaLimite()) {
                    chaine = String.valueOf(chaine) + comparAlphaValide;
                    h.put("TypeResultat", chaine);
                    switch (section) {
                        case 0: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section en amont</P><P>Section en aval</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier en amont</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier en aval</P>");
                            break;
                        }
                        case 1: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                            break;
                        }
                        case 2: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                            break;
                        }
                    }
                    h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                    h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                    break;
                }
                chaine = String.valueOf(chaine) + "<P>Alpha > alphaLimite</P>";
                h.put("TypeResultat", String.valueOf(chaine) + "<P>Section de b\u00e9ton insuffisante : Redimensionner</P>");
                h.put("CommentaireSection", "<P>Pas de calcul de section d'acier</P>");
                h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                break;
            }
            case 2: {
                chaine = "<P>Flexion compos\u00e9e de compression</P>";
                if (eluPoutres.isSectionComportement()) {
                    chaine = String.valueOf(chaine) + "<P>Section enti\u00e8rement comprim\u00e9e</P>";
                    if (eluPoutres.isComparaisonMoment()) {
                        h.put("TypeResultat", String.valueOf(chaine) + "<P>Acier en compression : Cas non trait\u00e9 par le programme</P>");
                        h.put("CommentaireSection", "<P>Pas de calcul de section d'acier</P>");
                        h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                        h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                        break;
                    }
                    h.put("TypeResultat", String.valueOf(chaine) + "<P>La section de b\u00e9ton seule peut r\u00e9sister aux efforts</P>");
                    h.put("CommentaireSection", "<P>Section d'acier nulle</P>");
                    h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                    h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                    break;
                }
                chaine = String.valueOf(chaine) + "<P>Section partiellement comprim\u00e9e</P>";
                if (eluPoutres.isComparaisonAlphaLimite()) {
                    chaine = String.valueOf(chaine) + comparAlphaValide;
                    h.put("TypeResultat", chaine);
                    switch (section) {
                        case 0: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section en amont</P><P>Section en aval</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier en amont</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier en aval</P>");
                            break;
                        }
                        case 1: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                            break;
                        }
                        case 2: {
                            if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                                h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                                break;
                            }
                            if (eluPoutres.getMomentGuELU() > 0.0) {
                                h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                                break;
                            }
                            h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                            break;
                        }
                    }
                    h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                    h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
                    break;
                }
                h.put("TypeResultat", String.valueOf(chaine) + "<P>Section de b\u00e9ton insuffisante; pr\u00e9f\u00e9rable redimensionner</P>");
                h.put("CommentaireSection", "<P>Section d'acier instable</P>");
                h.put("Section1", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())));
                h.put("Section2", new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())));
            }
        }
    }

    private void remplirPoutresClassiquesELS(int section, Hashtable h, ELSPoutresClassiques elsPoutres) {
        switch (elsPoutres.getMethodeFlexionELS()) {
            case 0: {
                h.put("TypeResultat", "<P>Cas non trait\u00e9 par le programme</P>");
                h.put("CommentaireSection", "<P>Pas de calcul de section d'acier</P>");
                h.put("Section1", new Double(FormatDonnee.FormatDouble(elsPoutres.getSection1())));
                h.put("Section2", new Double(FormatDonnee.FormatDouble(elsPoutres.getSection2())));
                break;
            }
            case 1: {
                String typeResultat = elsPoutres.getResultatsELS();
                switch (section) {
                    case 0: {
                        if (new Double(FormatDonnee.FormatDouble(elsPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(elsPoutres.getSection1())) != 0.0) {
                            h.put("CommentaireSection", "<P>Section en amont</P><P>Section en aval</P>");
                            typeResultat = elsPoutres.isSection2parELS() ? String.valueOf(typeResultat) + "<P>Section en amont d\u00e9finie \u00e0 l'ELS" : String.valueOf(typeResultat) + "<P>Section en amont d\u00e9finie \u00e0 l'ELU";
                            if (elsPoutres.isSection1parELS()) {
                                typeResultat = String.valueOf(typeResultat) + " et section en aval d\u00e9finie \u00e0 l'ELS.</P>";
                                break;
                            }
                            typeResultat = String.valueOf(typeResultat) + " et section en val d\u00e9finie \u00e0 l'ELU.</P>";
                            break;
                        }
                        if (elsPoutres.getMomentEffortELS() > 0.0) {
                            h.put("CommentaireSection", "<P>Section d'acier en amont</P>");
                            if (elsPoutres.isSection2parELS()) {
                                typeResultat = String.valueOf(typeResultat) + "<P>Section en amont d\u00e9finie \u00e0 l'ELS.</P>";
                                break;
                            }
                            typeResultat = String.valueOf(typeResultat) + "<P>Section en amont d\u00e9finie \u00e0 l'ELU.</P>";
                            break;
                        }
                        h.put("CommentaireSection", "<P>Section d'acier en aval</P>");
                        if (elsPoutres.isSection1parELS()) {
                            typeResultat = String.valueOf(typeResultat) + "<P>Section en aval d\u00e9finie \u00e0 l'ELS.</P>";
                            break;
                        }
                        typeResultat = String.valueOf(typeResultat) + "<P>Section aval d\u00e9finie \u00e0 l'ELU.</P>";
                        break;
                    }
                    case 1: {
                        if (new Double(FormatDonnee.FormatDouble(elsPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(elsPoutres.getSection1())) != 0.0) {
                            h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                            typeResultat = elsPoutres.isSection1parELS() ? String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELS" : String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELU";
                            if (elsPoutres.isSection2parELS()) {
                                typeResultat = String.valueOf(typeResultat) + " et section inf\u00e9rieure d\u00e9finie \u00e0 l'ELS.</P>";
                                break;
                            }
                            typeResultat = String.valueOf(typeResultat) + " et section inf\u00e9rieure d\u00e9finie \u00e0 l'ELU.</P>";
                            break;
                        }
                        if (elsPoutres.getMomentEffortELS() > 0.0) {
                            h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                            if (elsPoutres.isSection2parELS()) {
                                typeResultat = String.valueOf(typeResultat) + "<P>Section inf\u00e9rieure d\u00e9finie \u00e0 l'ELS.</P>";
                                break;
                            }
                            typeResultat = String.valueOf(typeResultat) + "<P>Section inf\u00e9rieure d\u00e9finie \u00e0 l'ELU.</P>";
                            break;
                        }
                        h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                        if (elsPoutres.isSection1parELS()) {
                            typeResultat = String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELS.</P>";
                            break;
                        }
                        typeResultat = String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELU.</P>";
                        break;
                    }
                    case 2: {
                        if (new Double(FormatDonnee.FormatDouble(elsPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(elsPoutres.getSection1())) != 0.0) {
                            h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                            typeResultat = elsPoutres.isSection2parELS() ? String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELS" : String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELU";
                            if (elsPoutres.isSection1parELS()) {
                                typeResultat = String.valueOf(typeResultat) + " et section inf\u00e9rieure d\u00e9finie \u00e0 l'ELS.</P>";
                                break;
                            }
                            typeResultat = String.valueOf(typeResultat) + " et section inf\u00e9rieure d\u00e9finie \u00e0 l'ELU.</P>";
                            break;
                        }
                        if (elsPoutres.getMomentEffortELS() > 0.0) {
                            h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                            if (elsPoutres.isSection2parELS()) {
                                typeResultat = String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELS.</P>";
                                break;
                            }
                            typeResultat = String.valueOf(typeResultat) + "<P>Section sup\u00e9rieure d\u00e9finie \u00e0 l'ELU.</P>";
                            break;
                        }
                        h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                        if (elsPoutres.isSection1parELS()) {
                            typeResultat = String.valueOf(typeResultat) + "<P>Section inf\u00e9rieure d\u00e9finie \u00e0 l'ELS.</P>";
                            break;
                        }
                        typeResultat = String.valueOf(typeResultat) + "<P>Section inf\u00e9rieure d\u00e9finie \u00e0 l'ELU.</P>";
                        break;
                    }
                }
                h.put("TypeResultat", typeResultat);
                h.put("Section1", new Double(FormatDonnee.FormatDouble(elsPoutres.getSection1())));
                h.put("Section2", new Double(FormatDonnee.FormatDouble(elsPoutres.getSection2())));
                break;
            }
        }
    }

    private void remplirELU(int section, Hashtable h, ELUPoutresClassiques eluPoutres) {
        switch (section) {
            case 0: {
                if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                    h.put("CommentaireSection", "<P>Section en amont</P><P>Section en aval</P>");
                    break;
                }
                if (eluPoutres.getMomentGuELU() > 0.0) {
                    h.put("CommentaireSection", "<P>Section d'acier en amont</P>");
                    break;
                }
                h.put("CommentaireSection", "<P>Section d'acier en aval</P>");
                break;
            }
            case 1: {
                if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                    h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                    break;
                }
                if (eluPoutres.getMomentGuELU() > 0.0) {
                    h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                    break;
                }
                h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                break;
            }
            case 2: {
                if (new Double(FormatDonnee.FormatDouble(eluPoutres.getSection2())) != 0.0 && new Double(FormatDonnee.FormatDouble(eluPoutres.getSection1())) != 0.0) {
                    h.put("CommentaireSection", "<P>Section sup\u00e9rieure</P><P>Section inf\u00e9rieure</P>");
                    break;
                }
                if (eluPoutres.getMomentGuELU() > 0.0) {
                    h.put("CommentaireSection", "<P>Section d'acier sup\u00e9rieure</P>");
                    break;
                }
                h.put("CommentaireSection", "<P>Section d'acier inf\u00e9rieure</P>");
                break;
            }
        }
    }

    public Hashtable getValues() {
        Hashtable<String, Object> h = new Hashtable<String, Object>();
        h.put("StabiliteExterne", this.stabiliteExterne);
        h.put("PlanDeCoupe", this.laCoupe);
        h.put("CasDeCharge", this.leCDC);
        h.put("OptionsDeCalcul", this.options);
        h.put("SectionTalon", this.sectionTalon);
        h.put("SectionVoile", this.sectionVoile);
        h.put("SectionBavolet", this.sectionBavolet);
        h.put("leResDetailleActions", this.leResDetailleActions);
        h.put("leResDetailleTalon", this.leResDetailleTalon);
        h.put("leResDetailleVoile", this.leResDetailleVoile);
        h.put("leResDetailleBavolet", this.leResDetailleBavolet);
        return h;
    }

    public void setValues(Hashtable h) {
        try {
            if (h != null) {
                this.stabiliteExterne = (StabiliteExterne)h.get("StabiliteExterne");
                this.laCoupe = (PlanDeCoupe)h.get("PlanDeCoupe");
                this.leCDC = (CasDeCharge)h.get("CasDeCharge");
                this.options = (OptionsDeCalcul)h.get("OptionsDeCalcul");
                this.sectionTalon = (Vector)h.get("SectionTalon");
                this.sectionVoile = (Vector)h.get("SectionVoile");
                this.sectionBavolet = (Vector)h.get("SectionBavolet");
                this.leResDetailleActions = (TreeMap)h.get("leResDetailleActions");
                this.leResDetailleTalon = (TreeMap)h.get("leResDetailleTalon");
                this.leResDetailleVoile = (TreeMap)h.get("leResDetailleVoile");
                this.leResDetailleBavolet = (TreeMap)h.get("leResDetailleBavolet");
            }
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe Stabilit\u00e9Interne");
            e.printStackTrace();
        }
    }

    public TreeMap getLeResDetailleActions() {
        return this.leResDetailleActions;
    }

    public TreeMap getResDetailleVoile() {
        return this.leResDetailleVoile;
    }

    public TreeMap getResDetailleTalon() {
        return this.leResDetailleTalon;
    }

    public TreeMap getResDetailleBavolet() {
        return this.leResDetailleBavolet;
    }

    public void writeObject(XMLEncoder e) throws IOException, NullPointerException {
        try {
            e.writeObject(this);
        }
        catch (NullPointerException ed) {
            System.out.println("Dans classe projet");
            ed.printStackTrace();
        }
    }

    public void readObject(XMLDecoder d) {
        StabiliteInterne laStabInt = (StabiliteInterne)d.readObject();
        this.setValues(laStabInt.getValues());
    }

    public void setResDetailleActions(TreeMap leResDetailleActions) {
        this.leResDetailleActions = leResDetailleActions;
    }

    public void setResDetailleTalon(TreeMap leResDetailleTalon) {
        this.leResDetailleTalon = leResDetailleTalon;
    }

    public void setResDetailleVoile(TreeMap leResDetailleVoile) {
        this.leResDetailleVoile = leResDetailleVoile;
    }

    public void setResDetailleBavolet(TreeMap leResDetailleBavolet) {
        this.leResDetailleBavolet = leResDetailleBavolet;
    }

    public Vector getSectionVoile() {
        return this.sectionVoile;
    }

    public Vector getSectionTalon() {
        return this.sectionTalon;
    }

    public Vector getSectionBavolet() {
        return this.sectionBavolet;
    }

    public double getGammaS() {
        return this.gammaS;
    }

    public Acier getLeAcier() {
        return this.leAcier;
    }

    public double getHauteurUtile() {
        return this.hauteurUtile;
    }

    public double getHauteurSection() {
        return this.hauteurSection;
    }

    public double getFbuSectAcier() {
        return this.fbuSectAcier;
    }

    public double getFtBeton() {
        return this.ftBeton;
    }

    public double getLongueurElement() {
        return this.longueurElement;
    }

    public double getNuAcier() {
        return this.nuAcier;
    }

    public Beton getLeBeton() {
        return this.leBeton;
    }

    public double getSigmaSu() {
        return this.sigmaSu;
    }

    public void setHauteurUtile(double hauteurUtile) {
        this.hauteurUtile = hauteurUtile;
    }

    public void setHauteurSection(double hauteurSection) {
        this.hauteurSection = hauteurSection;
    }

    public double getSigmaAcierLimite() {
        return this.sigmaAcierLimite;
    }

    private void jbInit() throws Exception {
    }
}

