/*
 * Decompiled with CFR 0.152.
 */
package Castor.Calcul.Actions.SI;

import Castor.Calcul.Actions.SI.ELSReduction;
import Castor.Calcul.Actions.SI.ELUReduction;
import Castor.Calcul.Actions.SI.StabiliteInterne;
import Castor.Calcul.Donnees.Acier;
import Castor.Calcul.Donnees.Beton;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;

public class Test_SI_Init {
    public void setUp1(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(0);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-159.12);
        stabInterne.eluReduc.setEffortTranchantHumide(20.97);
        stabInterne.eluReduc.setMomentEffortHumide(-427.53);
        stabInterne.eluReduc.setExcentriciteHumide(0.261);
        stabInterne.elsReduc.setEffortNormalHumide(-110.74);
        stabInterne.elsReduc.setExcentriciteHumide(0.25);
        stabInterne.elsReduc.setEffortTranchantHumide(15.53);
        stabInterne.elsReduc.setMomentEffortHumide(-275.22);
        stabInterne.calculPreliminaires();
    }

    public void setUp2(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(30.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(235.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(0);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.8);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-218.44);
        stabInterne.eluReduc.setExcentriciteHumide(0.335);
        stabInterne.eluReduc.setEffortTranchantHumide(96.11);
        stabInterne.eluReduc.setMomentEffortHumide(-678.93);
        stabInterne.elsReduc.setEffortNormalHumide(-148.4);
        stabInterne.elsReduc.setExcentriciteHumide(0.32);
        stabInterne.elsReduc.setEffortTranchantHumide(71.19);
        stabInterne.elsReduc.setMomentEffortHumide(-422.87);
        stabInterne.calculPreliminaires();
    }

    public void setUp3(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(30.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.TRESPREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(1);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(1);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-178.83);
        stabInterne.eluReduc.setExcentriciteHumide(0.265);
        stabInterne.eluReduc.setEffortTranchantHumide(25.67);
        stabInterne.eluReduc.setMomentEffortHumide(-546.1);
        stabInterne.elsReduc.setEffortNormalHumide(-118.81);
        stabInterne.elsReduc.setExcentriciteHumide(0.259);
        stabInterne.elsReduc.setEffortTranchantHumide(13.0);
        stabInterne.elsReduc.setMomentEffortHumide(-326.78);
        stabInterne.calculPreliminaires();
    }

    public void setUp4(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(30.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(400.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(1);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.05);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(1);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(45.0);
        stabInterne.eluReduc.setExcentriciteHumide(0.0);
        stabInterne.eluReduc.setEffortTranchantHumide(106.89);
        stabInterne.eluReduc.setMomentEffortHumide(-165.51);
        stabInterne.elsReduc.setEffortNormalHumide(45.0);
        stabInterne.elsReduc.setExcentriciteHumide(0.0);
        stabInterne.elsReduc.setEffortTranchantHumide(72.67);
        stabInterne.elsReduc.setMomentEffortHumide(-111.28);
        stabInterne.calculPreliminaires();
    }

    public void setUp5(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(235.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(2);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-123.47);
        stabInterne.eluReduc.setExcentriciteHumide(0.254);
        stabInterne.eluReduc.setEffortTranchantHumide(43.32);
        stabInterne.eluReduc.setMomentEffortHumide(-409.73);
        stabInterne.elsReduc.setEffortNormalHumide(0.0);
        stabInterne.elsReduc.setExcentriciteHumide(0.0);
        stabInterne.elsReduc.setEffortTranchantHumide(0.0);
        stabInterne.elsReduc.setMomentEffortHumide(0.0);
        stabInterne.calculPreliminaires();
    }

    public void setUp6(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(0);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-803.29);
        stabInterne.eluReduc.setExcentriciteHumide(0.279);
        stabInterne.eluReduc.setEffortTranchantHumide(-120.95);
        stabInterne.eluReduc.setMomentEffortHumide(-1713.5);
        stabInterne.elsReduc.setEffortNormalHumide(-555.39);
        stabInterne.elsReduc.setExcentriciteHumide(0.275);
        stabInterne.elsReduc.setEffortTranchantHumide(-97.82);
        stabInterne.elsReduc.setMomentEffortHumide(-921.59);
        stabInterne.calculPreliminaires();
    }

    public void setUp7(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(235.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(1);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.7);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(26.416);
        stabInterne.eluReduc.setExcentriciteHumide(-0.35);
        stabInterne.eluReduc.setEffortTranchantHumide(-88.087);
        stabInterne.eluReduc.setMomentEffortHumide(33.887);
        stabInterne.elsReduc.setEffortNormalHumide(18.63);
        stabInterne.elsReduc.setExcentriciteHumide(-0.35);
        stabInterne.elsReduc.setEffortTranchantHumide(-63.25);
        stabInterne.elsReduc.setMomentEffortHumide(24.12);
        stabInterne.calculPreliminaires();
    }

    public void setUp8(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(0);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-130.19);
        stabInterne.eluReduc.setExcentriciteHumide(0.261);
        stabInterne.eluReduc.setEffortTranchantHumide(2.417);
        stabInterne.eluReduc.setMomentEffortHumide(-354.14);
        stabInterne.elsReduc.setEffortNormalHumide(-90.603);
        stabInterne.elsReduc.setExcentriciteHumide(0.249);
        stabInterne.elsReduc.setEffortTranchantHumide(1.791);
        stabInterne.elsReduc.setMomentEffortHumide(-228.4);
        stabInterne.calculPreliminaires();
    }

    public void setUp9(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.TRESPREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.05);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(1);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.5);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-282.0);
        stabInterne.eluReduc.setExcentriciteHumide(0.23);
        stabInterne.eluReduc.setEffortTranchantHumide(124.065);
        stabInterne.eluReduc.setMomentEffortHumide(9.86);
        stabInterne.elsReduc.setEffortNormalHumide(-190.53);
        stabInterne.elsReduc.setExcentriciteHumide(0.227);
        stabInterne.elsReduc.setEffortTranchantHumide(79.398);
        stabInterne.elsReduc.setMomentEffortHumide(-26.75);
        stabInterne.calculPreliminaires();
    }

    public void setUp10(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(0.0);
        stabInterne.laCoupe.getLeBeton().setFc28(30.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.TRESPREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(1);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.09);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(2);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.5);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(0.0);
        stabInterne.eluReduc.setExcentriciteHumide(0.0);
        stabInterne.eluReduc.setEffortTranchantHumide(386.6);
        stabInterne.eluReduc.setMomentEffortHumide(-1777.4);
        stabInterne.elsReduc.setEffortNormalHumide(0.0);
        stabInterne.elsReduc.setExcentriciteHumide(0.0);
        stabInterne.elsReduc.setEffortTranchantHumide(0.0);
        stabInterne.elsReduc.setMomentEffortHumide(0.0);
        stabInterne.calculPreliminaires();
    }

    public void setUp11(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(0.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(1);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(0);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(0.0);
        stabInterne.eluReduc.setExcentriciteHumide(0.0);
        stabInterne.eluReduc.setEffortTranchantHumide(125.578);
        stabInterne.eluReduc.setMomentEffortHumide(-226.04);
        stabInterne.elsReduc.setEffortNormalHumide(0.0);
        stabInterne.elsReduc.setExcentriciteHumide(0.0);
        stabInterne.elsReduc.setEffortTranchantHumide(93.021);
        stabInterne.elsReduc.setMomentEffortHumide(-167.44);
        stabInterne.calculPreliminaires();
    }

    public void setUp12(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.TRESPREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(1);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.09);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(2);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.5);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(75.0);
        stabInterne.eluReduc.setExcentriciteHumide(0.0);
        stabInterne.eluReduc.setEffortTranchantHumide(368.588);
        stabInterne.eluReduc.setMomentEffortHumide(-1326.8);
        stabInterne.elsReduc.setEffortNormalHumide(0.0);
        stabInterne.elsReduc.setExcentriciteHumide(0.0);
        stabInterne.elsReduc.setEffortTranchantHumide(0.0);
        stabInterne.elsReduc.setMomentEffortHumide(0.0);
        stabInterne.calculPreliminaires();
    }

    public void setUp13(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(35.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(0);
        stabInterne.leCDC.setTypeEcoulement(true);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(239.4);
        stabInterne.eluReduc.setExcentriciteHumide(0.0);
        stabInterne.eluReduc.setEffortTranchantHumide(0.0);
        stabInterne.eluReduc.setMomentEffortHumide(0.0);
        stabInterne.elsReduc.setEffortNormalHumide(239.4);
        stabInterne.elsReduc.setExcentriciteHumide(0.0);
        stabInterne.elsReduc.setEffortTranchantHumide(0.0);
        stabInterne.elsReduc.setMomentEffortHumide(0.0);
        stabInterne.calculPreliminaires();
    }

    public void setUp14(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.PREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(235.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.07);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(3);
        stabInterne.leCDC.setTypeEcoulement(false);
        stabInterne.setHauteurSection(0.6);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-116.3);
        stabInterne.eluReduc.setExcentriciteHumide(0.299);
        stabInterne.eluReduc.setEffortTranchantHumide(-166.234);
        stabInterne.eluReduc.setMomentEffortHumide(123.546);
        stabInterne.elsReduc.setEffortNormalHumide(0.0);
        stabInterne.elsReduc.setExcentriciteHumide(0.0);
        stabInterne.elsReduc.setEffortTranchantHumide(0.0);
        stabInterne.elsReduc.setMomentEffortHumide(0.0);
        stabInterne.calculPreliminaires();
    }

    public void setUp15(StabiliteInterne stabInterne) {
        stabInterne.laCoupe = new CoupeAutostablePoids();
        stabInterne.leCDC = new CasDeCharge();
        stabInterne.leAcier = new Acier();
        stabInterne.leBeton = new Beton();
        stabInterne.eluReduc = new ELUReduction();
        stabInterne.elsReduc = new ELSReduction();
        stabInterne.laCoupe.setBeton(stabInterne.leBeton);
        stabInterne.laCoupe.getLeBeton().setPoidsVolumique(25.0);
        stabInterne.laCoupe.getLeBeton().setFc28(25.0);
        stabInterne.laCoupe.getLeBeton().setTypeFissuration(Beton.TRESPREJUDICIABLE);
        stabInterne.laCoupe.setAcier(stabInterne.leAcier);
        stabInterne.laCoupe.getLeAcier().setElasticiteFe(500.0);
        Acier acier = stabInterne.laCoupe.getLeAcier();
        stabInterne.laCoupe.getLeAcier();
        acier.setEtatSurface(0);
        stabInterne.laCoupe.getLeAcier().setEnrobage(0.05);
        CasDeCharge cfr_ignored_0 = stabInterne.leCDC;
        stabInterne.leCDC.setSituation(1);
        stabInterne.leCDC.setTypeEcoulement(false);
        stabInterne.setHauteurSection(0.5);
        stabInterne.setHauteurUtile(stabInterne.getHauteurSection() - stabInterne.leAcier.getEnrobage());
        stabInterne.eluReduc.setEffortNormalHumide(-282.0);
        stabInterne.eluReduc.setExcentriciteHumide(0.23);
        stabInterne.eluReduc.setEffortTranchantHumide(124.065);
        stabInterne.eluReduc.setMomentEffortHumide(9.86);
        stabInterne.elsReduc.setEffortNormalHumide(-190.53);
        stabInterne.elsReduc.setExcentriciteHumide(0.227);
        stabInterne.elsReduc.setEffortTranchantHumide(79.4);
        stabInterne.elsReduc.setMomentEffortHumide(8.25);
        stabInterne.calculPreliminaires();
    }
}

