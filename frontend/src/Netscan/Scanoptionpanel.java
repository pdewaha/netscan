/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.Protocol;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Label;
import java.awt.LayoutManager;
import java.awt.List;
import java.awt.Panel;
import java.awt.SystemColor;
import java.awt.TextComponent;
import java.awt.TextField;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class Scanoptionpanel
extends Panel
implements ItemListener {
    private TextField ivjEndingIP = null;
    private Checkbox ivjLookupHostname = null;
    private Label ivjNamelabel = null;
    private Label ivjNamelabel1 = null;
    private Checkbox ivjPing = null;
    private TextField ivjStartingIP = null;
    private Label ivjTitlelabel = null;
    private Checkbox ivjPortscan = null;
    private List ivjPortsList = null;
    private Checkbox ivjTrust = null;
    private Protocol ProtParser = null;

    public Scanoptionpanel() {
        this.initialize();
    }

    public Scanoptionpanel(LayoutManager layout) {
        super(layout);
    }

    private void connEtoM1(ItemEvent arg1) {
        try {
            this.getPortsList().setEnabled(this.getPortscan().getState());
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    public String geteip() {
        return this.getEndingIP().getText();
    }

    private TextField getEndingIP() {
        if (this.ivjEndingIP == null) {
            try {
                this.ivjEndingIP = new TextField();
                this.ivjEndingIP.setName("EndingIP");
                ((TextComponent)this.ivjEndingIP).setText("192.168.1.5");
                ((Component)this.ivjEndingIP).setBackground(SystemColor.info);
                this.ivjEndingIP.setBounds(110, 89, 109, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjEndingIP;
    }

    public boolean getLHname() {
        return this.getLookupHostname().getState();
    }

    public List getList() {
        return this.getPortsList();
    }

    private Checkbox getLookupHostname() {
        if (this.ivjLookupHostname == null) {
            try {
                this.ivjLookupHostname = new Checkbox();
                this.ivjLookupHostname.setName("LookupHostname");
                this.ivjLookupHostname.setBounds(31, 144, 145, 23);
                this.ivjLookupHostname.setLabel("Hostnamelookup");
                this.ivjLookupHostname.setState(true);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLookupHostname;
    }

    private Label getNamelabel() {
        if (this.ivjNamelabel == null) {
            try {
                this.ivjNamelabel = new Label();
                this.ivjNamelabel.setName("Namelabel");
                this.ivjNamelabel.setText("Starting IP:");
                this.ivjNamelabel.setBounds(31, 55, 65, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjNamelabel;
    }

    private Label getNamelabel1() {
        if (this.ivjNamelabel1 == null) {
            try {
                this.ivjNamelabel1 = new Label();
                this.ivjNamelabel1.setName("Namelabel1");
                this.ivjNamelabel1.setText("Ending IP:");
                this.ivjNamelabel1.setBounds(31, 88, 65, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjNamelabel1;
    }

    private Checkbox getPing() {
        if (this.ivjPing == null) {
            try {
                this.ivjPing = new Checkbox();
                this.ivjPing.setName("Ping");
                this.ivjPing.setBounds(31, 173, 79, 23);
                this.ivjPing.setLabel("Ping");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPing;
    }

    public boolean getPingstate() {
        return this.getPing().getState();
    }

    public List getPortlist() {
        return this.getPortsList();
    }

    private Checkbox getPortscan() {
        if (this.ivjPortscan == null) {
            try {
                this.ivjPortscan = new Checkbox();
                this.ivjPortscan.setName("Portscan");
                this.ivjPortscan.setBounds(31, 229, 108, 23);
                this.ivjPortscan.setLabel("Port scans");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPortscan;
    }

    private List getPortsList() {
        if (this.ivjPortsList == null) {
            try {
                this.ivjPortsList = new List(0);
                this.ivjPortsList.setName("PortsList");
                this.ivjPortsList.setBackground(Color.white);
                this.ivjPortsList.setMultipleMode(true);
                this.ivjPortsList.setFont(new Font("monospaced", 0, 14));
                this.ivjPortsList.setBounds(31, 267, 196, 282);
                this.ivjPortsList.setEnabled(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPortsList;
    }

    public boolean getScanport() {
        return this.getPortscan().getState();
    }

    public String getsip() {
        return this.getStartingIP().getText();
    }

    private TextField getStartingIP() {
        if (this.ivjStartingIP == null) {
            try {
                this.ivjStartingIP = new TextField();
                this.ivjStartingIP.setName("StartingIP");
                ((TextComponent)this.ivjStartingIP).setText("192.168.1.1");
                ((Component)this.ivjStartingIP).setBackground(SystemColor.info);
                this.ivjStartingIP.setBounds(112, 56, 109, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjStartingIP;
    }

    private Label getTitlelabel() {
        if (this.ivjTitlelabel == null) {
            try {
                this.ivjTitlelabel = new Label();
                this.ivjTitlelabel.setName("Titlelabel");
                this.ivjTitlelabel.setFont(new Font("dialog", 3, 14));
                this.ivjTitlelabel.setText("Scanoptions:");
                this.ivjTitlelabel.setBackground(Color.lightGray);
                this.ivjTitlelabel.setBounds(17, 19, 116, 23);
                this.ivjTitlelabel.setForeground(SystemColor.textHighlight);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjTitlelabel;
    }

    private Checkbox getTrust() {
        if (this.ivjTrust == null) {
            try {
                this.ivjTrust = new Checkbox();
                this.ivjTrust.setName("Trust");
                this.ivjTrust.setBounds(31, 201, 121, 23);
                this.ivjTrust.setLabel("Check exports");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjTrust;
    }

    public boolean getTruststate() {
        return this.getTrust().getState();
    }

    private void handleException(Throwable exception) {
    }

    private void initConnections() {
        this.getPortscan().addItemListener(this);
    }

    private void initialize() {
        this.setName("Scanoptionpanel");
        ((Component)this).setFont(new Font("dialog", 0, 12));
        this.setLayout(null);
        this.setBackground(Color.lightGray);
        this.setSize(239, 555);
        this.add((Component)this.getTitlelabel(), this.getTitlelabel().getName());
        this.add((Component)this.getStartingIP(), this.getStartingIP().getName());
        this.add((Component)this.getNamelabel(), this.getNamelabel().getName());
        this.add((Component)this.getNamelabel1(), this.getNamelabel1().getName());
        this.add((Component)this.getEndingIP(), this.getEndingIP().getName());
        this.add((Component)this.getLookupHostname(), this.getLookupHostname().getName());
        this.add((Component)this.getPing(), this.getPing().getName());
        this.add((Component)this.getTrust(), this.getTrust().getName());
        this.add((Component)this.getPortscan(), this.getPortscan().getName());
        this.add((Component)this.getPortsList(), this.getPortsList().getName());
        this.initConnections();
        this.ProtParser = new Protocol();
        int I = 0;
        while (I < this.ProtParser.getAmount()) {
            this.getPortlist().add(this.ProtParser.buildString(this.ProtParser.getServiceInDatabase(I)));
            ++I;
        }
    }

    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == this.getPortscan()) {
            this.connEtoM1(e);
        }
    }
}
