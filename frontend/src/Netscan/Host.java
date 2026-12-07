/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.Application;
import Netscan.MapPane;
import java.awt.Canvas;
import java.awt.Event;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.List;

public class Host
extends Canvas {
    private Application Appparent = null;
    private MapPane Mapparent = null;
    private int x;
    private int y;
    public String Hostname = "localhost";
    public String Ip = "192.168.1.1";
    public String Probableos = "UNIX";
    public String Reachable = "NO";
    public List Trustslist = null;
    public List Eventslist = null;
    public List Serviceslist = null;
    public int Boundwidth;
    public int Boundheight;

    public Host() {
        this.initialize();
    }

    public Host(Application pAppparent, MapPane pMapparent, Host pHost, int pX, int pY) {
        this.initialize();
        this.Appparent = pAppparent;
        this.Mapparent = pMapparent;
        this.Hostname = pHost.Hostname;
        this.Ip = pHost.Ip;
        this.Reachable = pHost.Reachable;
        this.Probableos = pHost.Probableos;
        this.Trustslist = pHost.Trustslist;
        this.Serviceslist = pHost.Serviceslist;
        this.Eventslist = pHost.Eventslist;
        this.setName(this.Ip);
        this.x = pX;
        this.y = pY;
        this.draw(this.x, this.y);
    }

    public void draw(int pX, int pY) {
        this.x = pX;
        this.y = pY;
        this.repaint();
    }

    private void handleException(Throwable exception) {
    }

    private void initialize() {
        this.setSize(150, 150);
    }

    public boolean mouseDown(Event evt, int x, int y) {
        this.Appparent.getConsole().append(">> Host: " + this.getName() + " selected..\n");
        this.Appparent.getHostinformation().setHostinformation(this);
        this.Appparent.showHostStuff();
        return false;
    }

    public void paint(Graphics g) {
        if (this.Probableos.regionMatches(0, "UNIX or SERVER BOX", 0, 18)) {
            this.Boundwidth = 10 + (int)(this.Mapparent.Mapscale * (float)this.Mapparent.Unixmachineimage.getWidth(null));
            this.Boundheight = 20 + (int)(this.Mapparent.Mapscale * (float)this.Mapparent.Unixmachineimage.getHeight(null));
        } else {
            this.Boundwidth = 10 + (int)(this.Mapparent.Mapscale * (float)this.Mapparent.Windowsmachineimage.getWidth(null));
            this.Boundheight = 20 + (int)(this.Mapparent.Mapscale * (float)this.Mapparent.Windowsmachineimage.getHeight(null));
        }
        this.setBounds(this.x, this.y, this.Boundwidth, this.Boundheight);
        if (this.Probableos.regionMatches(0, "UNIX or SERVER BOX", 0, 18)) {
            g.drawImage(this.Mapparent.Unixmachineimage, 5, 5, this.Boundwidth - 5, this.Boundheight - 15, null);
        } else {
            g.drawImage(this.Mapparent.Windowsmachineimage, 5, 5, this.Boundwidth - 5, this.Boundheight - 15, null);
        }
        g.setFont(new Font(g.getFont().getName(), g.getFont().getStyle(), 9));
        g.drawString(this.getName(), 5, this.Boundheight);
    }
}
