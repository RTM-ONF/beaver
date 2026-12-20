/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import Castor.CastorMain;
import java.io.FileWriter;
import java.io.Writer;

public class Redirect {
    public static void faireRedirect(String s, CastorMain parent) {
        try {
            String index = parent.getClass().getResource("./Aide/index_aide.html").getFile();
            index = index.substring(0, index.lastIndexOf("/") + 1);
            String index2 = String.valueOf(index) + "redirect.html";
            FileWriter w = new FileWriter(index2);
            w.write("<HTML> <head> <meta HTTP-EQUIV=\"refresh\" CONTENT=\"0;URL=" + index + "index_aide.html" + "#" + s + "\"></head></html>");
            ((Writer)w).close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

