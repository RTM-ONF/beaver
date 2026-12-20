/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Actions.ChoixTheoriePous;
import Castor.Calcul.Actions.SE.G1_PoidPropre;
import Castor.Calcul.Actions.SE.G21_PoidAtter;
import Castor.Calcul.Actions.SE.G22_PousAtter;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.TreeMap;
import java.util.Vector;

public abstract class ActionSituation {
    protected PlanDeCoupe laCoupe;
    protected CasDeCharge leCDC;
    protected OptionsDeCalcul options;
    protected ChoixTheoriePous leChoixTheoriePous;
    private TreeMap lesActions;
    private double resHorGPousTer = 0.0;
    private double resHorGPseudo = 0.0;
    private double resHorQFA = 0.0;
    private double resVerGPoi = 0.0;
    private double resVerGPousTer = 0.0;
    private double resVerGPseudoAsc = 0.0;
    private double resVerGPseudoDesc = 0.0;
    private double resVerQFA = 0.0;
    private double momStabGPoi = 0.0;
    private double momStabGPousTer = 0.0;
    private double momStabGPseudo = 0.0;
    private double momStabQFA = 0.0;
    private double momRenvGPousTer = 0.0;
    private double momRenvGPseudo = 0.0;
    private double momRenvQFA = 0.0;
    protected boolean isRankine;

    public ActionSituation() {
    }

    public ActionSituation(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options) {
        this.laCoupe = laCoupe;
        this.leCDC = leCDC;
        this.options = options;
        this.lesActions = new TreeMap();
        this.isRankine = false;
    }

    public ActionSituation(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options, boolean rankineSI) {
        this.laCoupe = laCoupe;
        this.leCDC = leCDC;
        this.options = options;
        this.lesActions = new TreeMap();
        this.isRankine = true;
    }

    public void remplirListeAction() {
        if (this.isRankine) {
            this.viderListeAction();
            this.addAction("G1", new G1_PoidPropre(this.laCoupe, this.options));
            if (!this.leCDC.isDejaugeage() && this.leCDC.getSituation() != 3) {
                this.leChoixTheoriePous = new ChoixTheoriePous(this.laCoupe, this.leCDC, true);
                this.addAction("G22", new G22_PousAtter(this.laCoupe, this.leCDC, this.leChoixTheoriePous, this.options, true));
                this.addAction("G21", new G21_PoidAtter(this.laCoupe, this.leCDC, this.leChoixTheoriePous, true));
            }
        } else {
            this.viderListeAction();
            this.addAction("G1", new G1_PoidPropre(this.laCoupe, this.options));
            if (!this.leCDC.isDejaugeage() && this.leCDC.getSituation() != 3) {
                this.leChoixTheoriePous = new ChoixTheoriePous(this.laCoupe, this.leCDC);
                this.addAction("G22", new G22_PousAtter(this.laCoupe, this.leCDC, this.leChoixTheoriePous, this.options));
                this.addAction("G21", new G21_PoidAtter(this.laCoupe, this.leCDC, this.leChoixTheoriePous));
            }
        }
    }

    public void viderListeAction() {
        this.lesActions.clear();
    }

    public void addAction(String cle, Action action) {
        this.lesActions.put(cle, action);
    }

    public boolean estVide() {
        return this.lesActions.isEmpty();
    }

    public void faireBilanEnHumide() {
        this.initialiserBilan();
        if (this.lesActions.containsKey("G1")) {
            this.resVerGPoi += ((Action)this.lesActions.get("G1")).getIntensiteV();
            this.momStabGPoi += ((Action)this.lesActions.get("G1")).getMomentV();
        }
        if (this.lesActions.containsKey("G21")) {
            this.resVerGPoi += ((Action)this.lesActions.get("G21")).getIntensiteVHumide();
            this.momStabGPoi += ((Action)this.lesActions.get("G21")).getMomentVHumide();
        }
        if (this.lesActions.containsKey("G22")) {
            this.resVerGPousTer += ((Action)this.lesActions.get("G22")).getIntensiteVHumide();
            this.momStabGPousTer += ((Action)this.lesActions.get("G22")).getMomentVHumide();
            this.resHorGPousTer += ((Action)this.lesActions.get("G22")).getIntensiteHHumide();
            this.momRenvGPousTer += ((Action)this.lesActions.get("G22")).getMomentHHumide();
        }
        if (this.lesActions.containsKey("G31")) {
            this.resVerGPseudoDesc += ((Action)this.lesActions.get("G31")).getIntensiteV();
            this.momStabGPseudo += ((Action)this.lesActions.get("G31")).getMomentV();
        }
        if (this.lesActions.containsKey("G32")) {
            this.resHorGPseudo += ((Action)this.lesActions.get("G32")).getIntensiteH();
            this.momRenvGPseudo += ((Action)this.lesActions.get("G32")).getMomentH();
        }
        if (this.lesActions.containsKey("G33")) {
            this.resVerGPseudoAsc -= ((Action)this.lesActions.get("G33")).getIntensiteV();
            this.momRenvGPseudo += ((Action)this.lesActions.get("G33")).getMomentH();
        }
        if (this.lesActions.containsKey("Q11")) {
            this.resVerQFA += ((Action)this.lesActions.get("Q11")).getIntensiteV();
            this.momStabQFA += ((Action)this.lesActions.get("Q11")).getMomentV();
            this.resHorQFA += ((Action)this.lesActions.get("Q11")).getIntensiteH();
            this.momRenvQFA += ((Action)this.lesActions.get("Q11")).getMomentH();
        }
        if (this.lesActions.containsKey("Q12")) {
            this.resVerQFA += ((Action)this.lesActions.get("Q12")).getIntensiteV();
            this.momStabQFA += ((Action)this.lesActions.get("Q12")).getMomentV();
        }
        if (this.lesActions.containsKey("Q13")) {
            this.resVerQFA += ((Action)this.lesActions.get("Q13")).getIntensiteV();
            this.momStabQFA += ((Action)this.lesActions.get("Q13")).getMomentV();
            this.resHorQFA += ((Action)this.lesActions.get("Q13")).getIntensiteH();
            this.momRenvQFA += ((Action)this.lesActions.get("Q13")).getMomentH();
        }
    }

    public void faireBilanEnSature() {
        this.initialiserBilan();
        if (this.lesActions.containsKey("G1")) {
            this.resVerGPoi += ((Action)this.lesActions.get("G1")).getIntensiteV();
            this.momStabGPoi += ((Action)this.lesActions.get("G1")).getMomentV();
        }
        if (this.lesActions.containsKey("G21")) {
            this.resVerGPoi += ((Action)this.lesActions.get("G21")).getIntensiteVSature();
            this.momStabGPoi += ((Action)this.lesActions.get("G21")).getMomentVSature();
        }
        if (this.lesActions.containsKey("G22")) {
            this.resVerGPousTer += ((Action)this.lesActions.get("G22")).getIntensiteVSature();
            this.momStabGPousTer += ((Action)this.lesActions.get("G22")).getMomentVSature();
            this.resHorGPousTer += ((Action)this.lesActions.get("G22")).getIntensiteHSature();
            this.momRenvGPousTer += ((Action)this.lesActions.get("G22")).getMomentHSature();
        }
        if (this.lesActions.containsKey("G31")) {
            this.resVerGPseudoDesc += ((Action)this.lesActions.get("G31")).getIntensiteV();
            this.momStabGPseudo += ((Action)this.lesActions.get("G31")).getMomentV();
        }
        if (this.lesActions.containsKey("G32")) {
            this.resHorGPseudo += ((Action)this.lesActions.get("G32")).getIntensiteH();
            this.momRenvGPseudo += ((Action)this.lesActions.get("G32")).getMomentH();
        }
        if (this.lesActions.containsKey("G33")) {
            this.resVerGPseudoAsc -= ((Action)this.lesActions.get("G33")).getIntensiteV();
            this.momRenvGPseudo += ((Action)this.lesActions.get("G33")).getMomentH();
        }
        if (this.lesActions.containsKey("Q11")) {
            this.resVerQFA += ((Action)this.lesActions.get("Q11")).getIntensiteV();
            this.momStabQFA += ((Action)this.lesActions.get("Q11")).getMomentV();
            this.resHorQFA += ((Action)this.lesActions.get("Q11")).getIntensiteH();
            this.momRenvQFA += ((Action)this.lesActions.get("Q11")).getMomentH();
        }
        if (this.lesActions.containsKey("Q12")) {
            this.resVerQFA += ((Action)this.lesActions.get("Q12")).getIntensiteV();
            this.momStabQFA += ((Action)this.lesActions.get("Q12")).getMomentV();
        }
        if (this.lesActions.containsKey("Q13")) {
            this.resVerQFA += ((Action)this.lesActions.get("Q13")).getIntensiteV();
            this.momStabQFA += ((Action)this.lesActions.get("Q13")).getMomentV();
            this.resHorQFA += ((Action)this.lesActions.get("Q13")).getIntensiteH();
            this.momRenvQFA += ((Action)this.lesActions.get("Q13")).getMomentH();
        }
    }

    public void initialiserBilan() {
        this.resVerGPoi = 0.0;
        this.momStabGPoi = 0.0;
        this.resHorGPousTer = 0.0;
        this.resVerGPousTer = 0.0;
        this.momRenvGPousTer = 0.0;
        this.momStabGPousTer = 0.0;
        this.resHorGPseudo = 0.0;
        this.resVerGPseudoAsc = 0.0;
        this.resVerGPseudoDesc = 0.0;
        this.momRenvGPseudo = 0.0;
        this.momStabGPseudo = 0.0;
        this.resHorQFA = 0.0;
        this.resVerQFA = 0.0;
        this.momRenvQFA = 0.0;
        this.momStabQFA = 0.0;
    }

    public void miseAJourListeActionEnHumide() {
        this.remplirListeAction();
        this.faireBilanEnHumide();
    }

    public void miseAJourListeActionEnSature() {
        this.remplirListeAction();
        this.faireBilanEnSature();
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        this.ajouterAction(leResDetaille, "G1");
        this.ajouterAction(leResDetaille, "G21");
        this.ajouterAction(leResDetaille, "G22");
        this.ajouterAction(leResDetaille, "G31");
        this.ajouterAction(leResDetaille, "G32");
        this.ajouterAction(leResDetaille, "G33");
        this.ajouterAction(leResDetaille, "Q11");
        this.ajouterAction(leResDetaille, "Q12");
        this.ajouterAction(leResDetaille, "Q13");
    }

    public void ajouterAction(TreeMap leResDetaille, String nomAction) {
        if (this.lesActions.containsKey(nomAction)) {
            if (nomAction.equals("G21") || nomAction.equals("G22")) {
                Action action = (Action)this.lesActions.get(nomAction);
                Vector liste_Humide = new Vector();
                action.miseAJourResHumide(liste_Humide);
                String nomActionHumide = String.valueOf(nomAction) + "_Humide";
                leResDetaille.put(nomActionHumide, liste_Humide);
                this.ajoutRes(liste_Humide);
                Vector liste_Sature = new Vector();
                action.miseAJourResSature(liste_Sature);
                nomAction = String.valueOf(nomAction) + "_Sature";
                leResDetaille.put(nomAction, liste_Sature);
                this.ajoutRes(liste_Sature);
            } else {
                Action action = (Action)this.lesActions.get(nomAction);
                Vector liste = new Vector();
                action.miseAJourRes(liste);
                leResDetaille.put(nomAction, liste);
                this.ajoutRes(liste);
            }
        }
    }

    public void ajoutRes(Vector ajout) {
        ajout.add(new Double(FormatDonnee.FormatDouble(this.resVerGPoi)));
        ajout.add(new Double(FormatDonnee.FormatDouble(this.resVerGPousTer)));
        ajout.add(new Double(FormatDonnee.FormatDouble(this.resHorGPousTer)));
        ajout.add(new Double(FormatDonnee.FormatDouble(this.momStabGPoi)));
        ajout.add(new Double(FormatDonnee.FormatDouble(this.resHorGPousTer)));
        ajout.add(new Double(FormatDonnee.FormatDouble(this.momRenvGPousTer)));
    }

    public TreeMap GetLesActions() {
        return this.lesActions;
    }

    public double getResHorGPousTer() {
        return this.resHorGPousTer;
    }

    public double getResHorGPseudo() {
        return this.resHorGPseudo;
    }

    public double getResHorQFA() {
        return this.resHorQFA;
    }

    public double getResVerGPoi() {
        return this.resVerGPoi;
    }

    public double getResVerGPousTer() {
        return this.resVerGPousTer;
    }

    public double getResVerGPseudoAsc() {
        return this.resVerGPseudoAsc;
    }

    public double getResVerGPseudoDesc() {
        return this.resVerGPseudoDesc;
    }

    public double getResVerQFA() {
        return this.resVerQFA;
    }

    public double getMomStabGPoi() {
        return this.momStabGPoi;
    }

    public double getMomStabGPousTer() {
        return this.momStabGPousTer;
    }

    public double getMomStabGPseudo() {
        return this.momStabGPseudo;
    }

    public double getMomStabQFA() {
        return this.momStabQFA;
    }

    public double getMomRenvGPousTer() {
        return this.momRenvGPousTer;
    }

    public double getMomRenvGPseudo() {
        return this.momRenvGPseudo;
    }

    public double getMomRenvQFA() {
        return this.momRenvQFA;
    }

    public void setResVerGPoi(double resVerGPoi) {
        this.resVerGPoi = resVerGPoi;
    }

    public void setResHorGPousTer(double resHorGPousTer) {
        this.resHorGPousTer = resHorGPousTer;
    }

    public void setResVerGPousTer(double resVerGPousTer) {
        this.resVerGPousTer = resVerGPousTer;
    }

    public void setResHorGPseudo(double resHorGPseudo) {
        this.resHorGPseudo = resHorGPseudo;
    }

    public void setResVerGPseudoAsc(double resVerGPseudoAsc) {
        this.resVerGPseudoAsc = resVerGPseudoAsc;
    }

    public void setResVerGPseudoDesc(double resVerGPseudoDesc) {
        this.resVerGPseudoDesc = resVerGPseudoDesc;
    }

    public void setResHorQFA(double resHorQFA) {
        this.resHorQFA = resHorQFA;
    }

    public void setResVerQFA(double resVerQFA) {
        this.resVerQFA = resVerQFA;
    }

    public void setMomStabQFA(double momStabQFA) {
        this.momStabQFA = momStabQFA;
    }

    public void setMomStabGPseudo(double momStabGPseudo) {
        this.momStabGPseudo = momStabGPseudo;
    }

    public void setMomStabGPousTer(double momStabGPousTer) {
        this.momStabGPousTer = momStabGPousTer;
    }

    public void setMomStabGPoi(double momStabGPoi) {
        this.momStabGPoi = momStabGPoi;
    }

    public void setMomRenvQFA(double momRenvQFA) {
        this.momRenvQFA = momRenvQFA;
    }

    public void setMomRenvGPseudo(double momRenvGPseudo) {
        this.momRenvGPseudo = momRenvGPseudo;
    }

    public void setMomRenvGPousTer(double momRenvGPousTer) {
        this.momRenvGPousTer = momRenvGPousTer;
    }

    public void setisRankine(boolean isRankine) {
        this.isRankine = isRankine;
    }
}

