/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.Application;
import Netscan.ClientServerPreferences;
import Netscan.EventDel;
import Netscan.EventDialog;
import Netscan.Host;
import Netscan.Protocol;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.List;
import java.awt.Panel;
import java.awt.SystemColor;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class NetIf
extends Thread
implements ActionListener {
    public TextArea Console = null;
    private boolean TraceCChannel = false;
    private Socket CChannel = null;
    private Socket DChannel = null;
    private BufferedReader CIn = null;
    private BufferedWriter COut = null;
    private BufferedReader DIn = null;
    private BufferedWriter DOut = null;
    private Panel ivjContentsPane = null;
    private Label ivjLabel1 = null;
    private TextField ivjPasswordField = null;
    private Dialog ivjPasswordQuery = null;
    private Button ivjOkButton = null;
    private boolean CChbusy = false;
    private boolean DChbusy = false;
    private Button ExternButton = null;
    private boolean DoPoll = false;
    private Panel ivjContentsPane1 = null;
    private Button ivjOkButton2 = null;
    private Dialog ivjScancompleteDialog = null;
    private Label ivjScanresultLabel1 = null;
    private boolean JobFinishedPoll = false;
    public boolean AutoConnectDCh = true;
    public ClientServerPreferences Settings = null;
    public boolean DCHConnected = false;
    public Application Root = null;
    private boolean AutoDownload = false;
    public Protocol ProtParser = null;
    boolean HLookup;
    boolean Reachable;
    boolean Canonical;
    boolean Trust;
    boolean Portscan;
    private boolean CCHConnected = false;
    public boolean QueueFull = false;
    private EventDialog Eventdialog = null;
    public EventDel EventDeletion = null;

    public NetIf() {
        this.initialize();
    }

    public void abortScan() {
        this.JobFinishedPoll = false;
        this.DoPoll = false;
        this.writelnCCh("ABORT");
        this.readAll();
        this.DoPoll = true;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.getOkButton()) {
            this.connEtoM1(e);
        }
        if (e.getSource() == this.getOkButton2()) {
            this.connEtoM2(e);
        }
    }

    public void addlocalevent(String pdesc) {
        this.Root.addhostinfolocalevent(pdesc);
    }

    public boolean checkIfActiveJob() {
        this.writelnCCh("JOBACTIVE?");
        if (this.TraceCChannel) {
            this.Console.append("JOBACTIVE? ");
        }
        if (this.readAll().regionMatches(0, "YES", 0, 3)) {
            this.Console.append(">> Found active job\n");
            this.JobFinishedPoll = true;
            return true;
        }
        return false;
    }

    public boolean connectCCH(String pIp, int pPort, String pPassword) {
        String TempString = null;
        int CharsReed = 0;
        char[] Buffer = new char[9999];
        try {
            this.CChannel = new Socket(pIp, pPort);
        }
        catch (IOException iOException) {
            this.Console.append(">> Connection couldn't be etablished\n");
            return false;
        }
        try {
            this.CIn = new BufferedReader(new InputStreamReader(this.CChannel.getInputStream()));
            this.COut = new BufferedWriter(new OutputStreamWriter(this.CChannel.getOutputStream()));
        }
        catch (IOException iOException) {
            try {
                this.CChannel.close();
            }
            catch (IOException iOException2) {
                this.Console.append(">> Connection couldn't be etablished\n");
                return false;
            }
            this.Console.append(">> Connection couldn't be etablished\n");
            return false;
        }
        this.Console.append(">> Connection etablished\n");
        this.Console.append(">> Logging in\n");
        this.readAll();
        if (pPassword != "") {
            this.writelnCCh(pPassword);
            if (this.TraceCChannel) {
                this.Console.append("*****\n");
            }
        } else {
            this.getPasswordQuery().setModal(true);
            this.getPasswordQuery().show();
        }
        try {
            while ((CharsReed = this.CIn.read(Buffer, 0, 9999)) == -1) {
            }
            TempString = new String(Buffer, 0, CharsReed);
            if (this.TraceCChannel) {
                this.Console.append(TempString);
            }
        }
        catch (IOException iOException) {
            System.err.println(">> IO exception occured while reading CChannel InputStream");
        }
        if (TempString.regionMatches(0, "ACCESS GRANTED", 0, 14)) {
            this.CCHConnected = true;
            return true;
        }
        return false;
    }

    public boolean connectDCH(String pIp, int pPort) {
        this.Console.append(">> Connecting to DChannel\n");
        if (this.TraceCChannel) {
            this.Console.append("DATACHANNEL\n");
        }
        this.writelnCCh("DATACHANNEL");
        this.readAll();
        try {
            this.DChannel = new Socket(pIp, pPort);
        }
        catch (IOException iOException) {
            this.Console.append(">> Connection couldn't be etablished\n");
            return false;
        }
        try {
            this.DIn = new BufferedReader(new InputStreamReader(this.DChannel.getInputStream()));
            this.DOut = new BufferedWriter(new OutputStreamWriter(this.DChannel.getOutputStream()));
        }
        catch (IOException iOException) {
            try {
                this.CChannel.close();
            }
            catch (IOException iOException2) {
                this.Console.append(">> Connection couldn't be etablished\n");
                return false;
            }
            this.Console.append(">> Connection couldn't be etablished\n");
            return false;
        }
        this.readAll();
        this.DCHConnected = true;
        return true;
    }

    private boolean connEtoM1(ActionEvent arg1) {
        boolean connEtoM1Result = false;
        try {
            connEtoM1Result = this.gotPassword();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM1Result;
    }

    private void connEtoM2(ActionEvent arg1) {
        try {
            this.getScancompleteDialog().dispose();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    public void deleteAnEvent(int pWhich) {
        Integer Convert = new Integer(0);
        try {
            this.writelnCCh("DELETEACTIVEEVENT");
            if (this.TraceCChannel) {
                this.Console.append("DELETEACTIVEEVENT\n");
            }
            this.readAll();
            this.writelnCCh(Integer.toString(pWhich));
            if (this.TraceCChannel) {
                this.Console.append(String.valueOf(Integer.toString(pWhich)) + "\n");
            }
            String TempString = this.CIn.readLine();
            if (this.TraceCChannel) {
                this.Console.append(String.valueOf(TempString) + "\n");
            }
            if (!TempString.regionMatches(0, "DELETED", 0, 2)) {
                this.Console.append(">> Event could not be deleted\n");
            } else {
                this.Console.append(">> Event successfully deleted\n");
            }
        }
        catch (IOException iOException) {
            this.Console.append(">> ERROR: While reading from socket\n");
        }
    }

    public void deleteEvents() {
        boolean loop = true;
        this.writelnCCh("RUNNINGEVENTS?");
        if (this.TraceCChannel) {
            this.Console.append("RUNNINGEVENTS?\n");
        }
        try {
            String TempString = this.CIn.readLine();
            if (this.TraceCChannel) {
                this.Console.append(String.valueOf(TempString) + "\n");
            }
            if (TempString.regionMatches(0, "OK", 0, 2)) {
                this.EventDeletion.show();
                this.EventDeletion.clearList();
                while (loop) {
                    TempString = this.CIn.readLine();
                    if (this.TraceCChannel) {
                        this.Console.append(String.valueOf(TempString) + "\n");
                    }
                    if (!TempString.regionMatches(0, "END", 0, 3)) {
                        this.EventDeletion.addItem(TempString);
                        continue;
                    }
                    loop = false;
                }
            } else {
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(TempString) + "\n");
                }
                this.Console.append(">> SERVER DISABLED EVENTS\n");
            }
        }
        catch (IOException iOException) {
            this.Console.append(">> ERROR: While reading from socket\n");
        }
    }

    public boolean disconnectCCH() {
        if (this.CCHConnected) {
            this.DoPoll = false;
            if (this.DCHConnected) {
                this.disconnectDCH();
            }
            this.writelnCCh("CIAO");
            this.readAll();
            try {
                this.CChannel.close();
            }
            catch (IOException iOException) {
                this.Console.append(">> Connection couldn't be closed\n");
                return false;
            }
            this.Console.append(">> CCh connection closed\n");
            this.CCHConnected = false;
            return true;
        }
        return true;
    }

    public boolean disconnectDCH() {
        try {
            this.DCHConnected = false;
            this.writelnCCh("DISCDCH");
            if (this.TraceCChannel) {
                this.Console.append("DISCDCH\n");
            }
            this.readAll();
            this.DChannel.close();
            this.Console.append(">> DCh connection closed\n");
        }
        catch (IOException iOException) {
            this.Console.append(">> Connection couldn't be closed\n");
            return false;
        }
        return false;
    }

    private Panel getContentsPane() {
        if (this.ivjContentsPane == null) {
            try {
                this.ivjContentsPane = new Panel();
                this.ivjContentsPane.setName("ContentsPane");
                this.ivjContentsPane.setLayout(null);
                this.getContentsPane().add((Component)this.getLabel1(), this.getLabel1().getName());
                this.getContentsPane().add((Component)this.getPasswordField(), this.getPasswordField().getName());
                this.getContentsPane().add((Component)this.getOkButton(), this.getOkButton().getName());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjContentsPane;
    }

    private Panel getContentsPane1() {
        if (this.ivjContentsPane1 == null) {
            try {
                this.ivjContentsPane1 = new Panel();
                this.ivjContentsPane1.setName("ContentsPane1");
                this.ivjContentsPane1.setLayout(null);
                this.getContentsPane1().add((Component)this.getOkButton2(), this.getOkButton2().getName());
                this.getContentsPane1().add((Component)this.getScanresultLabel1(), this.getScanresultLabel1().getName());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjContentsPane1;
    }

    private Label getLabel1() {
        if (this.ivjLabel1 == null) {
            try {
                this.ivjLabel1 = new Label();
                this.ivjLabel1.setName("Label1");
                this.ivjLabel1.setFont(new Font("dialog", 0, 12));
                this.ivjLabel1.setText("Enter password:");
                this.ivjLabel1.setBounds(14, 24, 102, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel1;
    }

    private Button getOkButton() {
        if (this.ivjOkButton == null) {
            try {
                this.ivjOkButton = new Button();
                this.ivjOkButton.setName("OkButton");
                this.ivjOkButton.setBounds(86, 56, 95, 23);
                this.ivjOkButton.setActionCommand("OkButton");
                this.ivjOkButton.setLabel("Ok");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjOkButton;
    }

    private Button getOkButton2() {
        if (this.ivjOkButton2 == null) {
            try {
                this.ivjOkButton2 = new Button();
                this.ivjOkButton2.setName("OkButton2");
                this.ivjOkButton2.setBounds(86, 51, 95, 23);
                this.ivjOkButton2.setActionCommand("OkButton");
                this.ivjOkButton2.setLabel("Ok");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjOkButton2;
    }

    private TextField getPasswordField() {
        if (this.ivjPasswordField == null) {
            try {
                this.ivjPasswordField = new TextField();
                this.ivjPasswordField.setName("PasswordField");
                this.ivjPasswordField.setEchoChar('*');
                ((Component)this.ivjPasswordField).setBackground(SystemColor.info);
                this.ivjPasswordField.setBounds(130, 24, 123, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPasswordField;
    }

    private Dialog getPasswordQuery() {
        if (this.ivjPasswordQuery == null) {
            try {
                this.ivjPasswordQuery = new Dialog(new Frame());
                this.ivjPasswordQuery.setName("PasswordQuery");
                this.ivjPasswordQuery.setTitle("!!! PASSWORD !!!");
                this.ivjPasswordQuery.setLayout(new BorderLayout());
                ((Component)this.ivjPasswordQuery).setBounds(142, 96, 267, 90);
                this.ivjPasswordQuery.setModal(true);
                this.ivjPasswordQuery.setResizable(false);
                this.getPasswordQuery().add((Component)this.getContentsPane(), "Center");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPasswordQuery;
    }

    private Dialog getScancompleteDialog() {
        if (this.ivjScancompleteDialog == null) {
            try {
                this.ivjScancompleteDialog = new Dialog(new Frame());
                this.ivjScancompleteDialog.setName("ScancompleteDialog");
                this.ivjScancompleteDialog.setLayout(new BorderLayout());
                ((Component)this.ivjScancompleteDialog).setBounds(142, 226, 267, 118);
                this.ivjScancompleteDialog.setTitle("!!! SCAN !!!");
                this.getScancompleteDialog().add((Component)this.getContentsPane1(), "Center");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjScancompleteDialog;
    }

    private Label getScanresultLabel1() {
        if (this.ivjScanresultLabel1 == null) {
            try {
                this.ivjScanresultLabel1 = new Label();
                this.ivjScanresultLabel1.setName("ScanresultLabel1");
                this.ivjScanresultLabel1.setFont(new Font("dialog", 0, 14));
                this.ivjScanresultLabel1.setText("Scan complete");
                this.ivjScanresultLabel1.setBounds(86, 14, 94, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjScanresultLabel1;
    }

    public boolean gotPassword() {
        ((Component)this.getPasswordQuery()).setVisible(false);
        this.writelnCCh(this.getPasswordField().getText());
        if (this.TraceCChannel) {
            this.Console.append("*****\n");
        }
        return false;
    }

    private void handleException(Throwable exception) {
    }

    private void initConnections() {
        this.getOkButton().addActionListener(this);
        this.getOkButton2().addActionListener(this);
    }

    public void initEventmount(String Ip) {
        boolean loop = true;
        this.writelnCCh("POSSIBLEEVENTS?");
        if (this.TraceCChannel) {
            this.Console.append("POSSIBLEEVENTS?\n");
        }
        try {
            String TempString = this.CIn.readLine();
            if (this.TraceCChannel) {
                this.Console.append(String.valueOf(TempString) + "\n");
            }
            if (TempString.regionMatches(0, "OK", 0, 2)) {
                this.Eventdialog.show();
                this.Eventdialog.clearList();
                this.Eventdialog.setDestination(Ip);
                while (loop) {
                    TempString = this.CIn.readLine();
                    if (this.TraceCChannel) {
                        this.Console.append(String.valueOf(TempString) + "\n");
                    }
                    if (!TempString.regionMatches(0, "END", 0, 3)) {
                        this.Eventdialog.addEvent(TempString);
                        continue;
                    }
                    loop = false;
                }
            } else {
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(TempString) + "\n");
                }
                this.Console.append(">> SERVER DISABLED EVENTS\n");
            }
        }
        catch (IOException iOException) {
            this.Console.append(">> ERROR: While reading from socket\n");
        }
    }

    private void initialize() {
        this.initConnections();
        this.ProtParser = new Protocol();
        this.Eventdialog = new EventDialog();
        this.Eventdialog.setParent(this);
        this.EventDeletion = new EventDel();
        this.EventDeletion.setParent(this);
    }

    public boolean leechDbase() {
        String TempString = null;
        char[] cfr_ignored_0 = new char[9999];
        Integer I = new Integer(0);
        Host th = new Host();
        boolean stillAvailable = true;
        while (stillAvailable) {
            this.writelnCCh("TRANSMITHOST");
            if (this.TraceCChannel) {
                this.Console.append("TRANSMITHOST\n");
            }
            try {
                if (this.readAll().regionMatches(0, "OK", 0, 2)) {
                    long J;
                    if (this.HLookup) {
                        th.Hostname = this.DIn.readLine();
                    } else {
                        th.Hostname = "(not scanned)";
                        this.DIn.readLine();
                    }
                    th.Ip = this.DIn.readLine();
                    this.DIn.readLine();
                    if (this.Reachable) {
                        th.Reachable = this.DIn.readLine().regionMatches(0, "0", 0, 1) ? "YES" : "NO";
                    } else {
                        th.Reachable = "(not scanned)";
                        this.DIn.readLine();
                    }
                    th.Probableos = this.DIn.readLine().regionMatches(0, "UNIX", 0, 4) ? "UNIX or SERVER BOX" : "WINDOWS BOX";
                    th.Serviceslist = new List();
                    long K = Integer.parseInt(this.DIn.readLine());
                    if (this.Portscan) {
                        J = 0L;
                        while (J < K) {
                            th.Serviceslist.addItem(this.ProtParser.buildString(Integer.parseInt(this.DIn.readLine())));
                            ++J;
                        }
                    } else {
                        th.Serviceslist.addItem("(not scanned)");
                        J = 0L;
                        while (J < K) {
                            this.DIn.readLine();
                            ++J;
                        }
                    }
                    th.Trustslist = new List();
                    K = Integer.parseInt(this.DIn.readLine());
                    if (this.Trust) {
                        J = 0L;
                        while (J < K) {
                            th.Trustslist.addItem(this.DIn.readLine());
                            ++J;
                        }
                    } else {
                        th.Trustslist.addItem("(not scanned)");
                        J = 0L;
                        while (J < K) {
                            this.DIn.readLine();
                            ++J;
                        }
                    }
                    th.Eventslist = new List();
                    K = Integer.parseInt(this.DIn.readLine());
                    J = 0L;
                    while (J < K) {
                        th.Eventslist.addItem(this.DIn.readLine());
                        ++J;
                    }
                    this.Root.mounthost(th);
                    if (!this.TraceCChannel) continue;
                    this.Console.append(TempString);
                    continue;
                }
                stillAvailable = false;
            }
            catch (IOException iOException) {}
        }
        this.QueueFull = false;
        this.Root.enableDownloadbutton(false);
        this.Console.append(">> Download complete\n");
        return true;
    }

    public void mountevent(String Destination, int Event2, String Hour, String Minute, String Month, String Day) {
        Integer Conv = new Integer(0);
        this.Console.append(">> Mounting event\n");
        this.writelnCCh("MOUNTEVENT");
        if (this.TraceCChannel) {
            this.Console.append("MOUNTEVENT\n");
        }
        try {
            String TempString = this.CIn.readLine();
            if (this.TraceCChannel) {
                this.Console.append(String.valueOf(TempString) + "\n");
            }
            if (TempString.regionMatches(0, "OK", 0, 2)) {
                this.readAll();
                this.writelnCCh(Destination);
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(Destination) + "\n");
                }
                this.readAll();
                this.writelnCCh(Integer.toString(Event2));
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(Integer.toString(Event2)) + "\n");
                }
                this.readAll();
                this.writelnCCh(Month);
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(Month) + "\n");
                }
                this.readAll();
                this.writelnCCh(Day);
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(Day) + "\n");
                }
                this.readAll();
                this.writelnCCh(Hour);
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(Hour) + "\n");
                }
                this.readAll();
                this.writelnCCh(Minute);
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(Minute) + "\n");
                }
                TempString = this.CIn.readLine();
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(TempString) + "\n");
                }
                if (TempString.regionMatches(0, "SUCCESS", 0, 7)) {
                    this.Console.append(">> Mount successfull\n");
                } else {
                    this.Console.append(">> Mount could not be completed successfully\n");
                }
            } else {
                this.Console.append(">> SERVER DISABLED EVENTS\n");
            }
        }
        catch (IOException iOException) {
            this.Console.append(">> ERROR: While reading from socket\n");
        }
    }

    public void poll() {
        String TempString = null;
        int CharsReed = 0;
        char[] Buffer = new char[9999];
        try {
            if (this.CIn != null && this.JobFinishedPoll) {
                this.writelnCCh("JOBFINISHED?");
                while ((CharsReed = this.CIn.read(Buffer, 0, 9999)) == -1) {
                }
                TempString = new String(Buffer, 0, CharsReed);
                if (TempString.regionMatches(0, "YES", 0, 3)) {
                    this.QueueFull = true;
                    this.Root.enableDownloadbutton(true);
                    this.JobFinishedPoll = false;
                    this.Root.DoScan = true;
                    this.Root.changeAbortButton();
                    this.getScancompleteDialog().setModal(true);
                    this.getScancompleteDialog().show();
                    while (this.getScancompleteDialog().isVisible()) {
                    }
                    if (this.AutoConnectDCh && !this.DCHConnected) {
                        this.Root.connectdch();
                    }
                    if (this.AutoDownload) {
                        this.Root.download();
                    }
                }
            }
        }
        catch (IOException iOException) {
            System.err.println("IO exception occured while reading CChannel InputStream");
        }
    }

    public String readAll() {
        String TempString = null;
        int CharsReed = 0;
        char[] Buffer = new char[9999];
        try {
            while ((CharsReed = this.CIn.read(Buffer, 0, 9999)) == -1) {
            }
            TempString = new String(Buffer, 0, CharsReed);
            if (this.TraceCChannel) {
                this.Console.append(TempString);
            }
        }
        catch (IOException iOException) {
            System.err.println("IO exception occured while reading CChannel InputStream");
        }
        return TempString;
    }

    public void run() {
        while (true) {
            try {
                Thread.sleep(1000L);
                if (!this.DoPoll) continue;
                this.poll();
                continue;
            }
            catch (InterruptedException interruptedException) {
                continue;
            }
            break;
        }
    }

    public void setAutoDownload(boolean pWhat) {
        this.AutoDownload = pWhat;
    }

    public void setParent(Application pApp) {
        this.Root = pApp;
    }

    public boolean startScan(Button pButton, String pStartIp, String pStopIp, boolean pHLookup, boolean pReachable, boolean pTrust, boolean pPortscan, long[] pList, int pPorts) {
        this.ExternButton = pButton;
        this.DoPoll = true;
        this.JobFinishedPoll = true;
        this.writelnCCh("SCAN");
        if (this.TraceCChannel) {
            this.Console.append("SCAN\n");
        }
        this.readAll();
        this.writelnCCh(pStartIp);
        if (this.TraceCChannel) {
            this.Console.append(String.valueOf(pStartIp) + "\n");
        }
        this.readAll();
        this.writelnCCh(pStopIp);
        if (this.TraceCChannel) {
            this.Console.append(String.valueOf(pStopIp) + "\n");
        }
        this.readAll();
        if (pHLookup) {
            this.HLookup = true;
            this.writelnCCh("YES");
            if (this.TraceCChannel) {
                this.Console.append("YES\n");
            }
        } else {
            this.HLookup = false;
            this.writelnCCh("NO");
            if (this.TraceCChannel) {
                this.Console.append("NO\n");
            }
        }
        this.readAll();
        if (pReachable) {
            this.Reachable = true;
            this.writelnCCh("YES");
            if (this.TraceCChannel) {
                this.Console.append("YES\n");
            }
        } else {
            this.Reachable = false;
            this.writelnCCh("NO");
            if (this.TraceCChannel) {
                this.Console.append("NO\n");
            }
        }
        this.readAll();
        if (pTrust) {
            this.Trust = true;
            this.writelnCCh("YES");
            if (this.TraceCChannel) {
                this.Console.append("YES\n");
            }
        } else {
            this.Trust = false;
            this.writelnCCh("NO");
            if (this.TraceCChannel) {
                this.Console.append("NO\n");
            }
        }
        this.readAll();
        if (pPortscan) {
            this.Portscan = true;
            this.writelnCCh("YES");
            if (this.TraceCChannel) {
                this.Console.append("YES\n");
            }
            int I = 0;
            while (I < pPorts) {
                this.readAll();
                this.writelnCCh(new Long(pList[I]).toString());
                if (this.TraceCChannel) {
                    this.Console.append(String.valueOf(new Long(pList[I]).toString()) + "\n");
                }
                ++I;
            }
            this.readAll();
            this.writelnCCh("END");
            if (this.TraceCChannel) {
                this.Console.append("END\n");
            }
        } else {
            this.Portscan = false;
            this.writelnCCh("NO");
            if (this.TraceCChannel) {
                this.Console.append("NO\n");
            }
        }
        this.readAll();
        this.DoPoll = true;
        this.writelnCCh("STARTSCAN");
        if (this.TraceCChannel) {
            this.Console.append("STARTSCAN\n");
        }
        this.readAll();
        return true;
    }

    public void tellConsole(TextArea pConsole) {
        this.Console = pConsole;
    }

    public boolean traceCChannel() {
        boolean bl = this.TraceCChannel = !this.TraceCChannel;
        if (this.TraceCChannel) {
            this.Console.append(">> Trace mode activated\n");
        } else {
            this.Console.append(">> Trace mode deactivated\n");
        }
        return false;
    }

    public boolean writeCCh(String pString) {
        try {
            this.COut.write(pString, 0, pString.length());
            this.COut.flush();
        }
        catch (IOException iOException) {
            return false;
        }
        return true;
    }

    public boolean writelnCCh(String pString) {
        try {
            this.COut.write(pString, 0, pString.length());
            this.COut.newLine();
            this.COut.flush();
        }
        catch (IOException iOException) {
            return false;
        }
        return true;
    }
}
