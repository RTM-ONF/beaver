/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SI.ELUReduction;
import Castor.Calcul.Actions.SI.StabiliteInterne;

public class PoutresConsoles {
    private StabiliteInterne stabInterne;
    ELUReduction eluRed;
    public static final int moduleAcier = 200000;
    private double effortNormalGu = 0.0;
    private double effortTranchantGu = 0.0;
    private double momentGu = 0.0;
    private double hauteurUtile = 0.0;
    private double sectionPoutresConsoles = 0.0;
    private double armatureRepartie = 0.0;
    private double section1 = 0.0;
    private double section2 = 0.0;
    private int typeResultat = 0;

    public PoutresConsoles() {
    }

    public PoutresConsoles(StabiliteInterne stabInterne, boolean humideSat) {
        this.stabInterne = stabInterne;
        this.hauteurUtile = stabInterne.getHauteurUtile();
        this.eluRed = stabInterne.eluReduc;
        if (humideSat) {
            this.effortNormalGu = this.eluRed.getEffortNormalHumide() / 1000.0;
            this.effortTranchantGu = this.eluRed.getEffortTranchantHumide() / 1000.0;
            this.momentGu = this.eluRed.getMomentEffortHumide() / 1000.0;
        } else {
            this.effortNormalGu = this.eluRed.getEffortNormalSature() / 1000.0;
            this.effortTranchantGu = this.eluRed.getEffortTranchantSature() / 1000.0;
            this.momentGu = this.eluRed.getMomentEffortSature() / 1000.0;
        }
        if (stabInterne.options.getTypeCalculSI() == 401) {
            if (this.effortNormalGu < 0.0) {
                this.calculEnFlexionComposeeTractionConsole();
            }
            if (this.effortNormalGu > 0.0) {
                this.calculEnFlexionComposeeCompressionConsole();
            }
        } else {
            this.calculerPoutresConsoles();
        }
    }

    private void calculerPoutresConsoles() {
        double toul;
        double docc;
        double tou;
        double dacc = Math.abs(this.momentGu / this.effortTranchantGu);
        double deta = 4.0;
        if (this.hauteurUtile / dacc < 4.0) {
            deta = this.hauteurUtile / dacc;
        }
        if ((tou = this.effortTranchantGu / ((docc = Math.min(this.hauteurUtile, 4.0 * dacc)) * (1.0 - 0.6 * Math.abs(this.effortNormalGu / this.effortTranchantGu)))) > (toul = Math.min(4.0, 0.03 * (2.0 + deta) * this.stabInterne.getLeBeton().getFc28()))) {
            this.typeResultat = 0;
            this.section1 = -1.0;
            this.section2 = -1.0;
        } else {
            this.typeResultat = 1;
            double zed = Math.min(0.7 * this.hauteurUtile * (1.0 + 0.1 * deta), 2.4 * dacc * (0.4 + 0.1 * deta));
            double sigmasUltime = this.stabInterne.getLeAcier().getElasticiteFe() / this.stabInterne.getGammaS();
            double apoutres = Math.abs(this.momentGu) / (zed * sigmasUltime) + Math.abs(this.effortNormalGu) / sigmasUltime;
            double lambdo = Math.max(0.1, (deta + 12.0 * tou / this.stabInterne.getLeBeton().getFc28() - 1.0) / 4.0);
            this.armatureRepartie = 0.0;
            this.armatureRepartie = lambdo * apoutres * 10000.0;
            this.sectionPoutresConsoles = 0.0;
            if (this.armatureRepartie > 0.0) {
                this.sectionPoutresConsoles = apoutres * 10000.0;
            }
            if (this.momentGu > 0.0) {
                this.section1 = 0.0;
                this.section2 = this.sectionPoutresConsoles;
            } else {
                this.section1 = this.sectionPoutresConsoles;
                this.section2 = 0.0;
            }
        }
    }

    public double getArmatureRepartie() {
        return this.armatureRepartie;
    }

    public double getSectionPoutresConsoles() {
        return this.sectionPoutresConsoles;
    }

    public int getTypeResultat() {
        return this.typeResultat;
    }

    public double getSection2() {
        return this.section2;
    }

    public double getSection1() {
        return this.section1;
    }

    public double getMomentGu() {
        return this.momentGu;
    }

    private void calculEnFlexionComposeeTractionConsole() {
        double dacc = Math.abs(this.momentGu / this.effortTranchantGu);
        double hauteurSection = this.stabInterne.getHauteurSection();
        double excentGeom = this.momentGu / this.effortNormalGu;
        if (Math.abs(excentGeom) < this.hauteurUtile - hauteurSection / 2.0) {
            double ns2;
            double ns1 = (hauteurSection / 2.0 + Math.abs(excentGeom) - this.stabInterne.getLeAcier().getEnrobage()) * Math.abs(this.effortNormalGu) / (this.hauteurUtile - this.stabInterne.getLeAcier().getEnrobage());
            if (ns1 < 0.0) {
                ns1 = 0.0;
            }
            if ((ns2 = Math.abs(this.effortNormalGu) - ns1) < 0.0) {
                ns2 = 0.0;
            }
            double sectionELU1 = ns1 * 10000.0 / this.stabInterne.getSigmaSu();
            double sectionELU2 = ns2 * 10000.0 / this.stabInterne.getSigmaSu();
            if (this.momentGu > 0.0) {
                this.typeResultat = 1;
                this.section1 = sectionELU2;
                this.section2 = sectionELU1;
                if (dacc < 0.5 * this.hauteurUtile) {
                    this.armatureRepartie = 0.25 * this.section1;
                }
            } else {
                this.typeResultat = 1;
                this.section1 = sectionELU1;
                this.section2 = sectionELU2;
                if (dacc < 0.5 * this.hauteurUtile) {
                    this.armatureRepartie = 0.25 * this.section1;
                }
            }
        } else {
            double muGs = Math.abs(this.momentGu) - Math.abs(this.effortNormalGu) * (this.hauteurUtile - hauteurSection / 2.0);
            double momr\u00e9duitGs = Math.abs(muGs) / (Math.pow(this.hauteurUtile, 2.0) * this.stabInterne.getFbuSectAcier());
            double alpha = 1.25 * (1.0 - Math.pow(1.0 - 2.0 * momr\u00e9duitGs, 0.5));
            if (alpha <= 0.372) {
                double nbc = 0.8 * alpha * this.hauteurUtile * this.stabInterne.getFbuSectAcier();
                double nst = Math.abs(this.effortNormalGu) + nbc;
                double sectionELU1 = nst * 10000.0 / this.stabInterne.getSigmaSu();
                if (sectionELU1 < 0.0) {
                    this.typeResultat = 1;
                    sectionELU1 = 0.0;
                }
                if (this.momentGu > 0.0) {
                    this.typeResultat = 1;
                    this.section1 = 0.0;
                    this.section2 = sectionELU1;
                    if (dacc < 0.5 * this.hauteurUtile) {
                        this.armatureRepartie = 0.25 * this.section2;
                    }
                } else {
                    this.typeResultat = 1;
                    this.section1 = sectionELU1;
                    this.section2 = 0.0;
                    if (dacc < 0.5 * this.hauteurUtile) {
                        this.armatureRepartie = 0.25 * this.section1;
                    }
                }
            } else {
                this.typeResultat = 0;
                this.section1 = -1.0;
                this.section2 = -1.0;
            }
        }
    }

    private void calculEnFlexionComposeeCompressionConsole() {
        double dacc = Math.abs(this.momentGu / this.effortTranchantGu);
        double hauteurSection = this.stabInterne.getHauteurSection();
        double excentGeom = this.momentGu / this.effortNormalGu;
        double muGS = Math.abs(this.momentGu) + this.effortNormalGu * (this.hauteurUtile - hauteurSection / 2.0);
        double momentReduitGS = muGS / (Math.pow(this.hauteurUtile, 2.0) * this.stabInterne.getFbuSectAcier());
        double alpha = 1.25 * (1.0 - Math.pow(1.0 - 2.0 * momentReduitGS, 0.5));
        if (Math.abs(excentGeom) > hauteurSection / 2.0) {
            double epsilonCompression = 0.0035 * (1.0 - alpha) / alpha;
            double sigma = epsilonCompression * this.stabInterne.getLeAcier().getElasticiteFe();
            double nbc = 0.8 * alpha * this.hauteurUtile * this.stabInterne.getFbuSectAcier();
            double nst = nbc - this.effortNormalGu;
            double sectionELU1 = alpha <= 0.372 ? nst * 10000.0 / this.stabInterne.getSigmaSu() : nst * 10000.0 / this.stabInterne.getSigmaSu();
            if (sectionELU1 < 0.0) {
                this.typeResultat = 1;
                sectionELU1 = 0.0;
            }
            if (this.momentGu > 0.0) {
                this.typeResultat = 1;
                this.section1 = 0.0;
                this.section2 = sectionELU1;
                if (dacc < 0.5 * this.hauteurUtile) {
                    this.armatureRepartie = 0.25 * this.section1;
                }
            } else {
                this.typeResultat = 1;
                this.section1 = sectionELU1;
                this.section2 = 0.0;
                if (dacc < 0.5 * this.hauteurUtile) {
                    this.armatureRepartie = 0.25 * this.section1;
                }
            }
        } else {
            double valeurX = 0.8 * alpha * (1.0 - 0.4 * alpha);
            if (Math.abs(muGS) >= valeurX * Math.pow(this.hauteurUtile, 2.0) * this.stabInterne.getFbuSectAcier()) {
                // empty if block
            }
            double nuResistant = 0.8095238095238095 * hauteurSection * this.stabInterne.getFbuSectAcier();
            double muResistant = 0.06802721088435375 * this.stabInterne.getFbuSectAcier() * Math.pow(hauteurSection, 2.0);
            if (!(this.effortNormalGu >= nuResistant)) {
                // empty if block
            }
            this.typeResultat = 0;
            double sectionELU1 = 0.0;
            if (this.momentGu > 0.0) {
                this.typeResultat = 1;
                this.section1 = 0.0;
                this.section2 = sectionELU1;
                if (dacc < 0.5 * this.hauteurUtile) {
                    this.armatureRepartie = 0.25 * this.section2;
                }
            } else {
                this.typeResultat = 1;
                this.section1 = sectionELU1;
                this.section2 = 0.0;
                if (dacc < 0.5 * this.hauteurUtile) {
                    this.armatureRepartie = 0.25 * this.section1;
                }
            }
        }
    }
}

