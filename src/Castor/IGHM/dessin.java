/*
 * Decompiled with CFR 0.152.
 */
package Castor.IGHM;

import Castor.CastorMain;
import Castor.IGHM.point;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.TexturePaint;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;

public class dessin
extends Canvas {
    private CastorMain parent;
    private int E;
    private int H;
    private int BTAL;
    private int BSUP;
    private int EC;
    private int LC;
    private int EB;
    private int BAV;
    private int HB;
    private double FRAM;
    private double FRAV;
    private int Struct;
    private boolean TypeCuvette;
    private int EchX = 100;
    private int EchY = 100;
    private point a;
    private point b;
    private point c;
    private point d;
    private point e;
    private point f;
    private point g;
    private point h;
    private point i;
    private point j;
    private point k;
    private point l;
    private Graphics gr;
    private int hauteur;
    private int largeur;
    private double coeffX = 1.0;
    private double coeffY = 1.0;
    private Image offImage;

    private void setPoints(double Ep, double EBp, double HBp, double ECp, double LCp, double BSUPp, double BTALp, double BAVp, double Hp, double FRAMp, double FRAVp) {
        this.hauteur = this.getHeight();
        this.largeur = this.getWidth();
        this.E = (int)(Ep * 100.0);
        this.EB = (int)(EBp * 100.0);
        this.EC = (int)(ECp * 100.0);
        this.LC = (int)(LCp * 100.0);
        this.HB = (int)(HBp * 100.0);
        this.BSUP = (int)(BSUPp * 100.0);
        this.BTAL = (int)(BTALp * 100.0);
        this.FRAM = FRAMp;
        this.FRAV = FRAVp;
        this.H = (int)(Hp * 100.0);
        this.BAV = (int)(BAVp * 100.0);
        this.fairePoints();
    }

    private void fairePoints() {
        this.a.setCoord(0, 0);
        this.b.setCoord(0, this.E);
        this.c.setCoord(this.BAV, this.E);
        if (!this.TypeCuvette) {
            this.d.setCoord((int)((double)this.BAV + this.FRAV * (double)(this.H - this.EC - this.E)), this.H - this.EC);
        } else {
            this.d.setCoord((int)((double)this.BAV + (double)(this.H - this.E) * this.FRAV - ((double)this.LC - ((double)this.LC - (double)this.EC * this.FRAV) / (1.0 + this.FRAV))), (int)((double)this.H - ((double)this.EC + ((double)this.LC - (double)this.EC * this.FRAV) / (1.0 + this.FRAV))));
        }
        this.e.setCoord((int)((double)this.BAV + this.FRAV * (double)(this.H - this.E) - (double)this.LC), this.H - this.EC);
        this.f.setCoord((int)((double)this.BAV + this.FRAV * (double)(this.H - this.E) - (double)this.LC), this.H);
        this.g.setCoord((int)((double)this.BAV + this.FRAV * (double)(this.H - this.E) + (double)this.BSUP), this.H);
        this.h.setCoord((int)((double)this.BAV + (this.FRAM + this.FRAV) * (double)(this.H - this.E) + (double)this.BSUP), this.E);
        this.i.setCoord((int)((double)this.BAV + (this.FRAM + this.FRAV) * (double)(this.H - this.E) + (double)this.BSUP + (double)this.BTAL), this.E);
        this.j.setCoord((int)((double)this.BAV + (this.FRAM + this.FRAV) * (double)(this.H - this.E) + (double)this.BSUP + (double)this.BTAL), -this.HB);
        this.k.setCoord((int)((double)this.BAV + (this.FRAM + this.FRAV) * (double)(this.H - this.E) + (double)this.BSUP + (double)this.BTAL - (double)this.EB), -this.HB);
        this.l.setCoord((int)((double)this.BAV + (this.FRAM + this.FRAV) * (double)(this.H - this.E) + (double)this.BSUP + (double)this.BTAL - (double)this.EB), 0);
    }

    private void changCoord() {
        this.changX();
        this.changY();
    }

    private void changY() {
        this.a.setOrd(this.hauteur - (this.a.getOrd() + 10 + this.HB));
        this.b.setOrd(this.hauteur - (this.b.getOrd() + 10 + this.HB));
        this.c.setOrd(this.hauteur - (this.c.getOrd() + 10 + this.HB));
        this.d.setOrd(this.hauteur - (this.d.getOrd() + 10 + this.HB));
        this.e.setOrd(this.hauteur - (this.e.getOrd() + 10 + this.HB));
        this.f.setOrd(this.hauteur - (this.f.getOrd() + 10 + this.HB));
        this.g.setOrd(this.hauteur - (this.g.getOrd() + 10 + this.HB));
        this.h.setOrd(this.hauteur - (this.h.getOrd() + 10 + this.HB));
        this.i.setOrd(this.hauteur - (this.i.getOrd() + 10 + this.HB));
        this.j.setOrd(this.hauteur - (this.j.getOrd() + 10 + this.HB));
        this.k.setOrd(this.hauteur - (this.k.getOrd() + 10 + this.HB));
        this.l.setOrd(this.hauteur - (this.l.getOrd() + 10 + this.HB));
    }

    private void changX() {
        int diff = (int)((double)this.LC - this.FRAV * (double)(this.H - this.E) - (double)this.BAV);
        if (diff <= 0) {
            diff = 0;
        }
        this.a.setAbs(this.a.getAbs() + 10 + diff);
        this.b.setAbs(this.b.getAbs() + 10 + diff);
        this.d.setAbs(this.d.getAbs() + 10 + diff);
        this.c.setAbs(this.c.getAbs() + 10 + diff);
        this.e.setAbs(this.e.getAbs() + 10 + diff);
        this.f.setAbs(this.f.getAbs() + 10 + diff);
        this.g.setAbs(this.g.getAbs() + 10 + diff);
        this.h.setAbs(this.h.getAbs() + 10 + diff);
        this.i.setAbs(this.i.getAbs() + 10 + diff);
        this.j.setAbs(this.j.getAbs() + 10 + diff);
        this.k.setAbs(this.k.getAbs() + 10 + diff);
        this.l.setAbs(this.l.getAbs() + 10 + diff);
    }

    private void mettreEchelle() {
        double coeff = 1.0;
        if ((double)(this.H + this.EB + 50) < (double)this.hauteur * 0.85 || (double)(this.H + this.EB + 50) > (double)this.hauteur * 0.95) {
            this.coeffY = this.EchelleY();
        }
        if ((double)(this.BTAL + this.BSUP) + (this.FRAV + this.FRAM) * (double)(this.H - this.E) + Math.max((double)this.LC - this.FRAV * (double)(this.H - this.E), (double)this.BAV) + 50.0 < (double)this.largeur * 0.85 || (double)(50 + this.BTAL) + (this.FRAV + this.FRAM) * (double)(this.H - this.E) + (double)this.BSUP + Math.max((double)this.LC - this.FRAV * (double)(this.H - this.E), (double)this.BAV) > (double)this.largeur * 0.95) {
            this.coeffX = this.EchelleX();
        }
        coeff = Math.min(this.coeffY, this.coeffX);
        this.LC = (int)((double)this.LC * coeff);
        this.BAV = (int)((double)this.BAV * coeff);
        this.BSUP = (int)((double)this.BSUP * coeff);
        this.BTAL = (int)((double)this.BTAL * coeff);
        this.EB = (int)((double)this.EB * coeff);
        this.EchX = (int)((double)this.EchX * coeff);
        this.HB = (int)((double)this.HB * coeff);
        this.H = (int)((double)this.H * coeff);
        this.E = (int)((double)this.E * coeff);
        this.EC = (int)((double)this.EC * coeff);
        this.EchY = (int)((double)this.EchY * coeff);
        this.fairePoints();
    }

    private double EchelleX() {
        return (double)this.largeur / ((double)(this.BTAL + this.BSUP) + (this.FRAV + this.FRAM) * (double)(this.H - this.E) + Math.max((double)this.LC - this.FRAV * (double)(this.H - this.E), (double)this.BAV) + 50.0);
    }

    private double EchelleY() {
        return (double)this.hauteur / (double)(this.H + this.EB + 50);
    }

    private void Dessiner() {
        if (this.ValeursCorrectes()) {
            Graphics2D gr2 = (Graphics2D)this.gr;
            Rectangle Rec = new Rectangle(0, 0, 800, 600);
            Image Im = new ImageIcon(this.parent.getClass().getResource(CastorMain.IMAGE_MOTIF_BARRAGE)).getImage();
            BufferedImage BI = new BufferedImage(Im.getWidth(this), Im.getHeight(this), 1);
            Graphics temp = BI.getGraphics();
            temp.drawImage(Im, 0, 0, null);
            gr2.setPaint(new TexturePaint(BI, Rec));
            int[] abscisses = new int[]{this.a.getAbs(), this.b.getAbs(), this.c.getAbs(), this.d.getAbs(), this.e.getAbs(), this.f.getAbs(), this.g.getAbs(), this.h.getAbs(), this.i.getAbs(), this.j.getAbs(), this.k.getAbs(), this.l.getAbs()};
            int[] ordonnees = new int[]{this.a.getOrd(), this.b.getOrd(), this.c.getOrd(), this.d.getOrd(), this.e.getOrd(), this.f.getOrd(), this.g.getOrd(), this.h.getOrd(), this.i.getOrd(), this.j.getOrd(), this.k.getOrd(), this.l.getOrd()};
            gr2.fillPolygon(abscisses, ordonnees, 12);
            this.DessinerEchelle();
            this.validate();
        }
    }

    private void DessinerEchelle() {
        Color Col = this.gr.getColor();
        this.gr.setColor(new Color(0, 0, 255));
        this.gr.drawLine(this.largeur - (this.EchX + 10), this.EchY + 10, this.largeur - 10, this.EchY + 10);
        this.gr.drawString("1 m", this.largeur - this.EchX - 10, this.EchY + 20);
        this.gr.drawString("1 m", this.largeur - this.EchX - 35, this.EchY - 20);
        this.gr.drawLine(this.largeur - (this.EchX + 10), this.EchY + 10, this.largeur - (this.EchX + 10), 10);
        this.gr.setColor(Col);
    }

    private boolean ValeursCorrectes() {
        return this.H >= this.EC + this.E;
    }

    public void go(Graphics gp, double Ep, double EBp, double HBp, double ECp, double LCp, double BSUPp, double BTALp, double BAVp, double Hp, double FRAMp, double FRAVp, int Structp, boolean TypeCuvette) {
        this.Struct = Structp;
        this.TypeCuvette = TypeCuvette;
        this.a = new point();
        this.b = new point();
        this.c = new point();
        this.d = new point();
        this.e = new point();
        this.f = new point();
        this.g = new point();
        this.h = new point();
        this.i = new point();
        this.j = new point();
        this.k = new point();
        this.l = new point();
        this.paint(gp);
        this.setPoints(Ep, EBp, HBp, ECp, LCp, BSUPp, BTALp, BAVp, Hp, FRAMp, FRAVp);
        this.mettreEchelle();
        this.changCoord();
        this.Dessiner();
    }

    public void paint(Graphics g) {
        Dimension d = this.getSize();
        if (this.gr == null || d.width != this.getSize().width || d.height != this.getSize().height) {
            this.setSize(d);
            this.offImage = this.createImage(d.width, d.height);
            this.gr = this.offImage.getGraphics();
        }
        g.drawImage(this.offImage, 0, 0, this);
    }

    public void setParent(CastorMain parent) {
        this.parent = parent;
    }
}

