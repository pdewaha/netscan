/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.Host;
import Netscan.NetIf;
import java.awt.Button;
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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Hostinformationpanel
extends Panel
implements ActionListener {
    private TextField ivjip = null;
    private Label ivjIplabel = null;
    private Label ivjNamelabel = null;
    private Label ivjOslabel = null;
    private TextField ivjProbableos = null;
    private TextField ivjReachable = null;
    private Label ivjReachablelabel = null;
    private Button ivjShowservicesbutton = null;
    private Button ivjShowtrustsbutton = null;
    private Label ivjTitlelabel = null;
    private TextField ivjHostname = null;
    private boolean Trustsvisible = false;
    private boolean Eventsvisible = false;
    private boolean Servicesvisible = false;
    private List ivjTrustslist = null;
    private List ivjServiceslist = null;
    private Button ivjMountEventButton = null;
    private NetIf NetPeer = null;
    private List ivjEventslist = null;
    private Button ivjShoweventsbutton = null;

    public Hostinformationpanel() {
        this.initialize();
    }

    public Hostinformationpanel(LayoutManager layout) {
        super(layout);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.getShowtrustsbutton()) {
            this.connEtoM1(e);
        }
        if (e.getSource() == this.getShowservicesbutton()) {
            this.connEtoM3(e);
        }
        if (e.getSource() == this.getMountEventButton()) {
            this.connEtoM4(e);
        }
        if (e.getSource() == this.getShoweventsbutton()) {
            this.connEtoM2(e);
        }
    }

    public void addlocalevent(String pDesc) {
        this.getEventslist().add(pDesc);
    }

    private boolean connEtoM1(ActionEvent arg1) {
        boolean connEtoM1Result = false;
        try {
            connEtoM1Result = this.showtrusts();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM1Result;
    }

    private boolean connEtoM2(ActionEvent arg1) {
        boolean connEtoM2Result = false;
        try {
            connEtoM2Result = this.showevents();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM2Result;
    }

    private boolean connEtoM3(ActionEvent arg1) {
        boolean connEtoM3Result = false;
        try {
            connEtoM3Result = this.showservices();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM3Result;
    }

    private void connEtoM4(ActionEvent arg1) {
        try {
            this.mountEventClicked();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private List getEventslist() {
        if (this.ivjEventslist == null) {
            try {
                this.ivjEventslist = new List(10);
                this.ivjEventslist.setName("Eventslist");
                this.ivjEventslist.setFont(new Font("monospaced", 0, 14));
                this.ivjEventslist.setBackground(Color.white);
                this.ivjEventslist.setBounds(31, 280, 196, 269);
                this.ivjEventslist.setVisible(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjEventslist;
    }

    private TextField getHostname() {
        if (this.ivjHostname == null) {
            try {
                this.ivjHostname = new TextField();
                this.ivjHostname.setName("Hostname");
                ((Component)this.ivjHostname).setBackground(SystemColor.info);
                this.ivjHostname.setBounds(117, 37, 109, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjHostname;
    }

    private TextField getip() {
        if (this.ivjip == null) {
            try {
                this.ivjip = new TextField();
                this.ivjip.setName("ip");
                ((Component)this.ivjip).setBackground(SystemColor.info);
                this.ivjip.setBounds(117, 67, 109, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjip;
    }

    private TextField getIp() {
        if (this.ivjip == null) {
            try {
                this.ivjip = new TextField();
                this.ivjip.setName("ip");
                ((Component)this.ivjip).setBackground(SystemColor.info);
                this.ivjip.setBounds(117, 67, 109, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjip;
    }

    private Label getIplabel() {
        if (this.ivjIplabel == null) {
            try {
                this.ivjIplabel = new Label();
                this.ivjIplabel.setName("Iplabel");
                this.ivjIplabel.setText("IP:");
                this.ivjIplabel.setBounds(31, 67, 18, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjIplabel;
    }

    private Button getMountEventButton() {
        if (this.ivjMountEventButton == null) {
            try {
                this.ivjMountEventButton = new Button();
                this.ivjMountEventButton.setName("MountEventButton");
                this.ivjMountEventButton.setBounds(31, 246, 196, 23);
                this.ivjMountEventButton.setEnabled(false);
                this.ivjMountEventButton.setActionCommand("MountEvent");
                this.ivjMountEventButton.setLabel("Mount event for this host");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMountEventButton;
    }

    private Label getNamelabel() {
        if (this.ivjNamelabel == null) {
            try {
                this.ivjNamelabel = new Label();
                this.ivjNamelabel.setName("Namelabel");
                this.ivjNamelabel.setText("Hostname:");
                this.ivjNamelabel.setBounds(31, 37, 65, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjNamelabel;
    }

    private Label getOslabel() {
        if (this.ivjOslabel == null) {
            try {
                this.ivjOslabel = new Label();
                this.ivjOslabel.setName("Oslabel");
                this.ivjOslabel.setText("Probable OS:");
                this.ivjOslabel.setBounds(31, 127, 75, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjOslabel;
    }

    private TextField getProbableos() {
        if (this.ivjProbableos == null) {
            try {
                this.ivjProbableos = new TextField();
                this.ivjProbableos.setName("Probableos");
                ((Component)this.ivjProbableos).setBackground(SystemColor.info);
                this.ivjProbableos.setBounds(117, 127, 109, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjProbableos;
    }

    private TextField getReachable() {
        if (this.ivjReachable == null) {
            try {
                this.ivjReachable = new TextField();
                this.ivjReachable.setName("Reachable");
                ((Component)this.ivjReachable).setBackground(SystemColor.info);
                this.ivjReachable.setBounds(117, 97, 109, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjReachable;
    }

    private Label getReachablelabel() {
        if (this.ivjReachablelabel == null) {
            try {
                this.ivjReachablelabel = new Label();
                this.ivjReachablelabel.setName("Reachablelabel");
                this.ivjReachablelabel.setText("Reachable:");
                this.ivjReachablelabel.setBounds(31, 97, 74, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjReachablelabel;
    }

    private List getServiceslist() {
        if (this.ivjServiceslist == null) {
            try {
                this.ivjServiceslist = new List();
                this.ivjServiceslist.setName("Serviceslist");
                this.ivjServiceslist.setFont(new Font("monospaced", 0, 14));
                this.ivjServiceslist.setBackground(Color.white);
                this.ivjServiceslist.setBounds(31, 280, 196, 269);
                this.ivjServiceslist.setVisible(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjServiceslist;
    }

    private Button getShoweventsbutton() {
        if (this.ivjShoweventsbutton == null) {
            try {
                this.ivjShoweventsbutton = new Button();
                this.ivjShoweventsbutton.setName("Showeventsbutton");
                this.ivjShoweventsbutton.setBounds(31, 216, 196, 23);
                this.ivjShoweventsbutton.setActionCommand("Show events");
                this.ivjShoweventsbutton.setLabel("Show events for this host");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjShoweventsbutton;
    }

    private Button getShowservicesbutton() {
        if (this.ivjShowservicesbutton == null) {
            try {
                this.ivjShowservicesbutton = new Button();
                this.ivjShowservicesbutton.setName("Showservicesbutton");
                this.ivjShowservicesbutton.setBounds(31, 186, 196, 23);
                this.ivjShowservicesbutton.setLabel("Show services");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjShowservicesbutton;
    }

    private Button getShowtrustsbutton() {
        if (this.ivjShowtrustsbutton == null) {
            try {
                this.ivjShowtrustsbutton = new Button();
                this.ivjShowtrustsbutton.setName("Showtrustsbutton");
                this.ivjShowtrustsbutton.setBounds(31, 157, 196, 23);
                this.ivjShowtrustsbutton.setLabel("Show exports");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjShowtrustsbutton;
    }

    private Label getTitlelabel() {
        if (this.ivjTitlelabel == null) {
            try {
                this.ivjTitlelabel = new Label();
                this.ivjTitlelabel.setName("Titlelabel");
                this.ivjTitlelabel.setFont(new Font("dialog", 3, 14));
                this.ivjTitlelabel.setText("Hostinformation:");
                this.ivjTitlelabel.setBackground(Color.lightGray);
                this.ivjTitlelabel.setBounds(8, 7, 116, 23);
                this.ivjTitlelabel.setForeground(SystemColor.textHighlight);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjTitlelabel;
    }

    private List getTrustslist() {
        if (this.ivjTrustslist == null) {
            try {
                this.ivjTrustslist = new List();
                this.ivjTrustslist.setName("Trustslist");
                this.ivjTrustslist.setFont(new Font("monospaced", 0, 14));
                this.ivjTrustslist.setBackground(Color.white);
                this.ivjTrustslist.setBounds(31, 280, 196, 269);
                this.ivjTrustslist.setVisible(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjTrustslist;
    }

    private void handleException(Throwable exception) {
    }

    private void initConnections() {
        this.getShowtrustsbutton().addActionListener(this);
        this.getShowservicesbutton().addActionListener(this);
        this.getMountEventButton().addActionListener(this);
        this.getShoweventsbutton().addActionListener(this);
    }

    private void initialize() {
        this.setName("Hostinformationpanel");
        this.setLayout(null);
        this.setBackground(Color.lightGray);
        this.setSize(239, 555);
        this.add((Component)this.getTitlelabel(), this.getTitlelabel().getName());
        this.add((Component)this.getIplabel(), this.getIplabel().getName());
        this.add((Component)this.getNamelabel(), this.getNamelabel().getName());
        this.add((Component)this.getReachablelabel(), this.getReachablelabel().getName());
        this.add((Component)this.getOslabel(), this.getOslabel().getName());
        this.add((Component)this.getShowtrustsbutton(), this.getShowtrustsbutton().getName());
        this.add((Component)this.getShoweventsbutton(), this.getShoweventsbutton().getName());
        this.add((Component)this.getShowservicesbutton(), this.getShowservicesbutton().getName());
        this.add((Component)this.getip(), this.getip().getName());
        this.add((Component)this.getHostname(), this.getHostname().getName());
        this.add((Component)this.getReachable(), this.getReachable().getName());
        this.add((Component)this.getProbableos(), this.getProbableos().getName());
        this.add((Component)this.getEventslist(), this.getEventslist().getName());
        this.add((Component)this.getTrustslist(), this.getTrustslist().getName());
        this.add((Component)this.getServiceslist(), this.getServiceslist().getName());
        this.add((Component)this.getMountEventButton(), this.getMountEventButton().getName());
        this.initConnections();
    }

    public void mountEventClicked() {
        if (this.getIp().getText().length() != 0) {
            this.NetPeer.initEventmount(this.getIp().getText());
        } else {
            this.NetPeer.Console.append(">> No host selected\n");
        }
    }

    public void setEnabledformount(boolean pWhat) {
        this.getMountEventButton().setEnabled(pWhat);
    }

    public boolean setHostinformation(Host pHost) {
        int I;
        ((TextComponent)this.getHostname()).setText(pHost.Hostname);
        ((TextComponent)this.getIp()).setText(pHost.Ip);
        ((TextComponent)this.getProbableos()).setText(pHost.Probableos);
        ((TextComponent)this.getReachable()).setText(pHost.Reachable);
        if (pHost.Trustslist != null) {
            this.getTrustslist().removeAll();
            I = 0;
            while (I < pHost.Trustslist.getItemCount()) {
                this.getTrustslist().addItem(pHost.Trustslist.getItem(I));
                ++I;
            }
        }
        if (pHost.Eventslist != null) {
            this.getEventslist().removeAll();
            I = 0;
            while (I < pHost.Eventslist.getItemCount()) {
                this.getEventslist().addItem(pHost.Eventslist.getItem(I));
                ++I;
            }
        }
        if (pHost.Serviceslist != null) {
            this.getServiceslist().removeAll();
            I = 0;
            while (I < pHost.Serviceslist.getItemCount()) {
                this.getServiceslist().addItem(pHost.Serviceslist.getItem(I));
                ++I;
            }
        }
        return true;
    }

    public void setNetpeer(NetIf pNetIf) {
        this.NetPeer = pNetIf;
    }

    public boolean showevents() {
        boolean bl = this.Eventsvisible = !this.Eventsvisible;
        if (this.Eventsvisible) {
            if (this.getServiceslist().isVisible()) {
                this.getServiceslist().setVisible(false);
                this.getShowservicesbutton().setLabel("Show services");
                this.Servicesvisible = false;
            }
            if (this.getTrustslist().isVisible()) {
                this.getTrustslist().setVisible(false);
                this.getShowtrustsbutton().setLabel("Show trustees");
                this.Trustsvisible = false;
            }
            this.getEventslist().setVisible(true);
            this.getShoweventsbutton().setLabel("Hide events for this host");
        } else {
            this.getEventslist().setVisible(false);
            this.getShoweventsbutton().setLabel("Show events for this host");
        }
        return this.Eventsvisible;
    }

    public boolean showservices() {
        boolean bl = this.Servicesvisible = !this.Servicesvisible;
        if (this.Servicesvisible) {
            if (this.getTrustslist().isVisible()) {
                this.getTrustslist().setVisible(false);
                this.getShowtrustsbutton().setLabel("Show exports");
                this.Trustsvisible = false;
            }
            if (this.getEventslist().isVisible()) {
                this.getEventslist().setVisible(false);
                this.getShoweventsbutton().setLabel("Show events for this host");
                this.Eventsvisible = false;
            }
            this.getServiceslist().setVisible(true);
            this.getShowservicesbutton().setLabel("Hide services");
        } else {
            this.getServiceslist().setVisible(false);
            this.getShowservicesbutton().setLabel("Show services");
        }
        return this.Servicesvisible;
    }

    public boolean showtrusts() {
        boolean bl = this.Trustsvisible = !this.Trustsvisible;
        if (this.Trustsvisible) {
            if (this.getServiceslist().isVisible()) {
                this.getServiceslist().setVisible(false);
                this.getShowservicesbutton().setLabel("Show services");
                this.Servicesvisible = false;
            }
            if (this.getEventslist().isVisible()) {
                this.getEventslist().setVisible(false);
                this.getShoweventsbutton().setLabel("Show events for this host");
                this.Eventsvisible = false;
            }
            this.getTrustslist().setVisible(true);
            this.getShowtrustsbutton().setLabel("Hide exports");
        } else {
            this.getTrustslist().setVisible(false);
            this.getShowtrustsbutton().setLabel("Show exports");
        }
        return this.Trustsvisible;
    }
}
