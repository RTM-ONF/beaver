/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import Castor.CastorMain;
import Castor.ES.PrintJTable;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import javax.swing.JTable;
import javax.swing.RepaintManager;

public class PrintFrame
implements Printable {
    private Component frameAimprimer;
    private Graphics2D essai;
    private JTable tableView1;
    private JTable tableView2;
    private JTable tableView3;
    private CastorMain parent;
    private Font fontAvant;
    private Font fontTB1;
    private int numPage = 1;
    private int nbPages = 1;

    public static void printComp(Component c, JTable JT1, JTable JT2, JTable JT3, CastorMain parent) {
        new PrintFrame(c, JT1, JT2, JT3, parent).print();
    }

    public PrintFrame(Component frameAimprimer, JTable JT1, JTable JT2, JTable JT3, CastorMain parent) {
        this.frameAimprimer = frameAimprimer;
        this.fontAvant = frameAimprimer.getFont();
        this.frameAimprimer.setFont(new Font(null, 0, 9));
        this.parent = parent;
        this.tableView1 = JT1;
        this.tableView2 = JT2;
        this.tableView3 = JT3;
    }

    public void print() {
        PrinterJob printJob = PrinterJob.getPrinterJob();
        PageFormat pf = printJob.defaultPage();
        printJob.setPrintable(this);
        if (printJob.printDialog()) {
            try {
                PrintJTable pj;
                if (this.frameAimprimer != null) {
                    try {
                        printJob.print();
                    }
                    catch (PrinterException e) {
                        System.out.println("Erreur d'impression de la frame");
                        e.printStackTrace();
                    }
                }
                if (this.tableView1 != null) {
                    pj = new PrintJTable(this.tableView1, this.parent, this.numPage + 1);
                    pj.setNumPage(this.numPage + 1);
                    printJob.setPrintable(pj);
                    printJob.print();
                }
                if (this.tableView2 != null) {
                    if (this.tableView1 != null) {
                        ++this.numPage;
                    }
                    pj = new PrintJTable(this.tableView2, this.parent);
                    pj.setNumPage(this.numPage);
                    printJob.setPrintable(pj);
                    printJob.print();
                }
                if (this.tableView3 != null) {
                    if (this.tableView1 != null) {
                        ++this.numPage;
                    }
                    if (this.tableView2 != null) {
                        ++this.numPage;
                    }
                    pj = new PrintJTable(this.tableView3, this.parent);
                    pj.setNumPage(this.numPage);
                    printJob.setPrintable(pj);
                    printJob.print();
                }
            }
            catch (PrinterException pe) {
                System.out.println("Erreur Impression: " + pe);
            }
        }
        this.frameAimprimer.setFont(this.fontAvant);
    }

    public int print(Graphics g, PageFormat pageFormat, int pageIndex) {
        double longueur = this.frameAimprimer.getHeight();
        Graphics2D g2d = (Graphics2D)g;
        g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
        g2d.setColor(Color.black);
        g2d.setFont(new Font("MS Sans Serif", 2, 8));
        int fontHeight = g2d.getFontMetrics().getHeight();
        int fontDescent = g2d.getFontMetrics().getDescent();
        double pageHeight = pageFormat.getImageableHeight() - (double)(fontHeight + fontDescent);
        double pageWidth = pageFormat.getImageableWidth();
        this.nbPages = (int)Math.ceil((double)this.frameAimprimer.getHeight() / (pageHeight - 101.0));
        if (pageIndex > this.nbPages) {
            return 1;
        }
        String fichier = "Fichier '" + this.parent.getDir() + this.parent.getNomFichier() + "'";
        String page = "";
        page = this.tableView1 != null ? "Page: " + (pageIndex + 1) + "/" + (this.nbPages + 1) : "Page: " + (pageIndex + 1) + "/" + (this.nbPages + 1);
        double longueurPage = g2d.getFontMetrics().stringWidth(page);
        g2d.drawString(fichier, 0, (int)(pageHeight + (double)fontHeight - (double)fontDescent));
        g2d.drawString(page, (int)(pageWidth - longueurPage), (int)(pageHeight + (double)fontHeight - (double)fontDescent));
        g2d.translate(0.0, (double)(-pageIndex) * (pageFormat.getImageableHeight() - 50.0));
        g2d.setClip(0, (int)((pageFormat.getImageableHeight() - 50.0) * (double)pageIndex), (int)pageFormat.getImageableWidth(), (int)pageFormat.getImageableHeight() - 50);
        PrintFrame.enableDoubleBuffering(this.frameAimprimer);
        if ((double)this.frameAimprimer.getWidth() > pageFormat.getImageableWidth()) {
            this.frameAimprimer.setSize(new Dimension((int)pageFormat.getImageableWidth(), this.frameAimprimer.getHeight() - 50));
        }
        System.out.println("******Impression Frame **********");
        System.out.println("numpage: " + this.numPage);
        System.out.println("pageIndex: " + pageIndex);
        System.out.println("pageIndex: " + this.nbPages);
        System.out.println("******fin**********");
        this.frameAimprimer.paint(g2d);
        PrintFrame.enableDoubleBuffering(this.frameAimprimer);
        this.numPage = pageIndex;
        return 0;
    }

    public static void disableDoubleBuffering(Component c) {
        RepaintManager currentManager = RepaintManager.currentManager(c);
        currentManager.setDoubleBufferingEnabled(false);
    }

    public static void enableDoubleBuffering(Component c) {
        RepaintManager currentManager = RepaintManager.currentManager(c);
        currentManager.setDoubleBufferingEnabled(true);
    }
}

