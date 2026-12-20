/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.ActionSituation;
import Castor.Calcul.Actions.SE.ELSDecompSol;
import Castor.Calcul.Actions.SE.ELSMobSol;
import Castor.Calcul.Actions.SE.ELUGlissement;
import Castor.Calcul.Actions.SE.ELUMobSol;
import Castor.Calcul.Actions.SE.ELURenversement;
import Castor.Calcul.Actions.SE.EtatLimiteSE;
import Castor.Calcul.Actions.SE.SituationAccidentelle;
import Castor.Calcul.Actions.SE.SituationDurable;
import Castor.Calcul.Actions.SE.SituationEnCoursDeConstruction;
import Castor.Calcul.Actions.SE.SituationTransitoire;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;

public class StabiliteExterne {
    public PlanDeCoupe laCoupe;
    public CasDeCharge leCDC;
    public OptionsDeCalcul options;
    private int situation;
    private ActionSituation actionSituationEnHumide;
    private ActionSituation actionSituationEnSature;
    public ELUMobSol eluMobSol;
    public ELSMobSol elsMobSol;
    private TreeMap leResDetailleActions;
    private TreeMap leResDetailleELUMobSol;
    private TreeMap leResDetailleELSMobSol;
    private TreeMap leResDetailleELURenversement;
    private TreeMap leResDetailleELSDecompSol;
    private TreeMap leResDetailleELUGlissement;
    private Vector lesEtatLimiteSE = new Vector();
    private Vector resGlob = new Vector();
    private boolean rankineSI;

    public StabiliteExterne() {
    }

    public StabiliteExterne(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options) {
        this.laCoupe = laCoupe;
        this.leCDC = leCDC;
        this.options = options;
        this.situation = leCDC.getSituation();
        switch (this.situation) {
            case 0: {
                this.actionSituationEnHumide = new SituationDurable(laCoupe, leCDC, options);
                this.actionSituationEnSature = new SituationDurable(laCoupe, leCDC, options);
                break;
            }
            case 1: {
                this.actionSituationEnHumide = new SituationTransitoire(laCoupe, leCDC, options);
                this.actionSituationEnSature = new SituationTransitoire(laCoupe, leCDC, options);
                break;
            }
            case 2: {
                this.actionSituationEnHumide = new SituationAccidentelle(laCoupe, leCDC, options);
                this.actionSituationEnSature = new SituationAccidentelle(laCoupe, leCDC, options);
                break;
            }
            case 3: {
                this.actionSituationEnHumide = new SituationEnCoursDeConstruction(laCoupe, leCDC, options);
                this.actionSituationEnSature = new SituationEnCoursDeConstruction(laCoupe, leCDC, options);
            }
        }
        this.lesEtatLimiteSE = new Vector();
        this.eluMobSol = new ELUMobSol(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options);
        this.lesEtatLimiteSE.addElement(this.eluMobSol);
        this.lesEtatLimiteSE.addElement(new ELURenversement(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options));
        if (leCDC.getSituation() != 2 && (leCDC.getSituation() != 3 || leCDC.isTypeEcoulement())) {
            this.elsMobSol = new ELSMobSol(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options);
            this.lesEtatLimiteSE.addElement(this.elsMobSol);
            this.lesEtatLimiteSE.addElement(new ELSDecompSol(laCoupe, leCDC, this.elsMobSol));
        }
        this.lesEtatLimiteSE.addElement(new ELUGlissement(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options, this.eluMobSol));
    }

    public StabiliteExterne(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options, boolean rankineSI) {
        this.laCoupe = laCoupe;
        this.leCDC = leCDC;
        this.options = options;
        this.rankineSI = true;
        this.situation = leCDC.getSituation();
        switch (this.situation) {
            case 0: {
                this.actionSituationEnHumide = new SituationDurable(laCoupe, leCDC, options, true);
                this.actionSituationEnSature = new SituationDurable(laCoupe, leCDC, options, true);
                break;
            }
            case 1: {
                this.actionSituationEnHumide = new SituationTransitoire(laCoupe, leCDC, options, true);
                this.actionSituationEnSature = new SituationTransitoire(laCoupe, leCDC, options, true);
                break;
            }
            case 2: {
                this.actionSituationEnHumide = new SituationAccidentelle(laCoupe, leCDC, options, true);
                this.actionSituationEnSature = new SituationAccidentelle(laCoupe, leCDC, options, true);
                break;
            }
            case 3: {
                this.actionSituationEnHumide = new SituationEnCoursDeConstruction(laCoupe, leCDC, options, true);
                this.actionSituationEnSature = new SituationEnCoursDeConstruction(laCoupe, leCDC, options, true);
            }
        }
        this.lesEtatLimiteSE = new Vector();
        this.eluMobSol = new ELUMobSol(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options);
        this.lesEtatLimiteSE.addElement(this.eluMobSol);
        this.lesEtatLimiteSE.addElement(new ELURenversement(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options));
        if (leCDC.getSituation() != 2 && (leCDC.getSituation() != 3 || leCDC.isTypeEcoulement())) {
            this.elsMobSol = new ELSMobSol(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options);
            this.lesEtatLimiteSE.addElement(this.elsMobSol);
            this.lesEtatLimiteSE.addElement(new ELSDecompSol(laCoupe, leCDC, this.elsMobSol));
        }
        this.lesEtatLimiteSE.addElement(new ELUGlissement(laCoupe, leCDC, this.actionSituationEnHumide, this.actionSituationEnSature, options, this.eluMobSol));
    }

    public Hashtable getValues() {
        Hashtable<String, Object> h = new Hashtable<String, Object>();
        h.put("PlanDeCoupe", this.laCoupe);
        h.put("CasDeCharge", this.leCDC);
        h.put("OptionsDeCalcul", this.options);
        h.put("ActionSituationEnHumide", this.actionSituationEnHumide);
        h.put("leResDetailleActions", this.leResDetailleActions);
        h.put("leResDetailleELSDecompSol", this.leResDetailleELSDecompSol);
        h.put("leResDetailleELSMobSol", this.leResDetailleELSMobSol);
        h.put("leResDetailleELUGlissement", this.leResDetailleELUGlissement);
        h.put("leResDetailleELUMobSol", this.leResDetailleELUMobSol);
        h.put("leResDetailleELURenversement", this.leResDetailleELURenversement);
        h.put("lesEtatLimiteSE", this.lesEtatLimiteSE);
        h.put("resGlob", this.resGlob);
        h.put("situation", new Integer(this.situation));
        return h;
    }

    public void setValues(Hashtable h) {
        if (h != null) {
            this.laCoupe = (PlanDeCoupe)h.get("PlanDeCoupe");
            this.leCDC = (CasDeCharge)h.get("CasDeCharge");
            this.options = (OptionsDeCalcul)h.get("OptionsDeCalcul");
            this.actionSituationEnHumide = (ActionSituation)h.get("ActionSituationEnHumide");
            this.leResDetailleActions = (TreeMap)h.get("leResDetailleActions");
            this.leResDetailleELSDecompSol = (TreeMap)h.get("leResDetailleELSDecompSol");
            this.leResDetailleELSMobSol = (TreeMap)h.get("leResDetailleELSMobSol");
            this.leResDetailleELUGlissement = (TreeMap)h.get("leResDetailleELUGlissement");
            this.leResDetailleELUMobSol = (TreeMap)h.get("leResDetailleELUMobSol");
            this.leResDetailleELURenversement = (TreeMap)h.get("leResDetailleELURenversement");
            this.lesEtatLimiteSE = (Vector)h.get("lesEtatLimiteSE");
            this.resGlob = (Vector)h.get("resGlob");
            this.situation = Integer.parseInt((String)h.get("situation"));
        }
    }

    public void verifierStabiliteExterne() {
        this.actionSituationEnHumide.miseAJourListeActionEnHumide();
        this.actionSituationEnSature.miseAJourListeActionEnSature();
        Enumeration enumeration = this.lesEtatLimiteSE.elements();
        int i = 0;
        while (i < this.lesEtatLimiteSE.size()) {
            EtatLimiteSE etat = (EtatLimiteSE)enumeration.nextElement();
            etat.verifierEtatEquilibre();
            this.resGlob.addElement(new Boolean(etat.isEtatEquilibre()));
            ++i;
        }
    }

    public void miseAJourResDetaille() {
        if (this.leResDetailleActions == null) {
            this.leResDetailleActions = new TreeMap();
        }
        if (this.leResDetailleELUMobSol == null) {
            this.leResDetailleELUMobSol = new TreeMap();
        }
        if (this.leResDetailleELURenversement == null) {
            this.leResDetailleELURenversement = new TreeMap();
        }
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            if (this.leResDetailleELSMobSol == null) {
                this.leResDetailleELSMobSol = new TreeMap();
            }
            if (this.leResDetailleELSDecompSol == null) {
                this.leResDetailleELSDecompSol = new TreeMap();
            }
        }
        if (this.leResDetailleELUGlissement == null) {
            this.leResDetailleELUGlissement = new TreeMap();
        }
        this.actionSituationEnHumide.miseAJourResDetaille(this.leResDetailleActions);
        ELUMobSol eluMobSol = (ELUMobSol)this.lesEtatLimiteSE.elementAt(0);
        eluMobSol.miseAJourResDetaille(this.leResDetailleELUMobSol);
        ELURenversement eluRenversement = (ELURenversement)this.lesEtatLimiteSE.elementAt(1);
        eluRenversement.miseAJourResDetaille(this.leResDetailleELURenversement);
        if (this.leCDC.getSituation() != 2 && (this.leCDC.getSituation() != 3 || this.leCDC.isTypeEcoulement())) {
            ELSMobSol elsMobSol = (ELSMobSol)this.lesEtatLimiteSE.elementAt(2);
            elsMobSol.miseAJourResDetaille(this.leResDetailleELSMobSol);
            ELSDecompSol elsDecompSol = (ELSDecompSol)this.lesEtatLimiteSE.elementAt(3);
            elsDecompSol.miseAJourResDetaille(this.leResDetailleELSDecompSol);
            ELUGlissement eluGlissement = (ELUGlissement)this.lesEtatLimiteSE.elementAt(4);
            eluGlissement.miseAJourResDetaille(this.leResDetailleELUGlissement);
        } else {
            ELUGlissement eluGlissement = (ELUGlissement)this.lesEtatLimiteSE.elementAt(2);
            eluGlissement.miseAJourResDetaille(this.leResDetailleELUGlissement);
        }
    }

    public TreeMap getLeResDetailleActions() {
        return this.leResDetailleActions;
    }

    public TreeMap getResDetailleELUMobSol() {
        return this.leResDetailleELUMobSol;
    }

    public TreeMap getResDetailleELSMobSol() {
        return this.leResDetailleELSMobSol;
    }

    public TreeMap getResDetailleELURenversement() {
        return this.leResDetailleELURenversement;
    }

    public TreeMap getResDetailleELSDecompSol() {
        return this.leResDetailleELSDecompSol;
    }

    public TreeMap getResDetailleELUGlissement() {
        return this.leResDetailleELUGlissement;
    }

    public Vector getTousLesResDetailles() {
        Vector<TreeMap> v = new Vector<TreeMap>();
        v.addElement(this.leResDetailleActions);
        v.addElement(this.leResDetailleELUMobSol);
        v.addElement(this.leResDetailleELSMobSol);
        v.addElement(this.leResDetailleELURenversement);
        v.addElement(this.leResDetailleELSDecompSol);
        v.addElement(this.leResDetailleELUGlissement);
        return v;
    }

    public Vector getResGlob() {
        return this.resGlob;
    }

    public void writeObject(XMLEncoder e) throws IOException {
        try {
            e.writeObject(this);
        }
        catch (NullPointerException ed) {
            System.out.println("NullPointer dans stabilite externe");
            ed.printStackTrace();
        }
    }

    public void readObject(XMLDecoder d) {
        StabiliteExterne laStabExt = (StabiliteExterne)d.readObject();
        this.setValues(laStabExt.getValues());
    }

    public void setLeResDetailleActions(TreeMap leResDetailleActions) {
        this.leResDetailleActions = leResDetailleActions;
    }

    public void setLeResDetailleELSDecompSol(TreeMap leResDetailleELSDecompSol) {
        this.leResDetailleELSDecompSol = leResDetailleELSDecompSol;
    }

    public void setLeResDetailleELSMobSol(TreeMap leResDetailleELSMobSol) {
        this.leResDetailleELSMobSol = leResDetailleELSMobSol;
    }

    public void setLeResDetailleELUGlissement(TreeMap leResDetailleELUGlissement) {
        this.leResDetailleELUGlissement = leResDetailleELUGlissement;
    }

    public void setLeResDetailleELUMobSol(TreeMap leResDetailleELUMobSol) {
        this.leResDetailleELUMobSol = leResDetailleELUMobSol;
    }

    public void setLeResDetailleELURenversement(TreeMap leResDetailleELURenversement) {
        this.leResDetailleELURenversement = leResDetailleELURenversement;
    }

    public void setLesEtatLimiteSE(Vector lesEtatLimiteSE) {
        this.lesEtatLimiteSE = lesEtatLimiteSE;
    }

    public ActionSituation getActionSituationEnHumide() {
        return this.actionSituationEnHumide;
    }

    public ActionSituation getActionSituationEnSature() {
        return this.actionSituationEnSature;
    }

    public void setActionSituationEnHumide(ActionSituation actionSituation) {
        this.actionSituationEnHumide = actionSituation;
    }

    public void setActionSituationEnSature(ActionSituation actionSituation) {
        this.actionSituationEnSature = actionSituation;
    }

    public void miseAJourActionSituationEnHumide() {
        this.actionSituationEnHumide.miseAJourListeActionEnHumide();
    }

    public void miseAJourActionSituationEnSature() {
        this.actionSituationEnSature.miseAJourListeActionEnSature();
    }

    public void setrankineSI(boolean rankineSI) {
        this.rankineSI = rankineSI;
    }
}

