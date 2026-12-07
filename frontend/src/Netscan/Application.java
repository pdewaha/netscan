/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.ClientServerPreferences;
import Netscan.Host;
import Netscan.Hostinformationpanel;
import Netscan.MapPane;
import Netscan.NetIf;
import Netscan.Scanoptionpanel;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxMenuItem;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.List;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.Panel;
import java.awt.ScrollPane;
import java.awt.SystemColor;
import java.awt.TextArea;
import java.awt.TextComponent;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Constructor;

public class Application
extends Frame
implements ActionListener,
ItemListener,
WindowListener {
    private TextArea ivjConsoleTextArea = null;
    private Panel ivjControlPanel = null;
    private int Frameheight;
    private int Framewidth;
    private boolean Hostinformationvisible = false;
    private boolean Scanoptionvisible = false;
    private boolean Consolevisible = false;
    private boolean RightSidevisible = false;
    private Checkbox ivjShowConsoleCheckBox = null;
    private Checkbox ivjShowHostinfoCheckBox = null;
    private Hostinformationpanel ivjHostinformationpanel = null;
    private Button ivjZoomInButton = null;
    private Button ivjZoomOutButton = null;
    private Menu ivjMenuFile = null;
    private MenuBar ivjApplicationFrameMenuBar = null;
    private MenuItem ivjMenuItemClientServer = null;
    private MenuItem ivjMenuItemQuit = null;
    private Menu ivjMenuPreferences = null;
    private ClientServerPreferences ivjClientServerPreferences = null;
    private Button ivjConnectButton = null;
    private NetIf ivjNetInterface = null;
    private boolean Connectit = true;
    private Checkbox ivjShowScanOptionCheckBox = null;
    private Scanoptionpanel ivjScanoptionpanel = null;
    private CheckboxMenuItem ivjTraceCChannel = null;
    private MapPane ivjMapPane = null;
    private Button ivjStartscanButton = null;
    private boolean AbortScan = true;
    public boolean DoScan = true;
    private boolean AutoLeechDBase = false;
    private Button ivjClearMapButton = null;
    private Button ivjClearConsoleButton = null;
    private Button ivjConnectDCHButton = null;
    private Button ivjDownloadButton = null;
    private Button ivjDeleteEventButton = null;
    private CheckboxMenuItem ivjAutoconnectDchBox = null;
    private CheckboxMenuItem ivjAutodownloadBox = null;
    private Checkbox ivjHostWrapBox = null;
    private MenuItem ivjOpenItem = null;
    private MenuItem ivjSaveItem = null;
    private Button ivjCancelButton = null;
    private Button ivjCancelButton1 = null;
    private Panel ivjContentsPane = null;
    private Panel ivjContentsPane1 = null;
    private TextField ivjFilename = null;
    private TextField ivjFilename1 = null;
    private Button ivjLoadButton = null;
    private Dialog ivjLoadDialog = null;
    private Button ivjSaveButton = null;
    private Dialog ivjSaveDialog = null;
    static Class class$java$awt$Window;

    public Application() {
        this.initialize();
    }

    public Application(String title) {
        super(title);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.getZoomInButton()) {
            this.connEtoM3(e);
        }
        if (e.getSource() == this.getZoomOutButton()) {
            this.connEtoM4(e);
        }
        if (e.getSource() == this.getMenuItemClientServer()) {
            this.connEtoM6(e);
        }
        if (e.getSource() == this.getConnectButton()) {
            this.connEtoM7(e);
        }
        if (e.getSource() == this.getStartscanButton()) {
            this.connEtoM10(e);
        }
        if (e.getSource() == this.getClearMapButton()) {
            this.connEtoM14(e);
        }
        if (e.getSource() == this.getClearConsoleButton()) {
            this.connEtoM15(e);
        }
        if (e.getSource() == this.getMenuItemQuit()) {
            this.connEtoM16(e);
        }
        if (e.getSource() == this.getConnectDCHButton()) {
            this.connEtoM18(e);
        }
        if (e.getSource() == this.getDownloadButton()) {
            this.connEtoM19(e);
        }
        if (e.getSource() == this.getDeleteEventButton()) {
            this.connEtoM20(e);
        }
        if (e.getSource() == this.getLoadButton()) {
            this.connEtoM13(e);
        }
        if (e.getSource() == this.getSaveButton()) {
            this.connEtoM21(e);
        }
        if (e.getSource() == this.getCancelButton()) {
            this.connEtoM22(e);
        }
        if (e.getSource() == this.getCancelButton1()) {
            this.connEtoM23(e);
        }
        if (e.getSource() == this.getOpenItem()) {
            this.connEtoM24(e);
        }
        if (e.getSource() == this.getSaveItem()) {
            this.connEtoM25(e);
        }
    }

    public void addhostinfolocalevent(String pdesc) {
        this.getHostinformation().addlocalevent(pdesc);
    }

    public void autoConnectDCh() {
        this.getNetInterface().AutoConnectDCh = !this.getNetInterface().AutoConnectDCh;
    }

    public void autoLeechDBase() {
        this.AutoLeechDBase = this.getAutodownloadBox().getState();
        this.getNetInterface().setAutoDownload(this.AutoLeechDBase);
        if (this.AutoLeechDBase && !this.getAutoconnectDchBox().getState()) {
            this.getAutoconnectDchBox().setState(true);
            this.autoConnectDCh();
        }
    }

    void changeAbortButton() {
        this.getStartscanButton().setLabel("Start scan");
    }

    public void clearConsole() {
        this.getConsole().setText(">> Console..\n");
    }

    public void clearMap() {
        this.getMapPane().clearMap();
    }

    public void connect() {
        if (this.Connectit) {
            this.getConsole().append(">> Connecting to " + this.getClientServerPreferences().getIP() + " on port " + this.getClientServerPreferences().getCCHPort() + "\n");
            if (this.getNetInterface().connectCCH(this.getClientServerPreferences().getIP(), this.getClientServerPreferences().getCCHPort(), this.getClientServerPreferences().getPassword().getText())) {
                this.Connectit = false;
                this.getConnectButton().setLabel("Disconnect");
                this.getHostinformationpanel().setEnabledformount(true);
                this.getDeleteEventButton().setEnabled(true);
                this.getStartscanButton().setEnabled(true);
                if (this.getNetInterface().checkIfActiveJob()) {
                    this.getStartscanButton().setLabel("Abort scan");
                    this.DoScan = false;
                }
                this.getConnectDCHButton().setEnabled(true);
            }
        } else {
            this.getNetInterface().disconnectCCH();
            this.getDeleteEventButton().setEnabled(false);
            this.getConnectButton().setLabel("Connect");
            this.getHostinformationpanel().setEnabledformount(false);
            this.getStartscanButton().setEnabled(false);
            this.Connectit = true;
            this.getStartscanButton().setLabel("Start scan");
            this.DoScan = true;
            this.getConnectDCHButton().setEnabled(false);
            this.getDownloadButton().setEnabled(false);
        }
    }

    public void connectdch() {
        if (!this.getNetInterface().DCHConnected) {
            if (this.getNetInterface().connectDCH(this.getClientServerPreferences().getIP(), this.getClientServerPreferences().getDCHPort())) {
                this.getConsole().append(">> DCh connected successfully\n");
            } else {
                this.getConsole().append(">> DCh couldn't be connected\n");
            }
            this.getConnectDCHButton().setLabel("Disconnect DCH");
            if (this.getNetInterface().QueueFull) {
                this.getDownloadButton().setEnabled(true);
            }
        } else {
            this.getNetInterface().disconnectDCH();
            this.getConnectDCHButton().setLabel("Connect DCH");
            this.getDownloadButton().setEnabled(false);
        }
    }

    private boolean connEtoM1(ItemEvent arg1) {
        boolean connEtoM1Result = false;
        try {
            connEtoM1Result = this.showhostinformation();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM1Result;
    }

    private boolean connEtoM10(ActionEvent arg1) {
        boolean connEtoM10Result = false;
        try {
            connEtoM10Result = this.startScan();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM10Result;
    }

    private void connEtoM11(ItemEvent arg1) {
        try {
            this.autoConnectDCh();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM12(ItemEvent arg1) {
        try {
            this.hostwrap();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM13(ActionEvent arg1) {
        try {
            this.loadDatabase(this.getFilename().getText());
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM14(ActionEvent arg1) {
        try {
            this.clearMap();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM15(ActionEvent arg1) {
        try {
            this.clearConsole();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM16(ActionEvent arg1) {
        try {
            this.exit();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM17(WindowEvent arg1) {
        try {
            this.exit();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM18(ActionEvent arg1) {
        try {
            this.connectdch();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM19(ActionEvent arg1) {
        try {
            this.download();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private boolean connEtoM2(ItemEvent arg1) {
        boolean connEtoM2Result = false;
        try {
            connEtoM2Result = this.showconsole();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM2Result;
    }

    private void connEtoM20(ActionEvent arg1) {
        try {
            this.deleteEvents();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM21(ActionEvent arg1) {
        try {
            this.saveDatabase(this.getFilename1().getText());
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM22(ActionEvent arg1) {
        try {
            this.getLoadDialog().dispose();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM23(ActionEvent arg1) {
        try {
            this.getSaveDialog().dispose();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM24(ActionEvent arg1) {
        try {
            this.getLoadDialog().show();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM25(ActionEvent arg1) {
        try {
            this.getSaveDialog().show();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM3(ActionEvent arg1) {
        try {
            this.incrementmapscale();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM4(ActionEvent arg1) {
        try {
            this.decrementmapscale();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM5(ItemEvent arg1) {
        try {
            this.autoLeechDBase();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM6(ActionEvent arg1) {
        try {
            this.getClientServerPreferences().show();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM7(ActionEvent arg1) {
        try {
            this.connect();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private boolean connEtoM8(ItemEvent arg1) {
        boolean connEtoM8Result = false;
        try {
            connEtoM8Result = this.showscanoption();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        return connEtoM8Result;
    }

    private void connEtoM9(ItemEvent arg1) {
        try {
            this.enableTrace();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    public void csReturn() {
    }

    public void decrementmapscale() {
        this.getMapPane().setmapscalefactor((float)((double)this.getMapPane().getmapscalefactor() - 0.1));
    }

    public void deleteEvents() {
        this.getNetInterface().deleteEvents();
    }

    public void download() {
        if (this.getNetInterface().DCHConnected) {
            this.getNetInterface().leechDbase();
        }
    }

    public void enableDownloadbutton() {
        this.getDownloadButton().setEnabled(true);
    }

    public void enableDownloadbutton(boolean pWhat) {
        this.getDownloadButton().setEnabled(pWhat);
    }

    public void enableTrace() {
        this.getNetInterface().traceCChannel();
    }

    public void exit() {
        this.getNetInterface().disconnectCCH();
        this.getNetInterface().stop();
        this.dispose();
    }

    private MenuBar getApplicationFrameMenuBar() {
        if (this.ivjApplicationFrameMenuBar == null) {
            try {
                this.ivjApplicationFrameMenuBar = new MenuBar();
                this.ivjApplicationFrameMenuBar.add(this.getMenuFile());
                this.ivjApplicationFrameMenuBar.add(this.getMenuPreferences());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjApplicationFrameMenuBar;
    }

    private CheckboxMenuItem getAutoconnectDchBox() {
        if (this.ivjAutoconnectDchBox == null) {
            try {
                this.ivjAutoconnectDchBox = new CheckboxMenuItem();
                this.ivjAutoconnectDchBox.setActionCommand("AutoconnectDch");
                this.ivjAutoconnectDchBox.setLabel("Autoconnnect DCh");
                this.ivjAutoconnectDchBox.setState(true);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjAutoconnectDchBox;
    }

    private CheckboxMenuItem getAutodownloadBox() {
        if (this.ivjAutodownloadBox == null) {
            try {
                this.ivjAutodownloadBox = new CheckboxMenuItem();
                this.ivjAutodownloadBox.setActionCommand("Autodownload");
                this.ivjAutodownloadBox.setLabel("Autodownload");
                this.ivjAutodownloadBox.setState(true);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjAutodownloadBox;
    }

    private Button getCancelButton() {
        if (this.ivjCancelButton == null) {
            try {
                this.ivjCancelButton = new Button();
                this.ivjCancelButton.setName("CancelButton");
                this.ivjCancelButton.setBounds(92, 31, 56, 23);
                this.ivjCancelButton.setActionCommand("Cancel");
                this.ivjCancelButton.setLabel("Cancel");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjCancelButton;
    }

    private Button getCancelButton1() {
        if (this.ivjCancelButton1 == null) {
            try {
                this.ivjCancelButton1 = new Button();
                this.ivjCancelButton1.setName("CancelButton1");
                this.ivjCancelButton1.setBounds(92, 31, 56, 23);
                this.ivjCancelButton1.setActionCommand("Cancel");
                this.ivjCancelButton1.setLabel("Cancel");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjCancelButton1;
    }

    private Button getClearConsoleButton() {
        if (this.ivjClearConsoleButton == null) {
            try {
                this.ivjClearConsoleButton = new Button();
                this.ivjClearConsoleButton.setName("ClearConsoleButton");
                this.ivjClearConsoleButton.setBounds(107, 4, 99, 23);
                this.ivjClearConsoleButton.setActionCommand("ClearConsoleButton");
                this.ivjClearConsoleButton.setLabel("Clear console");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjClearConsoleButton;
    }

    private Button getClearMapButton() {
        if (this.ivjClearMapButton == null) {
            try {
                this.ivjClearMapButton = new Button();
                this.ivjClearMapButton.setName("ClearMapButton");
                this.ivjClearMapButton.setBounds(107, 30, 99, 23);
                this.ivjClearMapButton.setActionCommand("ClearMapButton");
                this.ivjClearMapButton.setLabel("Clear map");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjClearMapButton;
    }

    private ClientServerPreferences getClientServerPreferences() {
        if (this.ivjClientServerPreferences == null) {
            try {
                this.ivjClientServerPreferences = new ClientServerPreferences();
                this.ivjClientServerPreferences.setName("ClientServerPreferences");
                ((Component)this.ivjClientServerPreferences).setVisible(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjClientServerPreferences;
    }

    private Button getConnectButton() {
        if (this.ivjConnectButton == null) {
            try {
                this.ivjConnectButton = new Button();
                this.ivjConnectButton.setName("ConnectButton");
                this.ivjConnectButton.setBounds(3, 4, 99, 23);
                this.ivjConnectButton.setLabel("Connect CCh");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjConnectButton;
    }

    private Button getConnectDCHButton() {
        if (this.ivjConnectDCHButton == null) {
            try {
                this.ivjConnectDCHButton = new Button();
                this.ivjConnectDCHButton.setName("ConnectDCHButton");
                this.ivjConnectDCHButton.setBounds(3, 30, 99, 23);
                this.ivjConnectDCHButton.setEnabled(false);
                this.ivjConnectDCHButton.setLabel("Connect DCh");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjConnectDCHButton;
    }

    public TextArea getConsole() {
        return this.getConsoleTextArea();
    }

    private TextArea getConsoleTextArea() {
        if (this.ivjConsoleTextArea == null) {
            try {
                this.ivjConsoleTextArea = new TextArea();
                this.ivjConsoleTextArea.setName("ConsoleTextArea");
                this.ivjConsoleTextArea.setText(">> Console..\n");
                ((Component)this.ivjConsoleTextArea).setBackground(SystemColor.info);
                this.ivjConsoleTextArea.setEditable(false);
                this.ivjConsoleTextArea.setBounds(5, 643, 762, 90);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjConsoleTextArea;
    }

    private Panel getContentsPane() {
        if (this.ivjContentsPane == null) {
            try {
                this.ivjContentsPane = new Panel();
                this.ivjContentsPane.setName("ContentsPane");
                this.ivjContentsPane.setLayout(null);
                this.getContentsPane().add((Component)this.getLoadButton(), this.getLoadButton().getName());
                this.getContentsPane().add((Component)this.getCancelButton(), this.getCancelButton().getName());
                this.getContentsPane().add((Component)this.getFilename(), this.getFilename().getName());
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
                this.getContentsPane1().add((Component)this.getSaveButton(), this.getSaveButton().getName());
                this.getContentsPane1().add((Component)this.getCancelButton1(), this.getCancelButton1().getName());
                this.getContentsPane1().add((Component)this.getFilename1(), this.getFilename1().getName());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjContentsPane1;
    }

    private Panel getControlPanel() {
        if (this.ivjControlPanel == null) {
            try {
                this.ivjControlPanel = new Panel();
                this.ivjControlPanel.setName("ControlPanel");
                this.ivjControlPanel.setLayout(null);
                this.ivjControlPanel.setBackground(Color.lightGray);
                this.ivjControlPanel.setBounds(6, 50, 762, 55);
                this.getControlPanel().add((Component)this.getShowHostinfoCheckBox(), this.getShowHostinfoCheckBox().getName());
                this.getControlPanel().add((Component)this.getShowConsoleCheckBox(), this.getShowConsoleCheckBox().getName());
                this.getControlPanel().add((Component)this.getZoomInButton(), this.getZoomInButton().getName());
                this.getControlPanel().add((Component)this.getZoomOutButton(), this.getZoomOutButton().getName());
                this.getControlPanel().add((Component)this.getConnectButton(), this.getConnectButton().getName());
                this.getControlPanel().add((Component)this.getShowScanOptionCheckBox(), this.getShowScanOptionCheckBox().getName());
                this.getControlPanel().add((Component)this.getStartscanButton(), this.getStartscanButton().getName());
                this.getControlPanel().add((Component)this.getClearMapButton(), this.getClearMapButton().getName());
                this.getControlPanel().add((Component)this.getDownloadButton(), this.getDownloadButton().getName());
                this.getControlPanel().add((Component)this.getConnectDCHButton(), this.getConnectDCHButton().getName());
                this.getControlPanel().add((Component)this.getClearConsoleButton(), this.getClearConsoleButton().getName());
                this.getControlPanel().add((Component)this.getDeleteEventButton(), this.getDeleteEventButton().getName());
                this.getControlPanel().add((Component)this.getHostWrapBox(), this.getHostWrapBox().getName());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjControlPanel;
    }

    private Button getDeleteEventButton() {
        if (this.ivjDeleteEventButton == null) {
            try {
                this.ivjDeleteEventButton = new Button();
                this.ivjDeleteEventButton.setName("DeleteEventButton");
                this.ivjDeleteEventButton.setBounds(318, 4, 99, 23);
                this.ivjDeleteEventButton.setEnabled(false);
                this.ivjDeleteEventButton.setActionCommand("DeleteEvent");
                this.ivjDeleteEventButton.setLabel("Delete events");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjDeleteEventButton;
    }

    private Button getDownloadButton() {
        if (this.ivjDownloadButton == null) {
            try {
                this.ivjDownloadButton = new Button();
                this.ivjDownloadButton.setName("DownloadButton");
                this.ivjDownloadButton.setBounds(211, 30, 99, 23);
                this.ivjDownloadButton.setEnabled(false);
                this.ivjDownloadButton.setLabel("Download");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjDownloadButton;
    }

    private TextField getFilename() {
        if (this.ivjFilename == null) {
            try {
                this.ivjFilename = new TextField();
                this.ivjFilename.setName("Filename");
                ((TextComponent)this.ivjFilename).setText("example.db");
                ((Component)this.ivjFilename).setBackground(SystemColor.info);
                this.ivjFilename.setBounds(166, 31, 164, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjFilename;
    }

    private TextField getFilename1() {
        if (this.ivjFilename1 == null) {
            try {
                this.ivjFilename1 = new TextField();
                this.ivjFilename1.setName("Filename1");
                ((TextComponent)this.ivjFilename1).setText("example.db");
                ((Component)this.ivjFilename1).setBackground(SystemColor.info);
                this.ivjFilename1.setBounds(166, 31, 164, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjFilename1;
    }

    public Hostinformationpanel getHostinformation() {
        return this.getHostinformationpanel();
    }

    private Hostinformationpanel getHostinformationpanel() {
        if (this.ivjHostinformationpanel == null) {
            try {
                this.ivjHostinformationpanel = new Hostinformationpanel();
                this.ivjHostinformationpanel.setName("Hostinformationpanel");
                this.ivjHostinformationpanel.setLocation(776, 85);
                this.ivjHostinformationpanel.setVisible(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjHostinformationpanel;
    }

    private Checkbox getHostWrapBox() {
        if (this.ivjHostWrapBox == null) {
            try {
                this.ivjHostWrapBox = new Checkbox();
                this.ivjHostWrapBox.setName("HostWrapBox");
                this.ivjHostWrapBox.setBounds(567, 30, 94, 23);
                this.ivjHostWrapBox.setLabel("Host wrap");
                this.ivjHostWrapBox.setState(true);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjHostWrapBox;
    }

    private Button getLoadButton() {
        if (this.ivjLoadButton == null) {
            try {
                this.ivjLoadButton = new Button();
                this.ivjLoadButton.setName("LoadButton");
                this.ivjLoadButton.setBounds(18, 31, 56, 23);
                this.ivjLoadButton.setActionCommand("Load");
                this.ivjLoadButton.setLabel("Load");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLoadButton;
    }

    private Dialog getLoadDialog() {
        if (this.ivjLoadDialog == null) {
            try {
                this.ivjLoadDialog = new Dialog(this);
                this.ivjLoadDialog.setName("LoadDialog");
                this.ivjLoadDialog.setResizable(false);
                this.ivjLoadDialog.setLayout(new BorderLayout());
                ((Component)this.ivjLoadDialog).setBounds(230, 209, 349, 78);
                this.ivjLoadDialog.setModal(true);
                this.ivjLoadDialog.setTitle("Load database");
                this.getLoadDialog().add((Component)this.getContentsPane(), "Center");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLoadDialog;
    }

    public ScrollPane getMap() {
        return this.getMapPane();
    }

    private MapPane getMapPane() {
        if (this.ivjMapPane == null) {
            try {
                this.ivjMapPane = new MapPane();
                this.ivjMapPane.setName("MapPane");
                this.ivjMapPane.setBackground(Color.lightGray);
                this.ivjMapPane.setBounds(5, 110, 762, 523);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMapPane;
    }

    private Menu getMenuFile() {
        if (this.ivjMenuFile == null) {
            try {
                this.ivjMenuFile = new Menu();
                this.ivjMenuFile.setActionCommand("MenuFile");
                this.ivjMenuFile.setLabel("File");
                this.ivjMenuFile.add(this.getOpenItem());
                this.ivjMenuFile.add(this.getSaveItem());
                this.ivjMenuFile.add(this.getMenuItemQuit());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMenuFile;
    }

    private MenuItem getMenuItemClientServer() {
        if (this.ivjMenuItemClientServer == null) {
            try {
                this.ivjMenuItemClientServer = new MenuItem();
                this.ivjMenuItemClientServer.setActionCommand("MenuItemClientServer");
                this.ivjMenuItemClientServer.setLabel("Client Server preferences");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMenuItemClientServer;
    }

    private MenuItem getMenuItemQuit() {
        if (this.ivjMenuItemQuit == null) {
            try {
                this.ivjMenuItemQuit = new MenuItem();
                this.ivjMenuItemQuit.setActionCommand("MenuItemQuit");
                this.ivjMenuItemQuit.setLabel("Exit ");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMenuItemQuit;
    }

    private Menu getMenuPreferences() {
        if (this.ivjMenuPreferences == null) {
            try {
                this.ivjMenuPreferences = new Menu();
                this.ivjMenuPreferences.setActionCommand("MenuPreferences");
                this.ivjMenuPreferences.setLabel("Preferences");
                this.ivjMenuPreferences.add(this.getTraceCChannel());
                this.ivjMenuPreferences.add(this.getAutoconnectDchBox());
                this.ivjMenuPreferences.add(this.getAutodownloadBox());
                this.ivjMenuPreferences.add(this.getMenuItemClientServer());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMenuPreferences;
    }

    private NetIf getNetInterface() {
        if (this.ivjNetInterface == null) {
            try {
                this.ivjNetInterface = new NetIf();
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjNetInterface;
    }

    private MenuItem getOpenItem() {
        if (this.ivjOpenItem == null) {
            try {
                this.ivjOpenItem = new MenuItem();
                this.ivjOpenItem.setActionCommand("Open");
                this.ivjOpenItem.setLabel("Open");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjOpenItem;
    }

    private Button getSaveButton() {
        if (this.ivjSaveButton == null) {
            try {
                this.ivjSaveButton = new Button();
                this.ivjSaveButton.setName("SaveButton");
                this.ivjSaveButton.setBounds(18, 31, 56, 23);
                this.ivjSaveButton.setActionCommand("Save");
                this.ivjSaveButton.setLabel("Save");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjSaveButton;
    }

    private Dialog getSaveDialog() {
        if (this.ivjSaveDialog == null) {
            try {
                this.ivjSaveDialog = new Dialog(this);
                this.ivjSaveDialog.setName("SaveDialog");
                this.ivjSaveDialog.setResizable(false);
                this.ivjSaveDialog.setLayout(new BorderLayout());
                ((Component)this.ivjSaveDialog).setBounds(231, 330, 349, 78);
                this.ivjSaveDialog.setModal(true);
                this.ivjSaveDialog.setTitle("Save database");
                this.getSaveDialog().add((Component)this.getContentsPane1(), "Center");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjSaveDialog;
    }

    private MenuItem getSaveItem() {
        if (this.ivjSaveItem == null) {
            try {
                this.ivjSaveItem = new MenuItem();
                this.ivjSaveItem.setActionCommand("Svae");
                this.ivjSaveItem.setLabel("Save");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjSaveItem;
    }

    private Scanoptionpanel getScanoptionpanel() {
        if (this.ivjScanoptionpanel == null) {
            try {
                this.ivjScanoptionpanel = new Scanoptionpanel();
                this.ivjScanoptionpanel.setName("Scanoptionpanel");
                this.ivjScanoptionpanel.setLocation(776, 85);
                this.ivjScanoptionpanel.setVisible(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjScanoptionpanel;
    }

    private Checkbox getShowConsoleCheckBox() {
        if (this.ivjShowConsoleCheckBox == null) {
            try {
                this.ivjShowConsoleCheckBox = new Checkbox();
                this.ivjShowConsoleCheckBox.setName("ShowConsoleCheckBox");
                this.ivjShowConsoleCheckBox.setBounds(567, 6, 90, 22);
                this.ivjShowConsoleCheckBox.setLabel("Console");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjShowConsoleCheckBox;
    }

    private Checkbox getShowHostinfoCheckBox() {
        if (this.ivjShowHostinfoCheckBox == null) {
            try {
                this.ivjShowHostinfoCheckBox = new Checkbox();
                this.ivjShowHostinfoCheckBox.setName("ShowHostinfoCheckBox");
                this.ivjShowHostinfoCheckBox.setBounds(433, 30, 120, 23);
                this.ivjShowHostinfoCheckBox.setLabel("Hostinformation");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjShowHostinfoCheckBox;
    }

    private Checkbox getShowScanOptionCheckBox() {
        if (this.ivjShowScanOptionCheckBox == null) {
            try {
                this.ivjShowScanOptionCheckBox = new Checkbox();
                this.ivjShowScanOptionCheckBox.setName("ShowScanOptionCheckBox");
                this.ivjShowScanOptionCheckBox.setBounds(433, 4, 116, 23);
                this.ivjShowScanOptionCheckBox.setLabel("Scanoptions");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjShowScanOptionCheckBox;
    }

    private Button getStartscanButton() {
        if (this.ivjStartscanButton == null) {
            try {
                this.ivjStartscanButton = new Button();
                this.ivjStartscanButton.setName("StartscanButton");
                this.ivjStartscanButton.setBounds(211, 4, 99, 23);
                this.ivjStartscanButton.setVisible(true);
                this.ivjStartscanButton.setActionCommand("Startscan");
                this.ivjStartscanButton.setLabel("Start scan");
                this.ivjStartscanButton.setEnabled(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjStartscanButton;
    }

    private CheckboxMenuItem getTraceCChannel() {
        if (this.ivjTraceCChannel == null) {
            try {
                this.ivjTraceCChannel = new CheckboxMenuItem();
                this.ivjTraceCChannel.setLabel("Trace CCH in console");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjTraceCChannel;
    }

    private Button getZoomInButton() {
        if (this.ivjZoomInButton == null) {
            try {
                this.ivjZoomInButton = new Button();
                this.ivjZoomInButton.setName("ZoomInButton");
                this.ivjZoomInButton.setBounds(696, 4, 60, 23);
                this.ivjZoomInButton.setLabel("Zoom in");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjZoomInButton;
    }

    private Button getZoomOutButton() {
        if (this.ivjZoomOutButton == null) {
            try {
                this.ivjZoomOutButton = new Button();
                this.ivjZoomOutButton.setName("ZoomOutButton");
                this.ivjZoomOutButton.setBounds(696, 27, 60, 23);
                this.ivjZoomOutButton.setLabel("Zoom out");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjZoomOutButton;
    }

    private void handleException(Throwable exception) {
    }

    public void hostwrap() {
        this.getMapPane().hostwrap(this.getHostWrapBox().getState());
    }

    public void incrementmapscale() {
        this.getMapPane().setmapscalefactor((float)((double)this.getMapPane().getmapscalefactor() + 0.1));
    }

    private void initConnections() {
        this.getShowHostinfoCheckBox().addItemListener(this);
        this.getShowConsoleCheckBox().addItemListener(this);
        this.getZoomInButton().addActionListener(this);
        this.getZoomOutButton().addActionListener(this);
        this.getMenuItemClientServer().addActionListener(this);
        this.getConnectButton().addActionListener(this);
        this.getShowScanOptionCheckBox().addItemListener(this);
        this.getTraceCChannel().addItemListener(this);
        this.getStartscanButton().addActionListener(this);
        this.getClearMapButton().addActionListener(this);
        this.getClearConsoleButton().addActionListener(this);
        this.getMenuItemQuit().addActionListener(this);
        this.addWindowListener(this);
        this.getConnectDCHButton().addActionListener(this);
        this.getDownloadButton().addActionListener(this);
        this.getDeleteEventButton().addActionListener(this);
        this.getAutodownloadBox().addItemListener(this);
        this.getAutoconnectDchBox().addItemListener(this);
        this.getHostWrapBox().addItemListener(this);
        this.getLoadButton().addActionListener(this);
        this.getSaveButton().addActionListener(this);
        this.getCancelButton().addActionListener(this);
        this.getCancelButton1().addActionListener(this);
        this.getOpenItem().addActionListener(this);
        this.getSaveItem().addActionListener(this);
    }

    private void initialize() {
        this.setName("ApplicationFrame");
        this.setTitle("Netscan");
        this.setLayout(null);
        this.addNotify();
        ((Component)this).setBackground(Color.lightGray);
        this.setForeground(SystemColor.textHighlight);
        this.setMenuBar(this.getApplicationFrameMenuBar());
        ((Component)this).setFont(new Font("dialog", 2, 12));
        ((Component)this).setSize(1024, 740);
        this.setResizable(false);
        this.add((Component)this.getConsoleTextArea(), this.getConsoleTextArea().getName());
        this.add((Component)this.getControlPanel(), this.getControlPanel().getName());
        this.add((Component)this.getHostinformationpanel(), this.getHostinformationpanel().getName());
        this.add((Component)this.getScanoptionpanel(), this.getScanoptionpanel().getName());
        this.add((Component)this.getMapPane(), this.getMapPane().getName());
        this.initConnections();
        this.Frameheight = this.getBounds().height;
        this.Framewidth = this.getBounds().width;
        ((Component)this).setSize(this.getMapPane().getBounds().width + this.getMapPane().getBounds().x + 5, this.getMapPane().getBounds().height + this.getMapPane().getBounds().y + 5);
        this.getNetInterface().setParent(this);
        this.getNetInterface().Settings = this.getClientServerPreferences();
        this.getNetInterface().tellConsole(this.getConsole());
        this.getNetInterface().start();
        this.AutoLeechDBase = this.getAutodownloadBox().getState();
        this.getNetInterface().setAutoDownload(this.AutoLeechDBase);
        this.getMapPane().hostwrap(this.getHostWrapBox().getState());
        this.getHostinformationpanel().setNetpeer(this.getNetInterface());
    }

    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == this.getShowHostinfoCheckBox()) {
            this.connEtoM1(e);
        }
        if (e.getSource() == this.getShowConsoleCheckBox()) {
            this.connEtoM2(e);
        }
        if (e.getSource() == this.getShowScanOptionCheckBox()) {
            this.connEtoM8(e);
        }
        if (e.getSource() == this.getTraceCChannel()) {
            this.connEtoM9(e);
        }
        if (e.getSource() == this.getAutodownloadBox()) {
            this.connEtoM5(e);
        }
        if (e.getSource() == this.getAutoconnectDchBox()) {
            this.connEtoM11(e);
        }
        if (e.getSource() == this.getHostWrapBox()) {
            this.connEtoM12(e);
        }
    }

    public void loadDatabase(String pFilename) {
        Integer Convert = new Integer(0);
        BufferedReader Database = null;
        FileReader FileInStream = null;
        this.getLoadDialog().dispose();
        Host hp = new Host();
        this.getConsole().append(">> Reading " + pFilename + " in\n");
        if (pFilename != null) {
            try {
                FileInStream = new FileReader(pFilename);
            }
            catch (IOException iOException) {
                System.err.println("IO exception error while opening ClientServer file (reading) " + pFilename);
                return;
            }
            Database = new BufferedReader(FileInStream);
            try {
                while (Database.ready()) {
                    int I;
                    hp.Serviceslist = new List();
                    hp.Trustslist = new List();
                    hp.Eventslist = new List();
                    hp.Hostname = Database.readLine();
                    hp.Ip = Database.readLine();
                    Database.readLine();
                    hp.Reachable = Database.readLine();
                    hp.Probableos = Database.readLine();
                    hp.Serviceslist.removeAll();
                    String temp = Database.readLine();
                    if (Integer.parseInt(temp) > 0) {
                        I = 0;
                        while (I < Integer.parseInt(temp)) {
                            hp.Serviceslist.add(Database.readLine());
                            ++I;
                        }
                    }
                    hp.Trustslist.removeAll();
                    temp = Database.readLine();
                    if (Integer.parseInt(temp) > 0) {
                        I = 0;
                        while (I < Integer.parseInt(temp)) {
                            hp.Trustslist.add(Database.readLine());
                            ++I;
                        }
                    }
                    hp.Eventslist.removeAll();
                    temp = Database.readLine();
                    if (Integer.parseInt(temp) > 0) {
                        I = 0;
                        while (I < Integer.parseInt(temp)) {
                            hp.Eventslist.add(Database.readLine());
                            ++I;
                        }
                    }
                    this.getMapPane().mounthost(this, hp);
                }
                this.getConsole().append(">> Database loaded\n");
            }
            catch (IOException iOException) {
                System.err.println("IO exception error while reading configuration file " + pFilename);
            }
        }
    }

    public static void main(String[] args) {
        try {
            Application aApplication = new Application();
            try {
                Class<?> aCloserClass = Class.forName("com.ibm.uvm.abt.edit.WindowCloser");
                Class[] classArray = new Class[1];
                Class<?> clazz = class$java$awt$Window;
                if (clazz == null) {
                    try {
                        clazz = class$java$awt$Window = Class.forName("java.awt.Window");
                    }
                    catch (ClassNotFoundException classNotFoundException) {
                        throw new NoClassDefFoundError(classNotFoundException.getMessage());
                    }
                }
                classArray[0] = clazz;
                Class[] parmTypes = classArray;
                Object[] parms = new Object[]{aApplication};
                Constructor<?> aCtor = aCloserClass.getConstructor(parmTypes);
                aCtor.newInstance(parms);
            }
            catch (Throwable throwable) {}
            ((Component)aApplication).setVisible(true);
        }
        catch (Throwable exception) {
            System.err.println("Exception occurred in main() of java.awt.Frame");
            exception.printStackTrace(System.out);
        }
    }

    public void mounthost(Host pHost) {
        this.getMapPane().mounthost(this, pHost);
    }

    public void saveDatabase(String pFilename) {
        FileWriter FileOutStream = null;
        BufferedWriter ConfigFile = null;
        Host hp = null;
        Integer Convert = new Integer(0);
        this.getSaveDialog().dispose();
        this.getConsole().append(">> Writing collected data to " + pFilename + "\n");
        try {
            FileOutStream = new FileWriter(pFilename);
        }
        catch (IOException iOException) {
            System.err.println("IO exception error while opening ClientServer file (writing) " + pFilename);
            return;
        }
        ConfigFile = new BufferedWriter(FileOutStream);
        try {
            int I = 0;
            while (I < this.getMapPane().cHost) {
                int J;
                hp = this.getMapPane().Hostlist[I];
                ConfigFile.write(hp.Hostname);
                ConfigFile.newLine();
                ConfigFile.write(hp.Ip);
                ConfigFile.newLine();
                ConfigFile.write(hp.Ip);
                ConfigFile.newLine();
                ConfigFile.write(hp.Reachable);
                ConfigFile.newLine();
                ConfigFile.write(hp.Probableos);
                ConfigFile.newLine();
                int temp = hp.Serviceslist.getItemCount();
                ConfigFile.write(Integer.toString(temp));
                ConfigFile.newLine();
                if (temp > 0) {
                    J = 0;
                    while (J < temp) {
                        ConfigFile.write(hp.Serviceslist.getItem(J));
                        ConfigFile.newLine();
                        ++J;
                    }
                }
                temp = hp.Trustslist.getItemCount();
                ConfigFile.write(Integer.toString(temp));
                ConfigFile.newLine();
                if (temp > 0) {
                    J = 0;
                    while (J < temp) {
                        ConfigFile.write(hp.Trustslist.getItem(J));
                        ConfigFile.newLine();
                        ++J;
                    }
                }
                temp = hp.Eventslist.getItemCount();
                ConfigFile.write(Integer.toString(temp));
                ConfigFile.newLine();
                if (temp > 0) {
                    J = 0;
                    while (J < temp) {
                        ConfigFile.write(hp.Eventslist.getItem(J));
                        ConfigFile.newLine();
                        ++J;
                    }
                }
                ++I;
            }
            ConfigFile.flush();
            ConfigFile.close();
            this.getConsole().append(">> Database written..\n");
        }
        catch (IOException iOException) {
            System.err.println("IO exception error while writing configuration file (writing)" + pFilename);
        }
    }

    public boolean showconsole() {
        boolean bl = this.Consolevisible = !this.Consolevisible;
        if (this.Consolevisible) {
            ((Component)this).setSize(this.getSize().width, this.Frameheight);
        } else {
            ((Component)this).setSize(this.getSize().width, this.getMapPane().getBounds().height + this.getMapPane().getBounds().y + 5);
        }
        return this.Consolevisible;
    }

    public boolean showhostinformation() {
        boolean bl = this.Hostinformationvisible = !this.Hostinformationvisible;
        if (this.Hostinformationvisible) {
            this.Scanoptionvisible = false;
            this.getShowHostinfoCheckBox().setState(true);
            this.getShowScanOptionCheckBox().setState(false);
            this.getHostinformationpanel().setVisible(true);
            this.getScanoptionpanel().setVisible(false);
            ((Component)this).setSize(this.Framewidth, this.getSize().height);
        } else {
            ((Component)this).setSize(this.getMapPane().getBounds().width + this.getMapPane().getBounds().x + 5, this.getSize().height);
        }
        return this.Hostinformationvisible;
    }

    public void showHostStuff() {
        if (!this.getHostinformationpanel().isVisible()) {
            this.showhostinformation();
        }
    }

    public boolean showscanoption() {
        boolean bl = this.Scanoptionvisible = !this.Scanoptionvisible;
        if (this.Scanoptionvisible) {
            this.Hostinformationvisible = false;
            this.getShowHostinfoCheckBox().setState(false);
            this.getShowScanOptionCheckBox().setState(true);
            this.getHostinformationpanel().setVisible(false);
            this.getScanoptionpanel().setVisible(true);
            ((Component)this).setSize(this.Framewidth, this.getSize().height);
        } else {
            ((Component)this).setSize(this.getMapPane().getBounds().width + this.getMapPane().getBounds().x + 5, this.getSize().height);
        }
        return this.Scanoptionvisible;
    }

    public boolean startScan() {
        String Ite = null;
        long[] vList = new long[9999];
        Integer Any = new Integer(0);
        if (this.DoScan) {
            int[] Indexes = this.getScanoptionpanel().getList().getSelectedIndexes();
            int I = 0;
            while (I < Indexes.length) {
                Ite = this.getScanoptionpanel().getList().getItem(Indexes[I]);
                String Test = Ite.substring(Ite.indexOf("(") + 1, Ite.length() - 1);
                vList[I] = Integer.parseInt(Test);
                ++I;
            }
            this.AbortScan = true;
            if (this.getNetInterface().startScan(this.getStartscanButton(), this.getScanoptionpanel().getsip(), this.getScanoptionpanel().geteip(), this.getScanoptionpanel().getLHname(), this.getScanoptionpanel().getPingstate(), this.getScanoptionpanel().getTruststate(), this.getScanoptionpanel().getScanport(), vList, I)) {
                this.getStartscanButton().setLabel("Abort scan");
                this.DoScan = false;
            }
        } else {
            this.getStartscanButton().setLabel("Start scan");
            this.DoScan = true;
            this.getNetInterface().abortScan();
        }
        return true;
    }

    public void windowActivated(WindowEvent e) {
    }

    public void windowClosed(WindowEvent e) {
    }

    public void windowClosing(WindowEvent e) {
        if (e.getSource() == this) {
            this.connEtoM17(e);
        }
    }

    public void windowDeactivated(WindowEvent e) {
    }

    public void windowDeiconified(WindowEvent e) {
    }

    public void windowIconified(WindowEvent e) {
    }

    public void windowOpened(WindowEvent e) {
    }
}
