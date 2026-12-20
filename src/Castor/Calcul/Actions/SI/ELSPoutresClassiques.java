/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SI.ELSReduction;
import Castor.Calcul.Actions.SI.ELUPoutresClassiques;
import Castor.Calcul.Actions.SI.StabiliteInterne;
import Castor.Calcul.Donnees.CasDeCharge;

public class ELSPoutresClassiques {
    private StabiliteInterne stabInterne;
    private ELSReduction elsRed;
    protected ELUPoutresClassiques eluPoutres;
    private double hauteurSection = 0.0;
    private double hauteurUtile = 0.0;
    private double sigmaLimTractELS = 0.0;
    private double sigmaBetonLimite = 0.0;
    private double excentELS = 0.0;
    private double effortNormalELS = 0.0;
    private double momentEffortELS = 0.0;
    private int methodeFlexionELS = 0;
    private int centrePressionELS = 0;
    private double sectionELU = 0.0;
    private double sectionELS = 0.0;
    private double section1 = 0.0;
    private double section2 = 0.0;
    private double coeffN = 15.0;
    private boolean sectionELUsuffit = true;
    private boolean section1parELS = true;
    private boolean section2parELS = true;
    private double alphaELS = 1.0;
    private double sigma1H = 0.0;
    private double sigma2H = 0.0;
    private double sigma1D = 0.0;
    private double sigma2D = 0.0;
    private double sigmaBetonCalc = 0.0;
    private String resultatsELS = "";
    public static final int CASNONTRAITE = 0;
    public static final int CASTRAITE = 1;
    public static final int DANSSECTION = 2;
    public static final int HORSSECTION = 1;
    public static final int SIGMAH = 0;
    public static final int SIGMAD = 1;

    public ELSPoutresClassiques() {
    }

    public ELSPoutresClassiques(StabiliteInterne stabInterne, ELUPoutresClassiques eluPoutres, int humideSat) {
        this.stabInterne = stabInterne;
        this.elsRed = stabInterne.elsReduc;
        this.eluPoutres = eluPoutres;
        this.sectionELU = Math.max(eluPoutres.getSection1(), eluPoutres.getSection2()) / 10000.0;
        this.hauteurSection = stabInterne.getHauteurSection();
        this.hauteurUtile = stabInterne.getHauteurUtile();
        this.sigmaLimTractELS = stabInterne.getSigmaAcierLimite();
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        if (stabInterne.leCDC.getSituation() != 2) {
            CasDeCharge cfr_ignored_1 = stabInterne.leCDC;
            if (stabInterne.leCDC.getSituation() != 3 || stabInterne.leCDC.isTypeEcoulement()) {
                if (humideSat == StabiliteInterne.HUMIDE) {
                    this.effortNormalELS = this.elsRed.getEffortNormalHumide() / 1000.0;
                    this.momentEffortELS = this.elsRed.getMomentEffortHumide() / 1000.0;
                } else {
                    this.effortNormalELS = this.elsRed.getEffortNormalSature() / 1000.0;
                    this.momentEffortELS = this.elsRed.getMomentEffortSature() / 1000.0;
                }
                this.sigmaBetonLimite = 0.6 * stabInterne.getLeBeton().getFc28();
                this.excentELS = this.effortNormalELS == 0.0 ? 1000000.0 : Math.abs(this.momentEffortELS / this.effortNormalELS);
                if (this.effortNormalELS < 0.0 && Math.abs(this.excentELS) <= this.hauteurUtile - this.hauteurSection / 2.0) {
                    this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Cas non trait\u00e9 par le programme</P>";
                    this.methodeFlexionELS = 0;
                    this.section1 = -1.0;
                    this.section2 = -1.0;
                } else {
                    this.methodeFlexionELS = 1;
                    if (this.effortNormalELS < 0.0) {
                        if (this.excentELS > this.hauteurUtile - this.hauteurSection / 2.0) {
                            this.centrePressionELS = 1;
                            this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Flexion compos\u00e9e de traction, section partiellement tendue</P>";
                        } else {
                            this.centrePressionELS = 2;
                            this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Flexion compos\u00e9e de traction, section enti\u00e8rement tendue</P>";
                        }
                    }
                    if (this.effortNormalELS > 0.0) {
                        if (this.excentELS > this.hauteurSection / 2.0) {
                            this.centrePressionELS = 1;
                            this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Flexion compos\u00e9e de compression, section partiellement comprim\u00e9e</P>";
                        } else {
                            this.centrePressionELS = 2;
                            this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Flexion compos\u00e9e de compression, section enti\u00e8rement comprim\u00e9e</P>";
                        }
                    }
                    this.calculerFlexionComprimee();
                }
            }
        }
    }

    private void calculerFlexionComprimee() {
        this.calculerContraintes(this.hauteurSection, 0);
        if (this.sigma1H < 0.0) {
            this.calculerContraintes(this.hauteurUtile, 1);
            if (this.sigma1D < 0.0) {
                double mbc = Math.abs(this.momentEffortELS) + this.effortNormalELS * (this.hauteurUtile - this.hauteurSection / 2.0);
                double muEls = mbc / Math.pow(this.hauteurUtile, 2.0);
                this.calculerAlphaNewton(muEls);
                this.sigmaBetonCalc = this.alphaELS * this.sigmaLimTractELS / (this.coeffN * (1.0 - this.alphaELS));
                if (this.sigmaBetonCalc <= this.sigmaBetonLimite) {
                    if (this.stabInterne.options.getTypeCalculSI() == 400) {
                        this.sectionELS = (this.alphaELS * this.hauteurUtile * this.sigmaBetonCalc / (2.0 * this.sigmaLimTractELS) - this.effortNormalELS / this.sigmaLimTractELS) * 10000.0;
                    } else {
                        double l = this.hauteurUtile - this.hauteurSection / 2.0;
                        double M1 = Math.abs(Math.abs(this.momentEffortELS) + l * this.effortNormalELS);
                        double beta = M1 / 1.0 / this.hauteurUtile / this.hauteurUtile;
                        double eta = 0.0;
                        double alpha = 15.0;
                        double res = 0.0;
                        double res1 = -1.0;
                        double z = 0.0;
                        eta = 0.001;
                        while (eta < 1.0) {
                            res = Math.pow(6.0 * alpha * beta * (1.0 - eta) / (this.sigmaLimTractELS * (3.0 - eta)), 0.5);
                            if (Math.abs(res - eta) < 0.001) {
                                res1 = res;
                                z = this.hauteurUtile * (1.0 - eta / 3.0);
                                this.sectionELS = (M1 / z - this.effortNormalELS) / this.sigmaLimTractELS * 10000.0;
                                eta = 1.0;
                            } else {
                                this.sectionELS = -1.0;
                            }
                            eta += 0.001;
                        }
                    }
                    if (this.sectionELS < 0.0) {
                        this.sectionELS = 0.0;
                    }
                    this.methodeFlexionELS = 1;
                } else {
                    this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Contrainte limite de compression du b\u00e9ton d\u00e9pass\u00e9e; Redimensionnement</P>";
                    this.methodeFlexionELS = 0;
                }
            } else {
                this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Pas de traction dans l'acier<P>";
                if (this.sigma2H > this.sigmaBetonLimite) {
                    this.methodeFlexionELS = 0;
                    this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>D\u00e9passement de la contrainte limite de compression du b\u00e9ton</P><P>N\u00e9cessit\u00e9 de dimensionner les aciers en compression</P><P>Cas non r\u00e9solu par le programme</P>";
                } else {
                    this.methodeFlexionELS = 1;
                    this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>La contrainte de compression du b\u00e9ton ne d\u00e9passe la contrainte limite de compression du b\u00e9ton.</P>";
                    this.sectionELS = this.sectionELU;
                }
            }
        } else if (this.sigma2H > this.sigmaBetonLimite) {
            this.methodeFlexionELS = 0;
            this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>D\u00e9passement de la contrainte limite de compression du b\u00e9ton</P><P>N\u00e9cessit\u00e9 de dimensionner les aciers en compression</P>";
        } else {
            this.methodeFlexionELS = 1;
            this.resultatsELS = String.valueOf(this.resultatsELS) + "<P>Non d\u00e9passement de la contrainte limite de compression du b\u00e9ton</P>";
            this.sectionELS = this.sectionELU;
        }
        if (this.methodeFlexionELS == 1) {
            if (this.momentEffortELS > 0.0) {
                this.section1 = this.eluPoutres.getSection1();
                this.section2 = Math.max(this.eluPoutres.getSection2(), this.sectionELS);
                this.section1parELS = false;
                if (this.section2 != this.sectionELS) {
                    this.section2parELS = false;
                }
            } else {
                this.section1 = Math.max(this.eluPoutres.getSection1(), this.sectionELS);
                this.section2 = this.eluPoutres.getSection2();
                this.section2parELS = false;
                if (this.section1 != this.sectionELS) {
                    this.section1parELS = false;
                }
            }
        }
    }

    private void calculerContraintes(double paramHD, int quelsSigma) {
        double sectionS = paramHD + this.coeffN * this.sectionELU;
        double momentMuX = 0.5 * Math.pow(paramHD, 2.0) + this.coeffN * this.sectionELU * this.hauteurUtile;
        double distanceYGX = momentMuX / sectionS;
        double inertieXX = Math.pow(paramHD, 3.0) / 3.0 + this.coeffN * this.sectionELU * Math.pow(this.hauteurUtile, 2.0);
        double inertieGX = inertieXX - sectionS * Math.pow(distanceYGX, 2.0);
        double momentSX = (Math.abs(this.momentEffortELS) - this.effortNormalELS * (paramHD / 2.0 - distanceYGX)) / inertieGX;
        double sigma1 = this.effortNormalELS / sectionS - momentSX * (paramHD - distanceYGX);
        double sigma2 = this.effortNormalELS / sectionS + momentSX * distanceYGX;
        if (quelsSigma == 0) {
            this.sigma1H = sigma1;
            this.sigma2H = sigma2;
        } else {
            this.sigma1D = sigma1;
            this.sigma2D = sigma2;
        }
    }

    private void calculerAlphaNewton(double momentEffort) {
        double paramK = 6.0 * this.coeffN * momentEffort / this.sigmaLimTractELS;
        double x0 = 0.0;
        double depart = Math.pow(x0, 3.0) - 3.0 * Math.pow(x0, 2.0) - x0 * paramK + paramK;
        double derive = 3.0 * Math.pow(x0, 2.0) - 6.0 * x0 - paramK;
        this.alphaELS = x0 - depart / derive;
        while (Math.abs(this.alphaELS - x0) >= 0.001) {
            depart = Math.pow(this.alphaELS, 3.0) - 3.0 * Math.pow(this.alphaELS, 2.0) - this.alphaELS * paramK + paramK;
            derive = 3.0 * Math.pow(this.alphaELS, 2.0) - 6.0 * this.alphaELS - paramK;
            x0 = this.alphaELS;
            this.alphaELS = x0 - depart / derive;
        }
    }

    public double getSection1() {
        return this.section1;
    }

    public int getMethodeFlexionELS() {
        return this.methodeFlexionELS;
    }

    public boolean isSectionELUsuffit() {
        return this.sectionELUsuffit;
    }

    public String getResultatsELS() {
        return this.resultatsELS;
    }

    public double getExcentELS() {
        return this.excentELS;
    }

    public double getAlphaELS() {
        return this.alphaELS;
    }

    public int getCentrePressionELS() {
        return this.centrePressionELS;
    }

    public double getSigmaLimTractELS() {
        return this.sigmaLimTractELS;
    }

    public double getSigma1D() {
        return this.sigma1D;
    }

    public double getSigma1H() {
        return this.sigma1H;
    }

    public double getSigma2D() {
        return this.sigma2D;
    }

    public double getSigma2H() {
        return this.sigma2H;
    }

    public double getSigmaBetonCalc() {
        return this.sigmaBetonCalc;
    }

    public double getSection2() {
        return this.section2;
    }

    public boolean isSection1parELS() {
        return this.section1parELS;
    }

    public boolean isSection2parELS() {
        return this.section2parELS;
    }

    public double getMomentEffortELS() {
        return this.momentEffortELS;
    }
}

