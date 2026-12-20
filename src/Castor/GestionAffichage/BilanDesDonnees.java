/*
 * Decompiled with CFR 0.152.
 */
package Castor.GestionAffichage;

import Castor.Calcul.Donnees.Beton;
import Castor.Calcul.Donnees.CasDeCharge;
import Castor.Calcul.Donnees.CoupeAutostablePoids;
import Castor.Calcul.Donnees.Fondation;
import Castor.Calcul.Donnees.MRemblai;
import Castor.Calcul.Donnees.PlanDeCoupe;
import Castor.Calcul.Projet;
import Castor.ES.FormatDonnee;
import Castor.IGHM.MonComparateurDeChaines;
import java.net.URL;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.Vector;

public class BilanDesDonnees {
    static String espaces40 = "";

    static {
        int iter = 0;
        while (iter < 5) {
            espaces40 = String.valueOf(espaces40) + "&nbsp;";
            ++iter;
        }
    }

    public static String affBilanDesDonnees(Projet projet, PlanDeCoupe pdc, URL Logo, int largeur) {
        String donnees = "Aucune donn\u00e9e n'a encore \u00e9t\u00e9 saisie.";
        if (pdc.getAffichageEnCours() != 0) {
            donnees = "<HTML><table><TR><TD width=\"25%\"><IMG SRC='" + Logo + "' width='50'></TD>";
            donnees = String.valueOf(donnees) + "<TD width=\"65%\"></TD>";
            donnees = String.valueOf(donnees) + "<TD align=\"center\" width=\"85%\"><p><B>Projet : </B>" + projet.getNom() + "</P>";
            donnees = String.valueOf(donnees) + "<p><b>Bilan des donn\u00e9es</b></p>";
            donnees = String.valueOf(donnees) + "<p><b>Date de saisie : </b>" + pdc.getDateSaisie() + "</p></TD></TR></table>";
            donnees = String.valueOf(donnees) + "<P></P><P><b>Date de cr\u00e9ation du projet : </b>" + projet.getDateCreation() + "</P>";
            donnees = String.valueOf(donnees) + "<p><b>Ma\u00eetre d'ouvrage : </b>" + projet.getMaitreOuvrage() + "</p>";
            donnees = String.valueOf(donnees) + "<p><b>Ma\u00eetre d'oeuvre : </b>" + projet.getMaitreOeuvre() + "</p>";
            donnees = String.valueOf(donnees) + "<p><b>Intitul\u00e9 : </b>" + projet.getIntitule() + "</p>";
            donnees = String.valueOf(donnees) + "<p><b>Descriptif : </b>" + projet.getDescription() + "</p>";
            donnees = String.valueOf(donnees) + "<p><b>Nom du plan de coupe :  </b>" + pdc.getNom() + "</p>";
            donnees = String.valueOf(donnees) + "<p><b>Type de structure :  </b>" + pdc.getStructure() + "</p><p></p>";
            donnees = String.valueOf(donnees) + BilanDesDonnees.affDonneesGeom(pdc);
            donnees = String.valueOf(donnees) + BilanDesDonnees.affMateriaux(pdc);
            donnees = String.valueOf(donnees) + BilanDesDonnees.affGeotech(projet);
            donnees = String.valueOf(donnees) + BilanDesDonnees.affCasDeCharge(pdc);
            donnees = String.valueOf(donnees) + "</HTML>";
        }
        return donnees;
    }

    private static String affDonneesGeom(PlanDeCoupe pdc) {
        String type = "";
        type = pdc.getTypeCuvette() ? "Trap\u00e9zo\u00efdale" : "Rectangulaire";
        String donnees = "<p><b><u>Donn\u00e9es g\u00e9om\u00e9triques</u></b></p>";
        donnees = String.valueOf(donnees) + "<table cellpadding=\"0\">";
        donnees = String.valueOf(donnees) + "<TR><TD><p>Hauteur totale = " + FormatDonnee.FormatDouble(pdc.getHautTotale()) + " m</P></TD>";
        donnees = String.valueOf(donnees) + "<TD>Largeur au sommet = " + FormatDonnee.FormatDouble(pdc.getEpaisVoile()) + " m</TD></TR><TR>";
        if (pdc.getTypeStructure() == 1) {
            donnees = String.valueOf(donnees) + "<TD>Fruit \u00e0 l'amont = " + FormatDonnee.FormatDouble(pdc.getFruitAmont()) + " m/m</TD>";
            donnees = String.valueOf(donnees) + "<TD>Fruit \u00e0 l'aval = " + FormatDonnee.FormatDouble(pdc.getFruitAval()) + " m/m</TD></TR><TR>";
        }
        donnees = String.valueOf(donnees) + "<TD>Longueur talon = " + pdc.getLongTalon() + " m</TD>";
        donnees = String.valueOf(donnees) + "<TD>Epaisseur semelle = " + FormatDonnee.FormatDouble(pdc.getEpaisSemelle()) + " m</TD></TR>";
        if (pdc.getTypeStructure() == 1) {
            donnees = String.valueOf(donnees) + "<TR><TD>Longueur de semelle = " + FormatDonnee.FormatDouble(((CoupeAutostablePoids)pdc).calculerLongueurSemelle()) + " m</TD></TR>";
        }
        if (pdc.getLongBavolet() != 0.0) {
            donnees = String.valueOf(donnees) + "<TR><TD>Longueur bavolet = " + FormatDonnee.FormatDouble(pdc.getLongBavolet()) + " m</TD></TR>";
        }
        if (pdc.getHautBeche() != 0.0 && pdc.getEpaisBeche() != 0.0) {
            donnees = String.valueOf(donnees) + "<TR><TD>Hauteur b\u00eache = " + FormatDonnee.FormatDouble(pdc.getHautBeche()) + " m</TD>";
        }
        if (pdc.getHautBeche() != 0.0 && pdc.getEpaisBeche() != 0.0) {
            donnees = String.valueOf(donnees) + "<TD>Epaisseur b\u00eache = " + FormatDonnee.FormatDouble(pdc.getEpaisBeche()) + " m</TD></TR>";
        }
        if (pdc.getLongCuvette() != 0.0 && pdc.getEpaisCuvette() != 0.0) {
            donnees = String.valueOf(donnees) + "<TR><TD>Longueur encorbellement = " + FormatDonnee.FormatDouble(pdc.getLongCuvette()) + " m </TD><TD>Epaisseur encorbellement = " + FormatDonnee.FormatDouble(pdc.getEpaisCuvette()) + " m</TD></TR>";
            donnees = String.valueOf(donnees) + "<TR><TD>Cuvette " + type + "</TD></TR>";
        }
        donnees = String.valueOf(donnees) + "</table><p></p>";
        return donnees;
    }

    private static String affMateriaux(PlanDeCoupe pdc) {
        String EtatSurface = "";
        if (pdc.getLeAcier().getEtatSurface() == 1) {
            EtatSurface = "Haute adh\u00e9rence";
        }
        if (pdc.getLeAcier().getEtatSurface() == 0) {
            EtatSurface = "Rond lisse";
        }
        String TypeFissuration = "";
        if (pdc.getLeBeton().getTypeFissuration() == Beton.PREJUDICIABLE) {
            TypeFissuration = "Pr\u00e9judiciable";
        }
        if (pdc.getLeBeton().getTypeFissuration() == Beton.TRESPREJUDICIABLE) {
            TypeFissuration = "Tr\u00e8s Pr\u00e9judiciable";
        }
        String donnees = "<p><b><u>Mat\u00e9riaux</u></b></p>";
        if (!pdc.isMatDefinis()) {
            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Application des caract\u00e9ristiques par d\u00e9faut pour le b\u00e9ton et l'acier.</P>";
        }
        donnees = String.valueOf(donnees) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \"><p><b><i>B\u00e9ton : </i></b></p>";
        donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Poids volumique : " + FormatDonnee.FormatDouble(pdc.getLeBeton().getPoidsVolumique()) + " kN/m&sup3;</p>";
        donnees = pdc.getOptions().getTypeCalculSI() == 400 ? String.valueOf(donnees) + "<p>" + espaces40 + "Fc28 : " + FormatDonnee.FormatDouble(pdc.getLeBeton().getFc28()) + " MPa</p>" : String.valueOf(donnees) + "<p>" + espaces40 + "Fck : " + FormatDonnee.FormatDouble(pdc.getLeBeton().getFc28()) + " MPa</p>";
        donnees = pdc.getOptions().getTypeCalculSI() == 400 ? String.valueOf(donnees) + "<p>" + espaces40 + "Type de fissuration : " + TypeFissuration + "</p>" : String.valueOf(donnees) + "<p>" + espaces40 + "Type de fissuration : Ouverture des fissures limit\u00e9e \u00e0 0,3 mm " + "</p>";
        donnees = String.valueOf(donnees) + "<p><b><i>Acier : </i></b></p>";
        donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Elasticit\u00e9 fer : " + FormatDonnee.FormatDouble(pdc.getLeAcier().getElasticiteFe()) + " MPa</p>";
        if (pdc.getOptions().getTypeCalculSI() == 400) {
            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Etat de surface: " + EtatSurface + "</p>";
        } else if (pdc.getLeAcier().getEtatSurface() == 0) {
            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Etat de surface: " + EtatSurface + "</p>";
        } else {
            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Etat de surface: " + EtatSurface + " - ";
            if (pdc.getLeAcier().getDiamHAEC2() == 0) {
                donnees = String.valueOf(donnees) + "HA16</p>";
            }
            if (pdc.getLeAcier().getDiamHAEC2() == 1) {
                donnees = String.valueOf(donnees) + "HA25</p>";
            }
            if (pdc.getLeAcier().getDiamHAEC2() == 2) {
                donnees = String.valueOf(donnees) + "HA32</p>";
            }
        }
        donnees = String.valueOf(donnees) + "<p></P><p>" + espaces40 + "Enrobage : " + FormatDonnee.FormatDouble(pdc.getLeAcier().getEnrobage() * 100.0) + " cm</p>";
        donnees = String.valueOf(donnees) + "<p></p></BLOCKQUOTE>";
        return donnees;
    }

    private static String affCasDeCharge(PlanDeCoupe pdc) {
        String donnees = "<p><b><u>Cas de charge</u></b></p>";
        TreeMap lesCDC = pdc.getLesCDC();
        Vector v = new Vector(lesCDC.values());
        if (v.isEmpty()) {
            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Aucun cas de charge n'a \u00e9t\u00e9 d\u00e9fini</p>";
        } else {
            Collections.sort(v, new MonComparateurDeChaines());
            Iterator it = v.iterator();
            boolean i = false;
            while (it.hasNext()) {
                CasDeCharge cdc = (CasDeCharge)it.next();
                donnees = String.valueOf(donnees) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \"><p><b><i>" + cdc.getNom() + " : </i></b></p>";
                String situationCDC = "";
                switch (cdc.getSituation()) {
                    case 2: {
                        situationCDC = "accidentelle";
                        break;
                    }
                    case 0: {
                        situationCDC = "durable";
                        break;
                    }
                    case 1: {
                        situationCDC = "transitoire";
                        break;
                    }
                    case 3: {
                        situationCDC = "en cours de construction";
                        break;
                    }
                    default: {
                        situationCDC = "inconnu";
                    }
                }
                donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Type de situation : " + situationCDC + "</p>";
                donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Hauteur d'atterrissement \u00e0 l'amont : " + FormatDonnee.FormatDouble(cdc.getHautAtAmont()) + " m</p>";
                donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Pente de l'atterrissement \u00e0 l'amont : " + FormatDonnee.FormatDouble(cdc.getPenteAtAmont()) + " m/m</p>";
                if (cdc.getSituation() != 0) {
                    if (cdc.getSituation() != 3) {
                        String dejaugeage = "";
                        if (cdc.isDejaugeage()) {
                            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Atterrissement d\u00e9jaug\u00e9</p>";
                        }
                    }
                    String typeEcoulement = "";
                    typeEcoulement = cdc.isTypeEcoulement() ? (cdc.getSituation() == 3 ? "boue" : "eau") : "lave";
                    if (cdc.getSituation() == 3) {
                        donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Type d'\u00e9coulement : " + typeEcoulement + "</p>";
                    }
                    donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Hauteur d'\u00e9coulement : " + FormatDonnee.FormatDouble(cdc.getHautEcoul()) + " m</p>";
                    donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Poids volumique de l'\u00e9coulement : " + FormatDonnee.FormatDouble(cdc.getPoidsVolEcoul()) + " kN/m&sup3;</p>";
                    if (cdc.getSituation() == 3 && !cdc.isTypeEcoulement() || cdc.getSituation() == 2) {
                        donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Coefficient de choc : " + FormatDonnee.FormatDouble(cdc.getCoeffChoc()) + "</p>";
                    }
                    if (cdc.isSousPressionDefinie()) {
                        String sousPression = "";
                        if (cdc.getSousPressionCalcSais() == 1) {
                            int n = cdc.getSousPression().getMethode();
                            cdc.getSousPression();
                            donnees = n == 1 ? String.valueOf(donnees) + "<p>" + espaces40 + "Sous-pressions : calcul\u00e9es par la m\u00e9thode 1</p>" : String.valueOf(donnees) + "<p>" + espaces40 + "Sous-pressions : calcul\u00e9es par la m\u00e9thode 2</p>";
                            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Coefficient de sous-pression : " + FormatDonnee.FormatDouble(cdc.getSousPression().getCoeffSP()) + "</p>";
                            if (cdc.getSousPression().getMethode() == 2) {
                                donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Niveau de l'eau \u00e0 l'aval : " + FormatDonnee.FormatDouble(cdc.getSousPression().getNivEauAval()) + " m</p>";
                                donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Hauteur de l'atterrissement \u00e0 l'aval : " + FormatDonnee.FormatDouble(cdc.getSousPression().getHauteurAval()) + " m</p>";
                            }
                        } else {
                            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Sous pressions : saisies</p>";
                        }
                        donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Sous-pression \u00e0 l'amont : " + FormatDonnee.FormatDouble(cdc.getSousPression().getPressionAmont()) + " kPa</p>";
                        donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Sous-pression \u00e0 l'aval : " + FormatDonnee.FormatDouble(cdc.getSousPression().getPressionAval()) + " kPa</p>";
                    }
                }
                donnees = String.valueOf(donnees) + "</BLOCKQUOTE>";
            }
        }
        return donnees;
    }

    private static String affGeotech(Projet projet) {
        String donnees = "<p><b><u>Donn\u00e9es g\u00e9otechniques</u></b></p>";
        donnees = String.valueOf(donnees) + "<BLOCKQUOTE style=\"MARGIN-LEFT: 25px \"><p><b><i>Fondation(s) : </i></b></p>";
        if (projet.getLesFondations().isEmpty()) {
            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Aucune fondation n'a \u00e9t\u00e9 d\u00e9finie</P>";
        } else {
            donnees = String.valueOf(donnees) + "<TABLE border=\"1\" cellspacing=\"0\" cellpadding=\"2\">";
            donnees = String.valueOf(donnees) + "<TR><TD>D\u00e9nomination</TD>";
            donnees = String.valueOf(donnees) + "<TD align=\"center\">Contrainte de rupture<P>(MPa)</P></TD>";
            donnees = String.valueOf(donnees) + "<TD align=\"center\">Angle de frottement<P>sol-fondation (\u00b0)</P></i ></TR>";
            TreeMap lesFondations = projet.getLesFondations();
            Vector lesFond = new Vector(lesFondations.values());
            for (Fondation fondationCourante : lesFond) {
                donnees = String.valueOf(donnees) + "<TR><TD>" + fondationCourante.getNom() + "</TD>";
                donnees = String.valueOf(donnees) + "<TD>" + FormatDonnee.FormatDouble(fondationCourante.getSigmaRupture()) + "</TD>";
                donnees = String.valueOf(donnees) + "<TD>" + FormatDonnee.FormatDouble(fondationCourante.getAngleFrot()) + "</TD></TR>";
            }
            donnees = String.valueOf(donnees) + "</TABLE><p></p>";
        }
        donnees = String.valueOf(donnees) + "<p><b><i>Mat\u00e9riau(x) de remblai : </i></b></p>";
        if (projet.getLesMateriauxDeRemblai().isEmpty()) {
            donnees = String.valueOf(donnees) + "<p>" + espaces40 + "Aucun mat\u00e9riau de remblai n'a \u00e9t\u00e9 d\u00e9fini</P>";
        } else {
            donnees = String.valueOf(donnees) + "<TABLE border cellspacing=\"0\" cellpadding=\"2\">";
            donnees = String.valueOf(donnees) + "<TR><TD>D\u00e9nomination</TD>";
            donnees = String.valueOf(donnees) + "<TD align=\"center\">Angle de frottement<P>interne (\u00b0)</P></TD>";
            donnees = String.valueOf(donnees) + "<TD align=\"center\">Angle de frottement<P>sol/parement (\u00b0)</P></TD>";
            donnees = String.valueOf(donnees) + "<TD align=\"center\">Poids volumique<P>humide (kN/m3)</P></TD>";
            donnees = String.valueOf(donnees) + "<TD align=\"center\">Poids volumique<P>satur\u00e9 (kN/m3)</P></TD></TR>";
            TreeMap lesMateriaux = projet.getLesMateriauxDeRemblai();
            Vector lesMat = new Vector(lesMateriaux.values());
            for (MRemblai materiauCourant : lesMat) {
                donnees = String.valueOf(donnees) + "<TR><TD>" + materiauCourant.getNom() + "</TD>";
                donnees = String.valueOf(donnees) + "<TD>" + FormatDonnee.FormatDouble(materiauCourant.getPhi()) + "</TD>";
                donnees = String.valueOf(donnees) + "<TD>" + FormatDonnee.FormatDouble(materiauCourant.getDeltaSolParem()) + "</TD>";
                donnees = String.valueOf(donnees) + "<TD>" + FormatDonnee.FormatDouble(materiauCourant.getGamma()) + "</TD>";
                donnees = String.valueOf(donnees) + "<TD>" + FormatDonnee.FormatDouble(materiauCourant.getGammaSat()) + "</TD></TR>";
            }
            donnees = String.valueOf(donnees) + "</TABLE>";
        }
        donnees = String.valueOf(donnees) + "<p></P></BLOCKQUOTE>";
        return donnees;
    }
}

