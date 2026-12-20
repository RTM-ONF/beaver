/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Donnees;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Actions.SI.StabiliteInterne;
import Castor.Calcul.Donnees.Acier;
import Castor.Calcul.Donnees.Beton;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.GestionAffichage.GestionDate;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Collection;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;

public abstract class PlanDeCoupe {
    public static final int STRUCTAUTOSTABLE = 0;
    public static final int STRUCTPOIDS = 1;
    public static final int NO_DONNEES = 0;
    public static final int DONNEES = 1;
    public static final int VERIF_STAB_EXT_SYNTH = 2;
    public static final int VERIF_STAB_EXT_DET = 3;
    public static final int VERIF_STAB_EXT_EXP = 4;
    public static final int VERIF_STAB_INT_EXP = 5;
    public static final int VERIF_STAB_INT_SYNTH = 6;
    public static final int COMP_STRUCT = 7;
    public static final int OPT = 8;
    private String nom = "";
    private String dateSaisie = "";
    private String dateCalcul = "";
    private TreeMap lesCDC = new TreeMap();
    private Vector lesSE = new Vector();
    private Vector lesSI = new Vector();
    private Beton leBeton = new Beton();
    private Acier leAcier = new Acier();
    private double longBaseSemelle = 0.0;
    private int typeStructure = 0;
    private boolean stabExtCalc = false;
    private boolean stabIntCalc = false;
    private boolean stabOpt = false;
    private boolean stabComp = false;
    private boolean matDefinis = false;
    private int affichageEnCours = 0;
    private String resSynth = "";
    private String resDetail = "";
    private String resExpert = "";
    private String resSynthSI = "";
    private String resExpertSI = "";
    private TreeMap resOpt = new TreeMap();
    private String resCS = "";
    private String donnees = "";
    private OptionsDeCalcul options = new OptionsDeCalcul();
    private Vector sectionsTalon = new Vector();
    private Vector sectionsVoile = new Vector();
    private Vector sectionsBavolet = new Vector();

    public PlanDeCoupe() {
    }

    public PlanDeCoupe(String nom) {
        this.nom = nom;
    }

    public Hashtable getValues() {
        Hashtable<String, Object> h = new Hashtable<String, Object>();
        h.put("Type structure", new Integer(this.typeStructure));
        h.put("nom", this.nom);
        h.put("dateSaisie", this.dateSaisie);
        h.put("dateCalcul", this.dateCalcul);
        h.put("Beton", this.leBeton);
        h.put("Acier", this.leAcier);
        h.put("Stabilites externes", this.lesSE);
        h.put("Stabilites internes", this.lesSI);
        h.put("Cas de charge", this.lesCDC);
        h.put("options", this.options);
        h.put("Donnees", this.donnees);
        h.put("resCS", this.resCS);
        h.put("resOpt", this.resOpt);
        h.put("resExpertSI", this.resExpertSI);
        h.put("resSynthSI", this.resSynthSI);
        h.put("resExpert", this.resExpert);
        h.put("resDetail", this.resDetail);
        h.put("resSynth", this.resSynth);
        h.put("StabExtCalc", new Boolean(this.stabExtCalc));
        h.put("StabIntCalc", new Boolean(this.stabIntCalc));
        h.put("StabOpt", new Boolean(this.stabOpt));
        h.put("StabComp", new Boolean(this.stabComp));
        h.put("MatDefinis", new Boolean(this.matDefinis));
        h.put("AffichageEnCours", new Integer(this.affichageEnCours));
        return h;
    }

    public void setValues(Hashtable h) {
        try {
            this.typeStructure = (Integer)h.get("Type structure");
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("nom") != null) {
                this.nom = (String)h.get("nom");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("dateSaisie") != null) {
                this.dateSaisie = (String)h.get("dateSaisie");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("dateCalcul") != null) {
                this.dateCalcul = (String)h.get("dateCalcul");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("Beton") != null) {
                this.leBeton = (Beton)h.get("Beton");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("Acier") != null) {
                this.leAcier = (Acier)h.get("Acier");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("Stabilites externes") != null) {
                this.lesSE = (Vector)h.get("Stabilites externes");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("Stabilites internes") != null) {
                this.lesSI = (Vector)h.get("Stabilites internes");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("Cas de charge") != null) {
                this.lesCDC = (TreeMap)h.get("Cas de charge");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("options") != null) {
                this.options = (OptionsDeCalcul)h.get("options");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("Donnees") != null) {
                this.donnees = (String)h.get("Donnees");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("resCS") != null) {
                this.resCS = (String)h.get("resCS");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("resOpt") != null) {
                this.resOpt = (TreeMap)h.get("resOpt");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("resExpertSI") != null) {
                this.resExpertSI = (String)h.get("resExpertSI");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("resSynthSI") != null) {
                this.resSynthSI = (String)h.get("resSynthSI");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("resSynth") != null) {
                this.resSynth = (String)h.get("resSynth");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("resDetail") != null) {
                this.resDetail = (String)h.get("resDetail");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("resExpert") != null) {
                this.resExpert = (String)h.get("resExpert");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("AffichageEnCours") != null) {
                this.affichageEnCours = (Integer)h.get("AffichageEnCours");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("StabExtCalc") != null) {
                this.stabExtCalc = (Boolean)h.get("StabExtCalc");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("StabIntCalc") != null) {
                this.stabIntCalc = (Boolean)h.get("StabIntCalc");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("StabOpt") != null) {
                this.stabOpt = (Boolean)h.get("StabOpt");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("StabComp") != null) {
                this.stabComp = (Boolean)h.get("StabComp");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
        try {
            if (h.get("MatDefinis") != null) {
                this.matDefinis = (Boolean)h.get("MatDefinis");
            }
        }
        catch (NullPointerException e) {
            System.out.println("classe PlanDeCoupe");
            e.printStackTrace();
        }
    }

    public int getTypeStructure() {
        return this.typeStructure;
    }

    public Beton getLeBeton() {
        return this.leBeton;
    }

    public void setBeton(Beton leBeton) {
        this.leBeton = leBeton;
    }

    public void setAcier(Acier leAcier) {
        this.leAcier = leAcier;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return this.nom;
    }

    public OptionsDeCalcul getOptions() {
        return this.options;
    }

    public void setOptions(OptionsDeCalcul options) {
        this.options = options;
    }

    public TreeMap getLesCDC() {
        return this.lesCDC;
    }

    public void setLesCDC(TreeMap lesCDC) {
        this.lesCDC = lesCDC;
    }

    public void addCdc(CasDeCharge cdc) {
        this.lesCDC.put(cdc.getNom(), cdc);
    }

    public CasDeCharge getCdc(String n) {
        return (CasDeCharge)this.lesCDC.get(n);
    }

    public int getPosCDC(String n) {
        if (!this.lesCDC.containsKey(n)) {
            return -1;
        }
        Vector v = new Vector(this.lesCDC.values());
        int i = 0;
        while (!((CasDeCharge)v.elementAt(i)).getNom().equals(n)) {
            ++i;
        }
        return i;
    }

    public void removeCdc(String n) {
        this.lesCDC.remove(n);
    }

    public int cdcCount() {
        return this.lesCDC.size();
    }

    public Vector getLesSE() {
        return this.lesSE;
    }

    public void setLesSE(Vector lesSE) {
        this.lesSE = lesSE;
    }

    public void writeObject(XMLEncoder e) throws IOException, NullPointerException {
        try {
            e.writeObject(this);
        }
        catch (NullPointerException ed) {
            System.out.println("Classe plan de coupe");
            ed.printStackTrace();
        }
    }

    public void readObject(XMLDecoder d) {
        PlanDeCoupe lePlanDeCoupe = (PlanDeCoupe)d.readObject();
    }

    public void miseAJourSaisie() {
        this.setDateSaisie(GestionDate.affDate());
        this.setStabExtCalc(false);
        this.setStabIntCalc(false);
        this.setStabOpt(false);
        this.setStabComp(false);
    }

    private void viderLesSE() {
        try {
            this.lesSE.removeAllElements();
        }
        catch (NullPointerException e) {
            this.lesSE = new Vector();
        }
    }

    private void viderLesSI() {
        try {
            this.lesSI.removeAllElements();
        }
        catch (NullPointerException e) {
            this.lesSI = new Vector();
        }
    }

    public void calculerStabExtPC() {
        this.viderLesSE();
        Collection e = this.lesCDC.values();
        for (CasDeCharge leCDC : e) {
            StabiliteExterne stabExterne = new StabiliteExterne(this, leCDC, this.options);
            stabExterne.verifierStabiliteExterne();
            this.lesSE.addElement(stabExterne);
        }
        this.stabExtCalc = true;
    }

    public void calculerStabIntPC() {
        this.viderLesSI();
        int i = 0;
        while (i < this.lesSE.size()) {
            StabiliteInterne stabInterne = new StabiliteInterne((StabiliteExterne)this.lesSE.elementAt(i), this.sectionsTalon, this.sectionsVoile, this.sectionsBavolet);
            stabInterne.verifierStabiliteInterne();
            this.lesSI.add(stabInterne);
            ++i;
        }
        this.stabIntCalc = true;
        this.setDateCalcul(GestionDate.affDate());
    }

    public void setStabExtCalc(boolean stabExtCalc) {
        this.stabExtCalc = stabExtCalc;
    }

    public String getResDetail() {
        return this.resDetail;
    }

    public String getResExpert() {
        return this.resExpert;
    }

    public String getResSynth() {
        return this.resSynth;
    }

    public void setResDetail(String resDetail) {
        this.resDetail = resDetail;
    }

    public void setResExpert(String resExpert) {
        this.resExpert = resExpert;
    }

    public void setResSynth(String resSynth) {
        this.resSynth = resSynth;
    }

    public void setAffichageEnCours(int affiEnCours) {
        this.affichageEnCours = affiEnCours;
    }

    public int getAffichageEnCours() {
        return this.affichageEnCours;
    }

    public void setResExpertSI(String resExpertSI) {
        this.resExpertSI = resExpertSI;
    }

    public String getResExpertSI() {
        return this.resExpertSI;
    }

    public String getResCS() {
        return this.resCS;
    }

    public void setResOpt(TreeMap resOpt) {
        this.resOpt = resOpt;
    }

    public TreeMap getResOpt() {
        return this.resOpt;
    }

    public String getResSynthSI() {
        return this.resSynthSI;
    }

    public void setResSynthSI(String resSynthSI) {
        this.resSynthSI = resSynthSI;
    }

    public void setResCS(String resCS) {
        this.resCS = resCS;
    }

    public String getDonnees() {
        return this.donnees;
    }

    public void setDonnees(String donnees) {
        this.donnees = donnees;
    }

    public boolean isStabOpt() {
        return this.stabOpt;
    }

    public void setStabOpt(boolean StabOpt) {
        this.stabOpt = StabOpt;
    }

    public boolean isStabIntCalc() {
        return this.stabIntCalc;
    }

    public void setStabIntCalc(boolean StabIntCalc) {
        this.stabIntCalc = StabIntCalc;
    }

    public boolean isStabExtCalc() {
        return this.stabExtCalc;
    }

    public boolean isStabComp() {
        return this.stabComp;
    }

    public void setStabComp(boolean stabComp) {
        this.stabComp = stabComp;
    }

    public Vector getLesSI() {
        return this.lesSI;
    }

    public void setLesSI(Vector lesSI) {
        this.lesSI = lesSI;
    }

    public abstract TreeMap verifDonneesAvantCalcul();

    public abstract double getHautTotale();

    public abstract double getEpaisBeche();

    public abstract double getEpaisCuvette();

    public abstract double getEpaisSemelle();

    public abstract double getEpaisVoile();

    public abstract double getFruitAmont();

    public abstract double getFruitAval();

    public abstract double getHautBeche();

    public abstract double getLongBavolet();

    public abstract double getLongCuvette();

    public abstract double getLongTalon();

    public abstract boolean getTypeCuvette();

    public abstract void setHautTotale(double var1);

    public abstract void setEpaisBeche(double var1);

    public abstract void setEpaisCuvette(double var1);

    public abstract void setEpaisSemelle(double var1);

    public abstract void setEpaisVoile(double var1);

    public abstract void setFruitAmont(double var1);

    public abstract void setFruitAval(double var1);

    public abstract void setHautBeche(double var1);

    public abstract void setLongBavolet(double var1);

    public abstract void setLongCuvette(double var1);

    public abstract void setLongTalon(double var1);

    public Acier getLeAcier() {
        return this.leAcier;
    }

    public abstract double getLongBaseSemelle();

    public abstract void setLongBaseSemelle(double var1);

    public void setTypeStructure(int typeStructure) {
        this.typeStructure = typeStructure;
    }

    public String getStructure() {
        String nomStructure = "";
        if (this instanceof CoupeAutostablePoids) {
            switch (this.typeStructure) {
                case 0: {
                    nomStructure = "Autostable";
                    break;
                }
                case 1: {
                    nomStructure = "Poids";
                    break;
                }
                default: {
                    nomStructure = "Inconnue";
                }
            }
        }
        return nomStructure;
    }

    public Vector getSectionsBavolet() {
        return this.sectionsBavolet;
    }

    public Vector getSectionsTalon() {
        return this.sectionsTalon;
    }

    public Vector getSectionsVoile() {
        return this.sectionsVoile;
    }

    public void setSectionsVoile(Vector sectiVoile) {
        this.sectionsVoile = sectiVoile;
    }

    public void setSectionsTalon(Vector sectiTalon) {
        this.sectionsTalon = sectiTalon;
    }

    public void setSectionsBavolet(Vector sectiBavolet) {
        this.sectionsBavolet = sectiBavolet;
    }

    public String getDateSaisie() {
        return this.dateSaisie;
    }

    public void setDateSaisie(String dateSaisie) {
        this.dateSaisie = dateSaisie;
    }

    public boolean isMatDefinis() {
        return this.matDefinis;
    }

    public void setMatDefinis(boolean matDefinis) {
        this.matDefinis = matDefinis;
    }

    public String getDateCalcul() {
        return this.dateCalcul;
    }

    public void setDateCalcul(String dateCalcul) {
        this.dateCalcul = dateCalcul;
    }

    public static int cdcNonCoursConstr(PlanDeCoupe lePdc) {
        int retour = -1;
        TreeMap lesCDC = lePdc.getLesCDC();
        if (!lesCDC.isEmpty()) {
            Vector v = new Vector(lesCDC.values());
            int i = 0;
            while (i < v.size()) {
                if (((CasDeCharge)v.elementAt(i)).getSituation() != 3) break;
                ++i;
            }
            if (i != v.size()) {
                retour = i;
            }
        }
        return retour;
    }

    public static void modifRemblai(PlanDeCoupe lePdc, int indice) {
        TreeMap lesCDC = lePdc.getLesCDC();
        if (!lesCDC.isEmpty()) {
            Vector v = new Vector(lesCDC.values());
            MRemblai m = ((CasDeCharge)v.elementAt(indice)).getLeSol();
            while (indice < v.size()) {
                CasDeCharge c = (CasDeCharge)v.elementAt(indice);
                ((CasDeCharge)lesCDC.get(c.getNom())).setLeSol(m);
                ++indice;
            }
        }
    }

    public static void modifFondation(PlanDeCoupe lePdc, int indice) {
        TreeMap lesCDC = lePdc.getLesCDC();
        if (!lesCDC.isEmpty()) {
            Vector cdcValues = new Vector(lesCDC.values());
            Fondation fond = ((CasDeCharge)cdcValues.elementAt(indice)).getLaFondation();
            int i = indice + 1;
            while (i < cdcValues.size()) {
                CasDeCharge cas = (CasDeCharge)cdcValues.elementAt(i);
                ((CasDeCharge)lesCDC.get(cas.getNom())).setLaFondation(fond);
                ++i;
            }
        }
    }

    public CasDeCharge getCDCIndice(int indice) {
        TreeMap lesCDC = this.getLesCDC();
        if (!lesCDC.isEmpty()) {
            Vector v = new Vector(lesCDC.values());
            return (CasDeCharge)v.elementAt(indice);
        }
        return null;
    }
}

