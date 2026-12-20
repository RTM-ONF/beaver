/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import java.text.DecimalFormat;

public class FormatDonnee {
    public static double FormatDouble(double d) {
        DecimalFormat form = new DecimalFormat("0.000");
        if (d > -1.0 && d < 1.0) {
            form = new DecimalFormat(".000");
        }
        if (1.0 <= d && d < 100.0 || -1.0 >= d && d > -100.0) {
            form = new DecimalFormat("00.00");
        }
        if (100.0 <= d && d < 1000.0 || -100.0 >= d && d > -1000.0) {
            form = new DecimalFormat("000.0");
        }
        if (1000.0 <= d || d <= -1000.0) {
            form = new DecimalFormat("0000");
        }
        String s = form.format(d);
        try {
            Number n = form.parse(s);
            return n.doubleValue();
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }

    public static String FormatString(String s) {
        int index = s.indexOf(".");
        if (index != -1 && s.length() > index + 4) {
            s = s.substring(0, index + 4);
        }
        return s;
    }
}

