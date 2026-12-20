/*
 * Decompiled with CFR 0.152.
 */
package Castor.GestionAffichage;

import java.util.Calendar;

public class GestionDate {
    private static Calendar cal = Calendar.getInstance();

    public static String affDate() {
        String date = "";
        String heure = "";
        String jour = "";
        switch (cal.get(7) - cal.getFirstDayOfWeek()) {
            case 0: {
                jour = "Lundi";
                break;
            }
            case 1: {
                jour = "Mardi";
                break;
            }
            case 2: {
                jour = "Mercredi";
                break;
            }
            case 3: {
                jour = "Jeudi";
                break;
            }
            case 4: {
                jour = "Vendredi";
                break;
            }
            case 5: {
                jour = "Samedi";
                break;
            }
            case 6: {
                jour = "Dimanche";
            }
        }
        date = String.valueOf(date) + jour + " ";
        date = String.valueOf(date) + cal.get(5) + " ";
        String mois = "";
        switch (cal.get(2)) {
            case 0: {
                mois = "Janvier";
                break;
            }
            case 1: {
                mois = "F\u00e9vrier";
                break;
            }
            case 2: {
                mois = "Mars";
                break;
            }
            case 3: {
                mois = "Avril";
                break;
            }
            case 4: {
                mois = "Mai";
                break;
            }
            case 5: {
                mois = "Juin";
                break;
            }
            case 6: {
                mois = "Juillet";
                break;
            }
            case 7: {
                mois = "Ao\u00fbt";
                break;
            }
            case 8: {
                mois = "Septembre";
                break;
            }
            case 9: {
                mois = "Octobre";
                break;
            }
            case 10: {
                mois = "Novembre";
                break;
            }
            case 11: {
                mois = "D\u00e9cembre";
            }
        }
        date = String.valueOf(date) + mois + " ";
        date = String.valueOf(date) + cal.get(1) + " ";
        return date;
    }

    public static String affHeure() {
        String heure = "";
        int h = 0;
        h = cal.get(9) == 0 ? cal.get(10) : cal.get(10) + 12;
        heure = String.valueOf(heure) + h + " heure";
        heure = cal.get(10) > 1 ? String.valueOf(heure) + "s " : String.valueOf(heure) + " ";
        heure = String.valueOf(heure) + cal.get(12) + " minute";
        heure = cal.get(12) > 1 ? String.valueOf(heure) + "s " : String.valueOf(heure) + " ";
        heure = String.valueOf(heure) + cal.get(13) + " seconde";
        heure = cal.get(13) > 1 ? String.valueOf(heure) + "s " : String.valueOf(heure) + " ";
        return heure;
    }
}

