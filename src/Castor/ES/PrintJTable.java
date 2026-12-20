/*
 * Decompiled with CFR 0.152.
 */
package Castor.ES;

import Castor.CastorMain;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import javax.swing.JTable;

public class PrintJTable
implements Printable {
    private JTable tableView;
    private CastorMain parent;
    private int NumPage;

    public static void printComp(JTable c, CastorMain parent) {
        new PrintJTable(c, parent).print();
    }

    public PrintJTable(JTable JTableAimprimer, CastorMain parent) {
        this.parent = parent;
        this.tableView = JTableAimprimer;
        System.out.println(String.valueOf(this.tableView.getName()) + ":" + this.NumPage);
    }

    public PrintJTable(JTable JTableAimprimer, CastorMain parent, int numPage) {
        this.parent = parent;
        this.tableView = JTableAimprimer;
        this.NumPage = numPage;
        System.out.println(String.valueOf(this.tableView.getName()) + ":" + this.NumPage);
    }

    public void print() {
        PageFormat pf = new PageFormat();
        PrinterJob printJob = PrinterJob.getPrinterJob();
        printJob.setPrintable(this);
        pf = printJob.pageDialog(pf);
        if (printJob.printDialog()) {
            try {
                printJob.print();
            }
            catch (PrinterException pe) {
                System.out.println("Erreur Impression: " + pe);
            }
        }
    }

    public int print(Graphics g, PageFormat pageFormat, int pageIndex) throws PrinterException {
        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(Color.black);
        g2.setFont(new Font("MS Sans Serif", 2, 8));
        int fontHeight = g2.getFontMetrics().getHeight();
        int fontDescent = g2.getFontMetrics().getDescent();
        double pageHeight = pageFormat.getImageableHeight() - (double)fontHeight;
        double pageWidth = pageFormat.getImageableWidth();
        double tableWidth = this.tableView.getColumnModel().getTotalColumnWidth();
        double scale = 1.0;
        if (tableWidth >= pageWidth) {
            scale = pageWidth / tableWidth;
        }
        double headerHeightOnPage = (double)this.tableView.getTableHeader().getHeight() * scale;
        double tableWidthOnPage = tableWidth * scale;
        double oneRowHeight = (double)(this.tableView.getRowHeight() + this.tableView.getRowMargin()) * scale;
        int numRowsOnAPage = (int)((pageHeight - headerHeightOnPage) / oneRowHeight);
        double pageHeightForTable = oneRowHeight * (double)(numRowsOnAPage + 1);
        int totalNumPages = (int)Math.ceil((double)this.tableView.getRowCount() / (double)numRowsOnAPage);
        if (pageIndex >= totalNumPages) {
            return 1;
        }
        g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
        String essaiTitre = "Tableau r\u00e9capitulatif des actions : ";
        g2.drawString(essaiTitre, 0, 0);
        String dateCalc = this.parent.getLePDC().getDateCalcul();
        if (dateCalc.compareTo("") == 0) {
            dateCalc = "Aucun calcul";
        }
        String fichier = "Fichier '" + this.parent.getDir() + this.parent.getNomFichier() + "'";
        String page = "Page: " + this.NumPage + "/" + this.NumPage;
        double longueurPage = g2.getFontMetrics().stringWidth(page);
        g2.drawString(fichier, 0, (int)(pageHeight + (double)fontHeight - (double)fontDescent));
        g2.drawString(page, (int)(pageWidth - longueurPage), (int)(pageHeight + (double)fontHeight - (double)fontDescent));
        g2.translate(0.0, headerHeightOnPage);
        g2.translate(0.0, (double)(-pageIndex) * pageHeightForTable);
        if (pageIndex + 1 == totalNumPages) {
            int lastRowPrinted = numRowsOnAPage * pageIndex;
            int numRowsLeft = this.tableView.getRowCount() - lastRowPrinted;
            g2.setClip(0, (int)(pageHeightForTable * (double)pageIndex), (int)Math.ceil(tableWidthOnPage), (int)Math.ceil(oneRowHeight * (double)numRowsLeft));
        } else {
            g2.setClip(0, (int)(pageHeightForTable * (double)pageIndex), (int)Math.ceil(tableWidthOnPage), (int)Math.ceil(pageHeightForTable));
        }
        g2.scale(scale, scale);
        this.tableView.paint(g2);
        g2.scale(1.0 / scale, 1.0 / scale);
        g2.translate(0.0, (double)pageIndex * pageHeightForTable);
        g2.translate(0.0, -headerHeightOnPage);
        g2.setClip(0, 0, (int)Math.ceil(tableWidthOnPage), (int)Math.ceil(headerHeightOnPage));
        g2.scale(scale, scale);
        this.tableView.getTableHeader().paint(g2);
        return 0;
    }

    public void setNumPage(int NumPage) {
        this.NumPage = NumPage;
    }

    public int getNumPage() {
        return this.NumPage;
    }
}

