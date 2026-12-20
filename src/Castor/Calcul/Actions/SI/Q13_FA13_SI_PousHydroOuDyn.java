/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.Action;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.PlanDeCoupe;
import java.util.Vector;

public class Q13_FA13_SI_PousHydroOuDyn
extends Action {
    private static double gammaW = 10.0;
    private double gammaLiq = 10.0;
    private double hparVoilei = 0.0;

    public Q13_FA13_SI_PousHydroOuDyn() {
    }

    public Q13_FA13_SI_PousHydroOuDyn(PlanDeCoupe laC, CasDeCharge leCDC, double position) {
        super(laC, leCDC, position, 0);
        this.gammaLiq = leCDC.getPoidsVolEcoul();
        this.setCode(13);
        this.calculer();
    }

    public void calculer() {
        if (this.laC instanceof CoupeAutostablePoids) {
            this.calculer((CoupeAutostablePoids)this.laC, this.codeSection);
        }
    }

    public void calculer(CoupeAutostablePoids lC, int codeSection) {
        switch (codeSection) {
            case 0: {
                this.calculerDansVoile(lC);
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                break;
            }
        }
    }

    public void calculerDansVoile(CoupeAutostablePoids lC) {
        double hAtt = this.leCDC.getHautAtAmont();
        double hOuvrage = lC.getHautTotale();
        double hEcoulement = this.leCDC.getHautEcoul();
        if (this.position + this.laC.getEpaisSemelle() <= hAtt) {
            if (hAtt != hOuvrage) {
                this.hparVoilei = hAtt + hEcoulement < hOuvrage ? hEcoulement : hOuvrage - hAtt;
            }
        } else if (this.position + this.laC.getEpaisSemelle() < hAtt + hEcoulement) {
            this.hparVoilei = hAtt + hEcoulement < hOuvrage ? hAtt + hEcoulement - this.position - this.laC.getEpaisSemelle() : hOuvrage - this.position - this.laC.getEpaisSemelle();
        }
        double q13Voilei = 0.0;
        if (this.leCDC.getSituation() == 1 && this.hparVoilei > 0.0 || this.leCDC.getSituation() == 3 && this.leCDC.getTypeEcoulement()) {
            q13Voilei = hOuvrage - hAtt > hEcoulement ? this.gammaLiq * Math.pow(this.hparVoilei, 2.0) * this.leCDC.getCoeffChoc() / 2.0 : this.gammaLiq * this.hparVoilei * (hEcoulement - this.hparVoilei / 2.0) * this.leCDC.getCoeffChoc();
        }
        double zQ13Voilei = 0.0;
        if (this.hparVoilei > 0.0) {
            if (this.position + this.laC.getEpaisSemelle() < hAtt) {
                zQ13Voilei = hOuvrage - hAtt > hEcoulement ? hAtt - this.position - this.laC.getEpaisSemelle() + hEcoulement / 3.0 : hAtt - this.position - this.laC.getEpaisSemelle() + (Math.pow(hEcoulement, 3.0) - Math.pow(hEcoulement - this.hparVoilei, 2.0) * (2.0 * this.hparVoilei + hEcoulement)) / (this.hparVoilei * (6.0 * hEcoulement - 3.0 * this.hparVoilei));
            } else if (hOuvrage - hAtt > hEcoulement) {
                zQ13Voilei = this.hparVoilei / 3.0;
            } else {
                double x = hAtt + hEcoulement - this.position - this.laC.getEpaisSemelle();
                zQ13Voilei = (Math.pow(x, 3.0) - Math.pow(x - this.hparVoilei, 2.0) * (2.0 * this.hparVoilei + x)) / (this.hparVoilei * (6.0 * x - 3.0 * this.hparVoilei));
            }
        }
        double mQ31Voilei = 0.0;
        if (this.hparVoilei > 0.0) {
            mQ31Voilei = zQ13Voilei * q13Voilei;
        }
        double fA13Voilei = 0.0;
        if (this.leCDC.getSituation() == 2 && this.hparVoilei > 0.0 || this.leCDC.getSituation() == 3 && !this.leCDC.getTypeEcoulement()) {
            fA13Voilei = lC.getHautTotale() - this.leCDC.getHautAtAmont() > this.leCDC.getHautEcoul() ? gammaW * Math.pow(this.hparVoilei, 2.0) * this.leCDC.getCoeffChoc() / 2.0 : gammaW * this.hparVoilei * (this.leCDC.getHautEcoul() - this.hparVoilei / 2.0) * this.leCDC.getCoeffChoc();
        }
        double zFA13Voilei = 0.0;
        if (this.hparVoilei > 0.0) {
            if (this.position + this.laC.getEpaisSemelle() < hAtt) {
                zFA13Voilei = hOuvrage - hAtt > hEcoulement ? hAtt - this.position - this.laC.getEpaisSemelle() + hEcoulement / 3.0 : hAtt - this.position - this.laC.getEpaisSemelle() + (Math.pow(hEcoulement, 3.0) - Math.pow(hEcoulement - this.hparVoilei, 2.0) * (2.0 * this.hparVoilei + hEcoulement)) / (this.hparVoilei * (6.0 * hEcoulement - 3.0 * this.hparVoilei));
            } else if (hOuvrage - hAtt > hEcoulement) {
                zFA13Voilei = this.hparVoilei / 3.0;
            } else {
                double x = hAtt + hEcoulement - this.position - this.laC.getEpaisSemelle();
                zFA13Voilei = (Math.pow(x, 3.0) - Math.pow(x - this.hparVoilei, 2.0) * (2.0 * this.hparVoilei + x)) / (this.hparVoilei * (6.0 * x - 3.0 * this.hparVoilei));
            }
        }
        double mFA31Voilei = 0.0;
        if (this.hparVoilei > 0.0) {
            mFA31Voilei = fA13Voilei * zFA13Voilei;
        }
        if (this.leCDC.getSituation() == 1 || this.leCDC.getSituation() == 3 && this.leCDC.getTypeEcoulement()) {
            this.setDistanceH(0.0);
            this.setDistanceV(zQ13Voilei);
            this.setIntensiteH(0.0);
            this.setIntensiteV(q13Voilei);
            this.setIntensiteR(q13Voilei);
            this.setMomentV(mQ31Voilei);
            this.setMomentH(0.0);
        } else {
            this.setDistanceH(0.0);
            this.setDistanceV(zFA13Voilei);
            this.setIntensiteH(0.0);
            this.setIntensiteV(fA13Voilei);
            this.setIntensiteR(fA13Voilei);
            this.setMomentV(mFA31Voilei);
            this.setMomentH(0.0);
        }
    }

    public void miseAJourRes(Vector leResDetaille) {
        super.miseAJourRes(leResDetaille);
    }

    public double getHparVoilei() {
        return this.hparVoilei;
    }
}

