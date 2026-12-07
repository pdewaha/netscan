/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.Application;
import Netscan.Host;
import java.awt.Adjustable;
import java.awt.Color;
import java.awt.Component;
import java.awt.Image;
import java.awt.Panel;
import java.awt.ScrollPane;

public class MapPane
extends ScrollPane {
    public int x = 5;
    public int y = 5;
    public Image Windowsmachineimage = null;
    public Image Unixmachineimage = null;
    public float Mapscale = 1.0f;
    public Host[] Hostlist = null;
    public int cHost = 0;
    private Panel ivjPanel = null;
    private Adjustable vadjust = null;
    private Adjustable hadjust = null;
    boolean Wrap = false;
    int Maxwidth;
    int Maxheight;
    int UWidth;
    int WWidth;
    int UHeight;
    int WHeight;

    public MapPane() {
        this.initialize();
    }

    public MapPane(int pPolice) {
        super(pPolice);
        this.initialize();
    }

    public void clearMap() {
        this.x = 5;
        this.y = 5;
        int I = 0;
        while (I < this.cHost) {
            this.Hostlist[I] = null;
            ++I;
        }
        this.getPanel().removeAll();
        this.cHost = 0;
        this.getPanel().setSize((int)((double)this.getSize().width * 0.8), (int)((double)this.getSize().height * 0.8));
        this.doLayout();
    }

    public float getmapscalefactor() {
        return this.Mapscale;
    }

    private Panel getPanel() {
        if (this.ivjPanel == null) {
            try {
                this.ivjPanel = new Panel();
                this.ivjPanel.setName("Panel");
                this.ivjPanel.setLayout(null);
                this.ivjPanel.setBackground(Color.lightGray);
                this.ivjPanel.setLocation(0, 0);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPanel;
    }

    private void handleException(Throwable exception) {
    }

    public void hostwrap(boolean pWhat) {
        this.Wrap = pWhat;
    }

    private void initialize() {
        this.setName("MapPane");
        this.setBackground(Color.lightGray);
        this.setSize(200, 200);
        this.add((Component)this.getPanel(), this.getPanel().getName());
        this.Unixmachineimage = this.getToolkit().getImage("unix.gif");
        this.Windowsmachineimage = this.getToolkit().getImage("windows.gif");
        this.Hostlist = new Host[65535];
        this.vadjust = this.getVAdjustable();
        this.hadjust = this.getHAdjustable();
        this.hadjust.setUnitIncrement(50);
        this.vadjust.setUnitIncrement(50);
    }

    public void mounthost(Application pParent, Host pHost) {
        while ((this.UWidth = this.Unixmachineimage.getWidth(null)) < 0) {
        }
        while ((this.WWidth = this.Windowsmachineimage.getWidth(null)) < 0) {
        }
        while ((this.UHeight = this.Unixmachineimage.getHeight(null)) < 0) {
        }
        while ((this.WHeight = this.Windowsmachineimage.getHeight(null)) < 0) {
        }
        this.Maxheight = this.UHeight > this.WHeight ? this.UHeight : this.WHeight;
        this.Maxwidth = this.UWidth > this.WWidth ? this.UWidth : this.WWidth;
        this.Hostlist[this.cHost] = new Host(pParent, this, pHost, this.x, this.y);
        this.getPanel().add((Component)this.Hostlist[this.cHost], this.Hostlist[this.cHost].getName());
        if (pHost.Probableos.regionMatches(0, "UNIX or SERVER BOX", 0, 18)) {
            if (this.Wrap) {
                if (this.x + 60 + (int)(this.Mapscale * (float)this.Unixmachineimage.getWidth(null)) + 30 + (int)(this.Mapscale * (float)this.Maxwidth) > this.getSize().width) {
                    this.y += (int)((float)this.Maxheight * this.Mapscale) + 50;
                } else {
                    this.x += 30 + (int)(this.Mapscale * (float)this.Unixmachineimage.getWidth(null));
                }
            } else {
                this.x += 30 + (int)(this.Mapscale * (float)this.Unixmachineimage.getWidth(null));
            }
        } else if (this.Wrap) {
            if (this.x + 30 + (int)(this.Mapscale * (float)this.Windowsmachineimage.getWidth(null)) + 30 + (int)(this.Mapscale * (float)this.Maxwidth) > this.getSize().width) {
                this.x = 5;
                this.y += (int)((float)this.Maxheight * this.Mapscale) + 50;
            } else {
                this.x += 30 + (int)(this.Mapscale * (float)this.Windowsmachineimage.getWidth(null));
            }
        } else {
            this.x += 30 + (int)(this.Mapscale * (float)this.Windowsmachineimage.getWidth(null));
        }
        if (this.getPanel().getSize().width < this.x) {
            this.getPanel().setSize(this.getPanel().getSize().width + 80, this.getPanel().getSize().height);
        }
        this.doLayout();
        ++this.cHost;
    }

    public void setmapscalefactor(float pMapscale) {
        this.Mapscale = pMapscale;
        this.x = 5;
        this.y = 5;
        int I = 0;
        while (I < this.cHost) {
            this.Hostlist[I].draw(this.x, this.y);
            if (this.Hostlist[I].Probableos == "UNIX or SERVER BOX") {
                if (this.Wrap) {
                    if (this.x + 60 + (int)(this.Mapscale * (float)this.Unixmachineimage.getWidth(null)) + 30 + (int)(this.Mapscale * (float)this.Maxwidth) > this.getSize().width) {
                        this.y += (int)((float)this.Maxheight * this.Mapscale) + 50;
                    } else {
                        this.x += 30 + (int)(this.Mapscale * (float)this.Unixmachineimage.getWidth(null));
                    }
                } else {
                    this.x += 30 + (int)(this.Mapscale * (float)this.Unixmachineimage.getWidth(null));
                }
            } else if (this.Wrap) {
                if (this.x + 30 + (int)(this.Mapscale * (float)this.Windowsmachineimage.getWidth(null)) + 30 + (int)(this.Mapscale * (float)this.Maxwidth) > this.getSize().width) {
                    this.x = 5;
                    this.y += (int)((float)this.Maxheight * this.Mapscale) + 50;
                } else {
                    this.x += 30 + (int)(this.Mapscale * (float)this.Windowsmachineimage.getWidth(null));
                }
            } else {
                this.x += 30 + (int)(this.Mapscale * (float)this.Windowsmachineimage.getWidth(null));
            }
            ++I;
        }
    }
}
