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

public class dessinCasDeCharge
extends Canvas {
    private CastorMain parent;
    private boolean DJ;
    private boolean SP;
    private int BSEM;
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
    private int HT;
    private int HL;
    private double PenteAtt;
    private int HTav;
    private int HLav;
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
    private point G71;
    private point G72;
    private point G73;
    private point G74;
    private point M1;
    private point M2;
    private point M3;
    private point M4;
    private point M5;
    private point M6;
    private Graphics gr;
    private int hauteur;
    private int largeur;
    private double coeffX = 1.0;
    private double coeffY = 1.0;
    private Image offImage;

    private void setPoints(double Ep, double EBp, double HBp, double ECp, double LCp, double BSUPp, double BTALp, double BAVp, double Hp, double FRAMp, double FRAVp, double HLp, double HTp, double penteAttp, double HTavp, double HLavp) {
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
        this.HL = (int)(HLp * 100.0);
        this.HT = (int)(HTp * 100.0);
        this.PenteAtt = penteAttp;
        this.HTav = (int)(HTavp * 100.0);
        this.HLav = (int)(HLavp * 100.0);
        if (this.HT < this.E) {
            this.HT = this.E;
        }
        this.BSEM = (int)((double)(this.BAV + this.BSUP + this.BTAL) + (this.FRAV + this.FRAM) * (double)(this.H - this.E));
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
        this.G71.setCoord(this.BAV + this.BSUP + (int)((this.FRAV + this.FRAM) * (double)(this.H - this.E)) - (int)((double)(this.HT - this.E) * this.FRAM), this.HT);
        this.G72.setCoord(this.BAV + this.BSUP + (int)((this.FRAV + this.FRAM) * (double)(this.H - this.E)) + this.BSUP + this.BTAL * 4 / 3, this.HT + (int)(((double)(this.BTAL * 4 / 3) + this.FRAM * (double)(this.HT - this.E)) * this.PenteAtt));
        this.G73.setCoord(this.G71.getAbs() - (int)((double)this.HL * this.FRAM), this.G71.getOrd() + this.HL);
        this.G74.setCoord(this.G72.getAbs(), this.G72.getOrd() + this.HL);
        this.M1.setCoord((this.BTAL + this.BSUP) / -4, -this.HB - this.H / 3);
        this.M2.setCoord(this.G72.getAbs(), -this.HB - this.H / 3);
        this.M3.setCoord(this.M1.getAbs(), this.HTav + this.HLav);
        if (this.HTav + this.HLav <= this.E) {
            this.M4.setCoord(0, this.M3.getOrd());
        } else {
            this.M4.setCoord(this.BAV + (int)(this.FRAV * (double)(this.HTav + this.HLav - this.E)), this.M3.getOrd());
        }
        this.M5.setCoord(this.M1.getAbs(), this.HTav);
        if (this.HTav <= this.E) {
            this.M6.setCoord(0, this.HTav);
        } else {
            this.M6.setCoord(this.BAV + (int)(this.FRAV * (double)(this.HTav - this.E)), this.M5.getOrd());
        }
    }

    private void changCoord() {
        this.changX();
        this.changY();
    }

    private void changY() {
        int diff = this.G74.getOrd() - this.H;
        if (diff <= 0) {
            diff = 0;
        }
        this.a.setOrd(this.hauteur - (this.HB + this.H / 3 + this.a.getOrd() + 10));
        this.b.setOrd(this.hauteur - (this.HB + this.H / 3 + this.b.getOrd() + 10));
        this.c.setOrd(this.hauteur - (this.HB + this.H / 3 + this.c.getOrd() + 10));
        this.d.setOrd(this.hauteur - (this.HB + this.H / 3 + this.d.getOrd() + 10));
        this.e.setOrd(this.hauteur - (this.HB + this.H / 3 + this.e.getOrd() + 10));
        this.f.setOrd(this.hauteur - (this.HB + this.H / 3 + this.f.getOrd() + 10));
        this.g.setOrd(this.hauteur - (this.HB + this.H / 3 + this.g.getOrd() + 10));
        this.h.setOrd(this.hauteur - (this.HB + this.H / 3 + this.h.getOrd() + 10));
        this.i.setOrd(this.hauteur - (this.HB + this.H / 3 + this.i.getOrd() + 10));
        this.j.setOrd(this.hauteur - (this.HB + this.H / 3 + this.j.getOrd() + 10));
        this.k.setOrd(this.hauteur - (this.HB + this.H / 3 + this.k.getOrd() + 10));
        this.l.setOrd(this.hauteur - (this.HB + this.H / 3 + this.l.getOrd() + 10));
        this.M1.setOrd(this.hauteur - (this.HB + this.H / 3 + this.M1.getOrd() + 10));
        this.M2.setOrd(this.hauteur - (this.HB + this.H / 3 + this.M2.getOrd() + 10));
        this.M3.setOrd(this.hauteur - (this.HB + this.H / 3 + this.M3.getOrd() + 10));
        this.M4.setOrd(this.hauteur - (this.HB + this.H / 3 + this.M4.getOrd() + 10));
        this.M5.setOrd(this.hauteur - (this.HB + this.H / 3 + this.M5.getOrd() + 10));
        this.M6.setOrd(this.hauteur - (this.HB + this.H / 3 + this.M6.getOrd() + 10));
        this.G71.setOrd(this.hauteur - (this.HB + this.H / 3 + this.G71.getOrd() + 10));
        this.G72.setOrd(this.hauteur - (this.HB + this.H / 3 + this.G72.getOrd() + 10));
        this.G73.setOrd(this.hauteur - (this.HB + this.H / 3 + this.G73.getOrd() + 10));
        this.G74.setOrd(this.hauteur - (this.HB + this.H / 3 + this.G74.getOrd() + 10));
    }

    private void changX() {
        if (this.BAV == 0) {
            this.a.setAbs(this.a.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.b.setAbs(this.b.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.d.setAbs(this.d.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.c.setAbs(this.c.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.e.setAbs(this.e.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.f.setAbs(this.f.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.g.setAbs(this.g.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.h.setAbs(this.h.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.i.setAbs(this.i.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.j.setAbs(this.j.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.k.setAbs(this.k.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.l.setAbs(this.l.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.M1.setAbs(this.M1.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.M2.setAbs(this.M2.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.M3.setAbs(this.M3.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.M4.setAbs(this.M4.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.M5.setAbs(this.M5.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.M6.setAbs(this.M6.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.G71.setAbs(this.G71.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.G72.setAbs(this.G72.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.G73.setAbs(this.G73.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
            this.G74.setAbs(this.G74.getAbs() + 10 + Math.max((int)((double)this.LC - this.FRAV * (double)(this.H - this.E)), (this.BTAL + this.BSUP) / 4));
        } else {
            int diff = (int)((double)this.LC - this.FRAV * (double)(this.H - this.E) - (double)(this.BAV + (this.BTAL + this.BSUP) / 4));
            if (diff <= 0) {
                diff = 0;
            }
            this.a.setAbs(this.a.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.b.setAbs(this.b.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.d.setAbs(this.d.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.c.setAbs(this.c.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.e.setAbs(this.e.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.f.setAbs(this.f.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.g.setAbs(this.g.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.h.setAbs(this.h.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.i.setAbs(this.i.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.j.setAbs(this.j.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.k.setAbs(this.k.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.l.setAbs(this.l.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.M1.setAbs(this.M1.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.M2.setAbs(this.M2.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.M3.setAbs(this.M3.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.M4.setAbs(this.M4.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.M5.setAbs(this.M5.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.M6.setAbs(this.M6.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.G71.setAbs(this.G71.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.G72.setAbs(this.G72.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.G73.setAbs(this.G73.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
            this.G74.setAbs(this.G74.getAbs() + 10 + diff - (this.BTAL + this.BSUP) / -4);
        }
    }

    private void mettreEchelle() {
        double coeff = 1.0;
        if ((double)(this.HB + this.H / 3 + (Math.max(this.H, this.G74.getOrd()) + this.EB + 30)) < (double)this.hauteur * 0.85 || (double)(this.HB + this.H / 3 + (Math.max(this.H, this.G74.getOrd()) + this.EB + 30)) > (double)this.hauteur * 0.95) {
            this.coeffY = this.EchelleY();
        }
        if (1.25 * (double)(this.BTAL + this.BSUP) + (double)this.BSUP + (double)(this.BTAL / 3) + (this.FRAV + this.FRAM) * (double)(this.H - this.E) + Math.max((double)this.LC - this.FRAV * (double)(this.H - this.E), (double)this.BAV) + 30.0 < (double)this.largeur * 0.85 || 30.0 + 1.25 * (double)(this.BTAL + this.BSUP) + (double)this.BSUP + (double)(this.BTAL / 3) + (this.FRAV + this.FRAM) * (double)(this.H - this.E) + Math.max((double)this.LC - this.FRAV * (double)(this.H - this.E), (double)this.BAV) > (double)this.largeur * 0.95) {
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
        this.HT = (int)((double)this.HT * coeff);
        this.HL = (int)((double)this.HL * coeff);
        this.HTav = (int)((double)this.HTav * coeff);
        this.HLav = (int)((double)this.HLav * coeff);
        this.EchY = (int)((double)this.EchY * coeff);
        this.fairePoints();
    }

    private double EchelleX() {
        return (double)this.largeur / (1.25 * (double)(this.BTAL + this.BSUP) + (double)this.BSUP + (double)(this.BTAL / 3) + (this.FRAV + this.FRAM) * (double)(this.H - this.E) + Math.max((double)(10 + this.LC) - this.FRAV * (double)(this.H - this.E), (double)this.BAV) + 30.0);
    }

    private double EchelleY() {
        return (double)this.hauteur / (double)(this.HB + this.H / 3 + (Math.max(this.H, this.G74.getOrd()) + 30 + this.EB));
    }

    private void Dessiner() {
        if (this.ValeursCorrectes()) {
            int[] ordonnees4;
            int[] abscisses4;
            int[] ordonnees2;
            int[] abscisses2;
            Image ImBar = new ImageIcon(this.parent.getClass().getResource(CastorMain.IMAGE_MOTIF_BARRAGE)).getImage();
            Image ImEau = new ImageIcon(this.parent.getClass().getResource(CastorMain.IMAGE_MOTIF_EAU)).getImage();
            Image ImSol = new ImageIcon(this.parent.getClass().getResource(CastorMain.IMAGE_MOTIF_SOL)).getImage();
            Graphics2D gr2 = (Graphics2D)this.gr;
            Rectangle Rec = new Rectangle(0, 0, 800, 600);
            this.gr.setColor(Color.BLUE);
            this.gr.drawLine(this.G73.getAbs(), this.G73.getOrd(), this.G74.getAbs(), this.G74.getOrd());
            this.gr.drawString("", this.G73.getAbs(), this.G73.getOrd());
            this.gr.drawString("", this.G74.getAbs(), this.G74.getOrd());
            this.gr.drawLine(this.M3.getAbs(), this.M3.getOrd(), this.M4.getAbs(), this.M4.getOrd());
            this.gr.drawLine(this.M1.getAbs(), this.M1.getOrd(), this.M2.getAbs(), this.M2.getOrd());
            this.gr.drawLine(this.M1.getAbs(), this.M1.getOrd(), this.M3.getAbs(), this.M3.getOrd());
            this.gr.drawLine(this.M2.getAbs(), this.M2.getOrd(), this.G72.getAbs(), this.G72.getOrd());
            this.gr.drawString("", this.M2.getAbs(), this.M2.getOrd());
            this.gr.drawString("", this.M3.getAbs(), this.M3.getOrd());
            this.gr.drawString("", this.M4.getAbs(), this.M4.getOrd());
            this.gr.setColor(new Color(173, 49, 16));
            this.gr.drawLine(this.G71.getAbs(), this.G71.getOrd(), this.G72.getAbs(), this.G72.getOrd());
            this.gr.drawLine(this.M5.getAbs(), this.M5.getOrd(), this.M6.getAbs(), this.M6.getOrd());
            BufferedImage BISol = new BufferedImage(ImSol.getWidth(this), ImSol.getHeight(this), 1);
            Graphics GraphTexture = BISol.getGraphics();
            GraphTexture.drawImage(ImSol, 0, 0, null);
            gr2.setPaint(new TexturePaint(BISol, Rec));
            if (this.M6.getOrd() <= this.c.getOrd()) {
                abscisses2 = new int[]{this.G71.getAbs(), this.G72.getAbs(), this.M2.getAbs(), this.M1.getAbs(), this.M5.getAbs(), this.M6.getAbs(), this.c.getAbs(), this.b.getAbs(), this.a.getAbs(), this.l.getAbs(), this.k.getAbs(), this.j.getAbs(), this.i.getAbs(), this.h.getAbs()};
                ordonnees2 = new int[]{this.G71.getOrd(), this.G72.getOrd(), this.M2.getOrd(), this.M1.getOrd(), this.M5.getOrd(), this.M6.getOrd(), this.c.getOrd(), this.b.getOrd(), this.a.getOrd(), this.l.getOrd(), this.k.getOrd(), this.j.getOrd(), this.i.getOrd(), this.h.getOrd()};
                gr2.fillPolygon(abscisses2, ordonnees2, 14);
            } else {
                abscisses2 = new int[]{this.G71.getAbs(), this.G72.getAbs(), this.M2.getAbs(), this.M1.getAbs(), this.M5.getAbs(), this.M6.getAbs(), this.a.getAbs(), this.l.getAbs(), this.k.getAbs(), this.j.getAbs(), this.i.getAbs(), this.h.getAbs()};
                ordonnees2 = new int[]{this.G71.getOrd(), this.G72.getOrd(), this.M2.getOrd(), this.M1.getOrd(), this.M5.getOrd(), this.M6.getOrd(), this.a.getOrd(), this.l.getOrd(), this.k.getOrd(), this.j.getOrd(), this.i.getOrd(), this.h.getOrd()};
                gr2.fillPolygon(abscisses2, ordonnees2, 12);
            }
            BufferedImage BIEau = new BufferedImage(ImEau.getWidth(this), ImEau.getHeight(this), 1);
            GraphTexture = BIEau.getGraphics();
            GraphTexture.drawImage(ImEau, 0, 0, null);
            gr2.setPaint(new TexturePaint(BIEau, Rec));
            int[] abscisses3 = new int[]{this.G71.getAbs(), this.G72.getAbs(), this.G74.getAbs(), this.G73.getAbs()};
            int[] ordonnees3 = new int[]{this.G71.getOrd(), this.G72.getOrd(), this.G74.getOrd(), this.G73.getOrd()};
            gr2.fillPolygon(abscisses3, ordonnees3, 4);
            if (this.M4.getOrd() >= this.c.getOrd()) {
                abscisses4 = new int[]{this.M6.getAbs(), this.M5.getAbs(), this.M3.getAbs(), this.M4.getAbs()};
                ordonnees4 = new int[]{this.M6.getOrd(), this.M5.getOrd(), this.M3.getOrd(), this.M4.getOrd()};
                gr2.fillPolygon(abscisses4, ordonnees4, 4);
            } else if (this.M6.getOrd() >= this.c.getOrd()) {
                abscisses4 = new int[]{this.M6.getAbs(), this.M5.getAbs(), this.M3.getAbs(), this.M4.getAbs(), this.c.getAbs(), this.b.getAbs()};
                ordonnees4 = new int[]{this.M6.getOrd(), this.M5.getOrd(), this.M3.getOrd(), this.M4.getOrd(), this.c.getOrd(), this.b.getOrd()};
                gr2.fillPolygon(abscisses4, ordonnees4, 6);
            } else {
                abscisses4 = new int[]{this.M6.getAbs(), this.M5.getAbs(), this.M3.getAbs(), this.M4.getAbs()};
                ordonnees4 = new int[]{this.M6.getOrd(), this.M5.getOrd(), this.M3.getOrd(), this.M4.getOrd()};
                gr2.fillPolygon(abscisses4, ordonnees4, 4);
            }
            BufferedImage BI = new BufferedImage(ImBar.getWidth(this), ImBar.getHeight(this), 1);
            GraphTexture = BI.getGraphics();
            GraphTexture.drawImage(ImBar, 0, 0, null);
            gr2.setPaint(new TexturePaint(BI, Rec));
            int[] abscisses = new int[]{this.a.getAbs(), this.b.getAbs(), this.c.getAbs(), this.d.getAbs(), this.e.getAbs(), this.f.getAbs(), this.g.getAbs(), this.h.getAbs(), this.i.getAbs(), this.j.getAbs(), this.k.getAbs(), this.l.getAbs()};
            int[] ordonnees = new int[]{this.a.getOrd(), this.b.getOrd(), this.c.getOrd(), this.d.getOrd(), this.e.getOrd(), this.f.getOrd(), this.g.getOrd(), this.h.getOrd(), this.i.getOrd(), this.j.getOrd(), this.k.getOrd(), this.l.getOrd()};
            gr2.fillPolygon(abscisses, ordonnees, 12);
            this.DessinerEchelle();
            this.DessinerSousPression();
            this.DessinerD\u00e9jaugeage();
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

    private void DessinerD\u00e9jaugeage() {
        if (this.DJ) {
            int xdj = this.h.getAbs() + (this.G72.getAbs() - this.h.getAbs()) / 2;
            int ydj = this.G72.getOrd() - (this.G72.getOrd() - this.h.getOrd()) / 2;
            String str = "D\u00e9jaugeage";
            this.gr.setColor(Color.WHITE);
            this.gr.fillRect(xdj + 30, ydj + 30, str.length() * 8, 16);
            this.gr.setColor(Color.BLUE);
            this.gr.drawRect(xdj + 30, ydj + 30, str.length() * 8, 16);
            this.gr.drawString(str, xdj + 38, ydj + 42);
        }
    }

    private void DessinerSousPression() {
        if (this.SP) {
            int spx = this.a.getAbs() + (this.l.getAbs() - this.a.getAbs()) / 2;
            int spy = this.a.getOrd() + 5;
            int larg = 10;
            int hpt = 10;
            int hfl = 30;
            int[] spAbscisses = new int[]{spx -= 20, spx + larg, spx + larg / 2, spx + larg / 2, spx - larg / 2, spx - larg / 2, spx - larg};
            int[] spOrdonnes = new int[]{spy, spy + hpt, spy + hpt, spy + hpt + hfl, spy + hpt + hfl, spy + hpt, spy + hpt, spy};
            this.gr.setColor(new Color(150, 213, 236));
            this.gr.fillPolygon(spAbscisses, spOrdonnes, 7);
            int[] spAbscisses2 = new int[]{spx += 40, spx + larg, spx + larg / 2, spx + larg / 2, spx - larg / 2, spx - larg / 2, spx - larg};
            int[] spOrdonnes2 = new int[]{spy, spy + hpt, spy + hpt, spy + hpt + hfl, spy + hpt + hfl, spy + hpt, spy + hpt, spy};
            this.gr.fillPolygon(spAbscisses2, spOrdonnes2, 7);
        }
    }

    private boolean ValeursCorrectes() {
        return this.H >= this.EC + this.E;
    }

    public void go(Graphics gp, double Ep, double EBp, double HBp, double ECp, double LCp, double BSUPp, double BTALp, double BAVp, double Hp, double FRAMp, double FRAVp, double HL, double HT, double PenteAtt, double HTav, double HLav, int Structp, boolean TypeCuvette, boolean DJ, boolean SP) {
        this.Struct = Structp;
        this.TypeCuvette = TypeCuvette;
        this.DJ = DJ;
        this.SP = SP;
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
        this.G71 = new point();
        this.G72 = new point();
        this.G73 = new point();
        this.G74 = new point();
        this.M1 = new point();
        this.M2 = new point();
        this.M3 = new point();
        this.M4 = new point();
        this.M5 = new point();
        this.M6 = new point();
        this.paint(gp);
        this.setPoints(Ep, EBp, HBp, ECp, LCp, BSUPp, BTALp, BAVp, Hp, FRAMp, FRAVp, HL, HT, PenteAtt, HTav, HLav);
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

