/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SI.ELUReduction;
import Castor.Calcul.Actions.SI.StabiliteInterne;

public class ELUPoutresClassiques {
    public static int FLEXSIMPLE = 0;
    public static int FLEXCOMPTRACTION = 1;
    public static int FLEXCOMPCOMPRES = 2;
    private StabiliteInterne stabInterne;
    private ELUReduction eluRed;
    public static final int MODULEACIER = 200000;
    private double effortNGu = 0.0;
    private double momentGuELU = 0.0;
    private double excentGeomELU = 0.0;
    private double hauteurUtile = 0.0;
    private double hauteurSection = 0.0;
    private String centrePression = "";
    private double sectionMinimale = 0.0;
    private boolean sectionComportement = true;
    private double alphaLimite = 0.0;
    private double alpha = 0.0;
    private double fbuELU = 0.0;
    private double gammaS = 1.15;
    private double feAcier = 0.0;
    private double section1 = 0.0;
    private double section2 = 0.0;
    private double sectionELU1 = 0.0;
    private double sectionELU2 = 0.0;
    private int methodeCalcul = 0;
    private boolean comparaisonAlphaLimite = true;
    private boolean comparaisonRaccBeton = true;
    private boolean comparaisonMoment = true;
    private boolean verifPossible = true;

    public ELUPoutresClassiques() {
    }

    public ELUPoutresClassiques(StabiliteInterne stabInterne, int humideSat) {
        this.stabInterne = stabInterne;
        this.hauteurUtile = stabInterne.getHauteurUtile();
        this.hauteurSection = stabInterne.getHauteurSection();
        this.fbuELU = stabInterne.getFbuSectAcier();
        this.feAcier = stabInterne.getLeAcier().getElasticiteFe();
        this.gammaS = stabInterne.getGammaS();
        this.eluRed = stabInterne.eluReduc;
        if (humideSat == StabiliteInterne.HUMIDE) {
            this.effortNGu = this.eluRed.getEffortNormalHumide() / 1000.0;
            this.momentGuELU = this.eluRed.getMomentEffortHumide() / 1000.0;
        } else {
            this.effortNGu = this.eluRed.getEffortNormalSature() / 1000.0;
            this.momentGuELU = this.eluRed.getMomentEffortSature() / 1000.0;
        }
        this.excentGeomELU = this.effortNGu == 0.0 ? 1.0E7 : this.momentGuELU / this.effortNGu;
        this.centrePression = this.effortNGu < 0.0 && Math.abs(this.excentGeomELU) > this.hauteurUtile - this.hauteurSection / 2.0 || this.effortNGu > 0.0 && Math.abs(this.excentGeomELU) > this.hauteurSection / 2.0 ? "Centre de pression hors de la section" : "Centre de pression dans la section";
        double epsilon = stabInterne.getSigmaSu() / 200000.0;
        this.alphaLimite = 0.0035 / (0.0035 + epsilon);
        this.sectionMinimale = stabInterne.options.getTypeCalculSI() == 400 ? 0.23 * this.hauteurUtile * stabInterne.getFtBeton() / this.feAcier * 10000.0 : 0.26 * this.hauteurUtile * stabInterne.getFtBeton() / this.feAcier * 10000.0;
        if (this.effortNGu == 0.0) {
            this.methodeCalcul = FLEXSIMPLE;
            this.calculEnFlexionSimple();
        } else {
            if (this.effortNGu < 0.0) {
                this.methodeCalcul = FLEXCOMPTRACTION;
                this.calculEnFlexionComposeeTraction();
            }
            if (this.effortNGu > 0.0) {
                this.methodeCalcul = FLEXCOMPCOMPRES;
                this.calculEnFlexionComposeeCompression();
            }
        }
    }

    private void calculEnFlexionSimple() {
        double momentReduit = Math.abs(this.momentGuELU) / (Math.pow(this.hauteurUtile, 2.0) * this.fbuELU);
        this.alpha = 1.25 * (1.0 - Math.sqrt(1.0 - 2.0 * momentReduit));
        if (this.alpha > this.alphaLimite) {
            this.comparaisonAlphaLimite = false;
            this.section1 = -1.0;
            this.section2 = -1.0;
        } else {
            this.comparaisonAlphaLimite = true;
            double brasLevier = this.hauteurUtile * (1.0 - 0.4 * this.alpha);
            double sectionMixte = Math.abs(this.momentGuELU) * 10000.0 / (brasLevier * this.stabInterne.getSigmaSu());
            if (this.momentGuELU <= 0.0) {
                this.section1 = Math.max(sectionMixte, this.sectionMinimale);
                this.section2 = 0.0;
            } else {
                this.section1 = 0.0;
                this.section2 = Math.max(sectionMixte, this.sectionMinimale);
            }
        }
    }

    private void calculEnFlexionComposeeTraction() {
        if (Math.abs(this.excentGeomELU) < this.hauteurUtile - this.hauteurSection / 2.0) {
            double ns2;
            this.sectionComportement = true;
            double ns1 = (this.hauteurSection / 2.0 + Math.abs(this.excentGeomELU) - this.stabInterne.getLeAcier().getEnrobage()) * Math.abs(this.effortNGu) / (this.hauteurUtile - this.stabInterne.getLeAcier().getEnrobage());
            if (ns1 < 0.0) {
                ns1 = 0.0;
            }
            if ((ns2 = Math.abs(this.effortNGu) - ns1) < 0.0) {
                ns2 = 0.0;
            }
            this.sectionELU1 = ns1 * 10000.0 / this.stabInterne.getSigmaSu();
            this.sectionELU2 = ns2 * 10000.0 / this.stabInterne.getSigmaSu();
            if (this.momentGuELU > 0.0) {
                this.section1 = this.sectionELU2;
                this.section2 = this.sectionELU1;
            } else {
                this.section1 = this.sectionELU1;
                this.section2 = this.sectionELU2;
            }
        } else {
            this.sectionComportement = false;
            double muGs = Math.abs(this.momentGuELU) - Math.abs(this.effortNGu) * (this.hauteurUtile - this.hauteurSection / 2.0);
            double momr\u00e9duitGs = Math.abs(muGs) / (Math.pow(this.hauteurUtile, 2.0) * this.fbuELU);
            this.alpha = 1.25 * (1.0 - Math.pow(1.0 - 2.0 * momr\u00e9duitGs, 0.5));
            if (this.alpha <= this.alphaLimite) {
                this.comparaisonAlphaLimite = true;
                double nbc = 0.8 * this.alpha * this.hauteurUtile * this.fbuELU;
                double nst = Math.abs(this.effortNGu) + nbc;
                this.sectionELU1 = nst * 10000.0 / this.stabInterne.getSigmaSu();
                if (this.sectionELU1 < 0.0) {
                    this.sectionELU1 = 0.0;
                }
                if (this.momentGuELU > 0.0) {
                    this.section1 = 0.0;
                    this.section2 = this.sectionELU1;
                } else {
                    this.section1 = this.sectionELU1;
                    this.section2 = 0.0;
                }
            } else {
                this.comparaisonAlphaLimite = false;
                this.section1 = -1.0;
                this.section2 = -1.0;
            }
        }
    }

    private void calculEnFlexionComposeeCompression() {
        double muGS = Math.abs(this.momentGuELU) + this.effortNGu * (this.hauteurUtile - this.hauteurSection / 2.0);
        double momentReduitGS = muGS / (Math.pow(this.hauteurUtile, 2.0) * this.fbuELU);
        this.alpha = 1.25 * (1.0 - Math.pow(1.0 - 2.0 * momentReduitGS, 0.5));
        if (Math.abs(this.excentGeomELU) > this.hauteurSection / 2.0) {
            this.sectionComportement = false;
            double epsilonCompression = 0.0035 * (1.0 - this.alpha) / this.alpha;
            double sigma = epsilonCompression * 200000.0;
            double nbc = 0.8 * this.alpha * this.hauteurUtile * this.fbuELU;
            double nst = nbc - this.effortNGu;
            if (this.alpha <= this.alphaLimite) {
                this.comparaisonAlphaLimite = true;
                this.sectionELU1 = nst * this.gammaS / this.feAcier * 10000.0;
            } else {
                this.comparaisonAlphaLimite = false;
                this.sectionELU1 = nst * 10000.0 / sigma;
            }
            if (this.sectionELU1 < 0.0) {
                this.sectionELU1 = 0.0;
            }
            if (this.momentGuELU > 0.0) {
                this.section1 = 0.0;
                this.section2 = this.sectionELU1;
            } else {
                this.section1 = this.sectionELU1;
                this.section2 = 0.0;
            }
        } else {
            this.sectionComportement = true;
            double valeurX = 0.8 * this.alpha * (1.0 - 0.4 * this.alpha);
            this.verifPossible = !(Math.abs(muGS) >= valeurX * Math.pow(this.hauteurUtile, 2.0) * this.fbuELU) || !(valeurX >= 0.5);
            double nuResistant = 0.8095238095238095 * this.hauteurSection * this.fbuELU;
            double muResistant = 0.06802721088435375 * this.fbuELU * Math.pow(this.hauteurSection, 2.0);
            this.comparaisonMoment = this.effortNGu >= nuResistant || this.momentGuELU >= muResistant;
            this.sectionELU1 = 0.0;
            if (this.momentGuELU > 0.0) {
                this.section1 = 0.0;
                this.section2 = this.sectionELU1;
            } else {
                this.section1 = this.sectionELU1;
                this.section2 = 0.0;
            }
        }
    }

    public double getSection1() {
        return this.section1;
    }

    public double getSection2() {
        return this.section2;
    }

    public boolean isComparaisonAlphaLimite() {
        return this.comparaisonAlphaLimite;
    }

    public boolean isComparaisonRaccBeton() {
        return this.comparaisonRaccBeton;
    }

    public int getMethodeCalcul() {
        return this.methodeCalcul;
    }

    public boolean isSectionComportement() {
        return this.sectionComportement;
    }

    public boolean isComparaisonMoment() {
        return this.comparaisonMoment;
    }

    public double getAlphaLimite() {
        return this.alphaLimite;
    }

    public double getFbuELU() {
        return this.fbuELU;
    }

    public double getExcentGeomELU() {
        return this.excentGeomELU;
    }

    public String getCentrePression() {
        return this.centrePression;
    }

    public double getAlpha() {
        return this.alpha;
    }

    public double getMomentGuELU() {
        return this.momentGuELU;
    }

    public double getSectionMinimale() {
        return this.sectionMinimale;
    }
}

