/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul;

import Castor.Calcul.Actions.SE.StabiliteExterne;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.IOException;
import java.util.Hashtable;
import java.util.TreeMap;
import java.util.Vector;

public class Projet {
    private String nom = "";
    private String maitreOuvrage = "";
    private String maitreOeuvre = "";
    private String intitule = "";
    private String description = "";
    private String dateCreation = "";
    private Vector lesPlansDeCoupes = new Vector();
    private int numPlanDeCoupeEnCours = -1;
    private TreeMap lesFondations = new TreeMap();
    private TreeMap lesMateriauxDeRemblai = new TreeMap();
    private TreeMap lesCoupesComparees = new TreeMap();
    private TreeMap lesCoupesOptimisees = new TreeMap();

    public Projet() {
    }

    public Projet(String nom) {
        this.nom = nom;
    }

    public Hashtable getValues() {
        Hashtable<String, Object> h = new Hashtable<String, Object>();
        h.put("Nom", this.nom);
        h.put("Ma\u00eetre ouvrage", this.maitreOuvrage);
        h.put("Ma\u00eetre d'oeuvre", this.maitreOeuvre);
        h.put("Intitul\u00e9", this.intitule);
        h.put("Description", this.description);
        h.put("DateCreation", this.dateCreation);
        h.put("Coupes", this.lesPlansDeCoupes);
        h.put("Fondations", this.lesFondations);
        h.put("Sols", this.lesMateriauxDeRemblai);
        h.put("CoupesComparees", this.lesCoupesComparees);
        h.put("CoupesOptimisees", this.lesCoupesOptimisees);
        return h;
    }

    public void setValues(Hashtable h) {
        try {
            this.nom = String.valueOf(h.get("Nom"));
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.maitreOuvrage = String.valueOf(h.get("Ma\u00eetre ouvrage"));
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.maitreOeuvre = String.valueOf(h.get("Ma\u00eetre d'oeuvre"));
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.intitule = String.valueOf(h.get("Intitul\u00e9"));
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.description = String.valueOf(h.get("Description"));
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.dateCreation = String.valueOf(h.get("DateCreation"));
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.lesPlansDeCoupes = (Vector)h.get("Coupes");
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.lesFondations = (TreeMap)h.get("Fondations");
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.lesMateriauxDeRemblai = (TreeMap)h.get("Sols");
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.lesCoupesComparees = (TreeMap)h.get("CoupesComparees");
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
        try {
            this.lesCoupesOptimisees = (TreeMap)h.get("CoupesOptimisees");
        }
        catch (NullPointerException e) {
            System.out.println("Dans classe projet");
            e.printStackTrace();
        }
    }

    public String getNom() {
        return this.nom;
    }

    public String getNomCDC() {
        return this.nom;
    }

    public String getMaitreOuvrage() {
        return this.maitreOuvrage;
    }

    public String getMaitreOeuvre() {
        return this.maitreOeuvre;
    }

    public String getIntitule() {
        return this.intitule;
    }

    public String getDateCreation() {
        return this.dateCreation;
    }

    public Vector getlesPlansDeCoupes() {
        return this.lesPlansDeCoupes;
    }

    public void addElement(PlanDeCoupe planDeCoupe) {
        this.lesPlansDeCoupes.addElement(planDeCoupe);
        this.setNumPlanDeCoupeEnCours(this.size() - 1);
    }

    public void setNumPlanDeCoupeEnCours(int i) {
        this.numPlanDeCoupeEnCours = i < this.size() ? i : -1;
    }

    public int getNumPlanDeCoupeEnCours() {
        return this.numPlanDeCoupeEnCours;
    }

    public PlanDeCoupe getPlanDeCoupeEnCours() {
        if (this.numPlanDeCoupeEnCours < 0) {
            return null;
        }
        return (PlanDeCoupe)this.lesPlansDeCoupes.elementAt(this.numPlanDeCoupeEnCours);
    }

    public void setElementAt(PlanDeCoupe planDeCoupe, int i) throws ArrayIndexOutOfBoundsException {
        this.lesPlansDeCoupes.setElementAt(planDeCoupe, i);
        this.setNumPlanDeCoupeEnCours(i);
    }

    public PlanDeCoupe elementAt(int i) throws ArrayIndexOutOfBoundsException {
        return (PlanDeCoupe)this.lesPlansDeCoupes.elementAt(i);
    }

    public void removeElementAt(int i) throws ArrayIndexOutOfBoundsException {
        this.lesPlansDeCoupes.removeElementAt(i);
        if (this.size() != 0) {
            this.setNumPlanDeCoupeEnCours(0);
        }
    }

    public int size() {
        return this.lesPlansDeCoupes.size();
    }

    public TreeMap getLesMateriauxDeRemblai() {
        return this.lesMateriauxDeRemblai;
    }

    public void addMateriauDeRemblai(MRemblai mat) {
        this.lesMateriauxDeRemblai.put(mat.getNom(), mat);
    }

    public MRemblai getMateriauDeRemblai(String nom) {
        return (MRemblai)this.lesMateriauxDeRemblai.get(nom);
    }

    public TreeMap getLesFondations() {
        return this.lesFondations;
    }

    public void addFondation(Fondation fond) {
        this.lesFondations.put(fond.getNom(), fond);
    }

    public Fondation getFondation(String nom) {
        return (Fondation)this.lesFondations.get(nom);
    }

    public void addCoupeComparee(PlanDeCoupe pdcInitial, PlanDeCoupe pdcCompare) {
        this.lesCoupesComparees.put(pdcInitial.getNom(), pdcCompare);
    }

    public void writeObject(XMLEncoder e) throws IOException, NullPointerException {
        try {
            Vector<Vector> sauv = new Vector<Vector>();
            int i = 0;
            while (i < this.size()) {
                sauv.add(i, this.elementAt(i).getLesSE());
                this.elementAt(i).setLesSE(new Vector());
                ++i;
            }
            e.writeObject(this);
            i = 0;
            while (i < this.size()) {
                this.elementAt(i).setLesSE((Vector)sauv.elementAt(i));
                int j = 0;
                while (j < this.elementAt(i).getLesSE().size()) {
                    e.writeObject(((StabiliteExterne)this.elementAt(i).getLesSE().elementAt(j)).getTousLesResDetailles());
                    ++j;
                }
                ++i;
            }
        }
        catch (NullPointerException ed) {
            System.out.println("NullPointer dans projet");
            ed.printStackTrace();
        }
    }

    public void readObject(XMLDecoder d) {
        Projet leProjet = (Projet)d.readObject();
        this.setValues(leProjet.getValues());
    }

    public boolean verifieExistenceNomPDC(String nomPDC) {
        boolean OK = false;
        if (this.size() > 0) {
            int i = 0;
            while (i < this.size()) {
                if (this.elementAt(i).getNom().equals(nomPDC)) {
                    OK = true;
                }
                ++i;
            }
        }
        return OK;
    }

    public TreeMap getLesCoupesComparees() {
        return this.lesCoupesComparees;
    }

    public TreeMap getLesCoupesOptimisees() {
        return this.lesCoupesOptimisees;
    }

    public String getDescription() {
        return this.description;
    }
}

