/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.ActionSituation;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.TreeMap;

public class SituationDurable
extends ActionSituation {
    private boolean rankineSI = false;

    public SituationDurable() {
    }

    public SituationDurable(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options) {
        super(laCoupe, leCDC, options);
    }

    public SituationDurable(PlanDeCoupe laCoupe, CasDeCharge leCDC, OptionsDeCalcul options, boolean rankineSI) {
        super(laCoupe, leCDC, options, rankineSI);
        this.rankineSI = true;
        this.remplirListeAction();
    }

    public void remplirListeAction() {
        super.remplirListeAction();
    }

    public void miseAjourResDetaille(TreeMap leResDetaille) {
        super.miseAJourResDetaille(leResDetaille);
        leResDetaille.put("R\u00e9sultante verticale des actions pseudo-permanentes ascendantes", new Double(FormatDonnee.FormatDouble(this.getResVerGPseudoAsc())));
        leResDetaille.put("R\u00e9sultante verticale des actions pseudo-permanentes descendantes", new Double(FormatDonnee.FormatDouble(this.getResVerGPseudoDesc())));
        leResDetaille.put("R\u00e9sultante horizontale des actions pseudo-permanentes", new Double(FormatDonnee.FormatDouble(this.getResHorGPseudo())));
        leResDetaille.put("Moment stabilisateur des actions pseudo-permanentes", new Double(FormatDonnee.FormatDouble(this.getMomStabGPseudo())));
        leResDetaille.put("Moment de renversement des actions pseudo-permanentes", new Double(FormatDonnee.FormatDouble(this.getMomRenvGPseudo())));
    }
}

