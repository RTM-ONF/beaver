/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.ActionSituation;
import Castor.Calcul.Actions.SE.G31_PoidAtterDejauge;
import Castor.Calcul.Actions.SE.G32_PousAtterDejauge;
import Castor.Calcul.Actions.SE.G33_SousPressions;
import Castor.Calcul.Actions.SE.Q11_PousSurchgLiq;
import Castor.Calcul.Actions.SE.Q12_PoidSurchgLiq;
import Castor.Calcul.Actions.SE.Q13_PousHydroOuDyn;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.TreeMap;

public class SituationAccidentelle
extends ActionSituation {
    private boolean rankineSI = false;

    public SituationAccidentelle() {
    }

    public SituationAccidentelle(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options) {
        super(laCoupe, leCDC, options);
    }

    public SituationAccidentelle(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options, boolean rankineSI) {
        super(laCoupe, leCDC, options, rankineSI);
        this.rankineSI = true;
        this.remplirListeAction();
    }

    public void remplirListeAction() {
        if (this.rankineSI) {
            super.remplirListeAction();
            if (this.leCDC.isDejaugeage()) {
                this.addAction("G31", new G31_PoidAtterDejauge(this.laCoupe, this.leCDC));
                this.addAction("G32", new G32_PousAtterDejauge(this.laCoupe, this.leCDC));
            } else {
                this.addAction("Q11", new Q11_PousSurchgLiq(this.laCoupe, this.leCDC, this.leChoixTheoriePous, true));
            }
            this.addAction("Q12", new Q12_PoidSurchgLiq(this.laCoupe, this.leCDC));
            this.addAction("Q13", new Q13_PousHydroOuDyn(this.laCoupe, this.leCDC));
            if (this.leCDC.isSousPressionDefinie()) {
                this.addAction("G33", new G33_SousPressions(this.laCoupe, this.leCDC));
            }
        } else {
            super.remplirListeAction();
            if (this.leCDC.isDejaugeage()) {
                this.addAction("G31", new G31_PoidAtterDejauge(this.laCoupe, this.leCDC));
                this.addAction("G32", new G32_PousAtterDejauge(this.laCoupe, this.leCDC));
            } else {
                this.addAction("Q11", new Q11_PousSurchgLiq(this.laCoupe, this.leCDC, this.leChoixTheoriePous));
            }
            this.addAction("Q12", new Q12_PoidSurchgLiq(this.laCoupe, this.leCDC));
            this.addAction("Q13", new Q13_PousHydroOuDyn(this.laCoupe, this.leCDC));
            if (this.leCDC.isSousPressionDefinie()) {
                this.addAction("G33", new G33_SousPressions(this.laCoupe, this.leCDC));
            }
        }
    }

    public void miseAjourResDetaille(TreeMap leResDetaille) {
        super.miseAJourResDetaille(leResDetaille);
        leResDetaille.put("R\u00e9sultante verticale des actions pseudo-permanentes ascendantes", new Double(FormatDonnee.FormatDouble(this.getResVerGPseudoAsc())));
        leResDetaille.put("R\u00e9sultante verticale des actions pseudo-permanentes descendantes", new Double(FormatDonnee.FormatDouble(this.getResVerGPseudoDesc())));
        leResDetaille.put("R\u00e9sultante horizontale des actions pseudo-permanentes", new Double(FormatDonnee.FormatDouble(this.getResHorGPseudo())));
        leResDetaille.put("Moment stabilisateur des actions pseudo-permanentes", new Double(FormatDonnee.FormatDouble(this.getMomStabGPseudo())));
        leResDetaille.put("Moment de renversement des actions pseudo-permanentes", new Double(FormatDonnee.FormatDouble(this.getMomRenvGPseudo())));
        leResDetaille.put("R\u00e9sultante verticale des actions accidentelles", new Double(FormatDonnee.FormatDouble(this.getResVerQFA())));
        leResDetaille.put("R\u00e9sultante horizontale des actions accidentelles", new Double(FormatDonnee.FormatDouble(this.getResHorQFA())));
        leResDetaille.put("Moment stabilisateur des actions accidentelles", new Double(FormatDonnee.FormatDouble(this.getMomStabQFA())));
        leResDetaille.put("Moment de renversement des actions accidentelles", new Double(FormatDonnee.FormatDouble(this.getMomRenvQFA())));
    }
}

