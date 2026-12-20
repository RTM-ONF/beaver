/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SE;

import Castor.Calcul.Actions.SE.ActionSituation;
import Castor.Calcul.Actions.SE.ELSMobSol;
import Castor.Calcul.Actions.SE.EtatLimiteSE;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.OptionsDeCalcul;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.ES.FormatDonnee;
import java.util.Hashtable;
import java.util.TreeMap;

public class ELSDecompSol
extends EtatLimiteSE {
    protected ELSMobSol elsMobSol;

    public ELSDecompSol() {
    }

    public ELSDecompSol(PlanDeCoupe laCoupe, CasDeCharge leCDC, ELSMobSol elsMobSol) {
        super(laCoupe, leCDC, null, null, null);
        this.elsMobSol = elsMobSol;
    }

    public Hashtable calculerSollicitations(ActionSituation actionSituation) {
        return null;
    }

    public void verifierEtatEquilibre() {
        if (this.leCDC.getSituation() == 2 || this.leCDC.getSituation() == 3 && !this.leCDC.isTypeEcoulement()) {
            this.etatEquilibre = false;
        } else {
            OptionsDeCalcul cfr_ignored_0 = this.elsMobSol.options;
            this.etatEquilibre = this.elsMobSol.options.getTypeCalculSE() == 202 ? this.elsMobSol.isEtatEquilibre() : this.elsMobSol.isEtatRegleSolComp();
        }
    }

    public void miseAJourResDetaille(TreeMap leResDetaille) {
        leResDetaille.put("Type de calcul Stabilite externe", new Integer(this.elsMobSol.options.getTypeCalculSE()));
        leResDetaille.put("Verification de l'etat d'equilibre", new Boolean(this.etatEquilibre));
        leResDetaille.put("Verification de l'etat de la regle sur le sol comprime", new Boolean(this.elsMobSol.isEtatRegleSolComp()));
        leResDetaille.put("Pourcentage sol comprim\u00e9 requis", new Double(FormatDonnee.FormatDouble(this.elsMobSol.getRatioRequisFasc62())));
        leResDetaille.put("Pourcentage sol comprim\u00e9", new Double(FormatDonnee.FormatDouble(this.elsMobSol.getRatioSolComprimeFondation())));
        if (this.elsMobSol.isGammaUtiliseHumide()) {
            leResDetaille.put("Gamma utilise", "humide");
        } else {
            leResDetaille.put("Gamma utilise", "satur\u00e9");
        }
    }
}

