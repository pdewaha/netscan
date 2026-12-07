/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Component;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.SystemColor;
import java.awt.TextComponent;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ClientServerPreferences
extends Frame
implements ActionListener {
    private Panel ivjCSPreferences = null;
    private Button ivjCSReturnButton = null;
    private Label ivjLabel1 = null;
    private Label ivjLabel11 = null;
    private Label ivjLabel12 = null;
    private Label ivjLabel121 = null;
    private TextField ivjServercommandport = null;
    private TextField ivjServerdataport = null;
    private TextField ivjServerIPaddr = null;
    private TextField ivjServerpassword = null;

    public ClientServerPreferences() {
        this.initialize();
    }

    public ClientServerPreferences(String title) {
        super(title);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.getCSReturnButton()) {
            this.connEtoM1(e);
        }
    }

    private void connEtoM1(ActionEvent arg1) {
        try {
            this.csReturn();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    public void csReturn() {
        this.saveconfig();
        this.dispose();
    }

    public int getCCHPort() {
        Integer Test = new Integer(this.getServercommandport().getText());
        return Test;
    }

    private Panel getCSPreferences() {
        if (this.ivjCSPreferences == null) {
            try {
                this.ivjCSPreferences = new Panel();
                this.ivjCSPreferences.setName("CSPreferences");
                this.ivjCSPreferences.setLayout(null);
                this.ivjCSPreferences.setBackground(Color.lightGray);
                this.getCSPreferences().add((Component)this.getLabel1(), this.getLabel1().getName());
                this.getCSPreferences().add((Component)this.getServerIPaddr(), this.getServerIPaddr().getName());
                this.getCSPreferences().add((Component)this.getLabel11(), this.getLabel11().getName());
                this.getCSPreferences().add((Component)this.getServercommandport(), this.getServercommandport().getName());
                this.getCSPreferences().add((Component)this.getLabel12(), this.getLabel12().getName());
                this.getCSPreferences().add((Component)this.getServerdataport(), this.getServerdataport().getName());
                this.getCSPreferences().add((Component)this.getCSReturnButton(), this.getCSReturnButton().getName());
                this.getCSPreferences().add((Component)this.getServerpassword(), this.getServerpassword().getName());
                this.getCSPreferences().add((Component)this.getLabel121(), this.getLabel121().getName());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjCSPreferences;
    }

    private Button getCSReturnButton() {
        if (this.ivjCSReturnButton == null) {
            try {
                this.ivjCSReturnButton = new Button();
                this.ivjCSReturnButton.setName("CSReturnButton");
                this.ivjCSReturnButton.setBounds(40, 172, 206, 23);
                this.ivjCSReturnButton.setActionCommand("CSReturnButton");
                this.ivjCSReturnButton.setLabel("return");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjCSReturnButton;
    }

    public int getDCHPort() {
        Integer Test = new Integer(this.getServerdataport().getText());
        return Test;
    }

    public String getIP() {
        return this.getServerIPaddr().getText();
    }

    private Label getLabel1() {
        if (this.ivjLabel1 == null) {
            try {
                this.ivjLabel1 = new Label();
                this.ivjLabel1.setName("Label1");
                this.ivjLabel1.setText("Server IP addr:");
                this.ivjLabel1.setBounds(32, 28, 82, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel1;
    }

    private Label getLabel11() {
        if (this.ivjLabel11 == null) {
            try {
                this.ivjLabel11 = new Label();
                this.ivjLabel11.setName("Label11");
                this.ivjLabel11.setText("Server command port:");
                this.ivjLabel11.setBounds(32, 63, 126, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel11;
    }

    private Label getLabel12() {
        if (this.ivjLabel12 == null) {
            try {
                this.ivjLabel12 = new Label();
                this.ivjLabel12.setName("Label12");
                this.ivjLabel12.setText("Server data port:");
                this.ivjLabel12.setBounds(32, 97, 94, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel12;
    }

    private Label getLabel121() {
        if (this.ivjLabel121 == null) {
            try {
                this.ivjLabel121 = new Label();
                this.ivjLabel121.setName("Label121");
                this.ivjLabel121.setText("Password:");
                this.ivjLabel121.setBounds(32, 131, 69, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel121;
    }

    public TextField getPassword() {
        return this.getServerpassword();
    }

    private TextField getServercommandport() {
        if (this.ivjServercommandport == null) {
            try {
                this.ivjServercommandport = new TextField();
                this.ivjServercommandport.setName("Servercommandport");
                ((TextComponent)this.ivjServercommandport).setText("666");
                ((Component)this.ivjServercommandport).setBackground(SystemColor.info);
                this.ivjServercommandport.setBounds(164, 63, 92, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjServercommandport;
    }

    private TextField getServerdataport() {
        if (this.ivjServerdataport == null) {
            try {
                this.ivjServerdataport = new TextField();
                this.ivjServerdataport.setName("Serverdataport");
                ((TextComponent)this.ivjServerdataport).setText("999");
                ((Component)this.ivjServerdataport).setBackground(SystemColor.info);
                this.ivjServerdataport.setBounds(135, 97, 121, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjServerdataport;
    }

    private TextField getServerIPaddr() {
        if (this.ivjServerIPaddr == null) {
            try {
                this.ivjServerIPaddr = new TextField();
                this.ivjServerIPaddr.setName("ServerIPaddr");
                ((TextComponent)this.ivjServerIPaddr).setText("192.168.1.1");
                ((Component)this.ivjServerIPaddr).setBackground(SystemColor.info);
                this.ivjServerIPaddr.setBounds(123, 28, 133, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjServerIPaddr;
    }

    private TextField getServerpassword() {
        if (this.ivjServerpassword == null) {
            try {
                this.ivjServerpassword = new TextField();
                this.ivjServerpassword.setName("Serverpassword");
                this.ivjServerpassword.setEchoChar('*');
                ((TextComponent)this.ivjServerpassword).setText("");
                ((Component)this.ivjServerpassword).setBackground(SystemColor.info);
                this.ivjServerpassword.setBounds(104, 130, 152, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjServerpassword;
    }

    private void handleException(Throwable exception) {
    }

    private void initConnections() {
        this.getCSReturnButton().addActionListener(this);
    }

    private void initialize() {
        this.setName("ClientServerPreferences");
        this.setTitle("Client Server preferences");
        this.setLayout(new BorderLayout());
        ((Component)this).setSize(285, 236);
        this.setResizable(false);
        this.add((Component)this.getCSPreferences(), "Center");
        this.initConnections();
        this.loadconfig();
    }

    public void loadconfig() {
        String pDirectory = "";
        String pFilename = "cspref.dat";
        BufferedReader ConfigFile = null;
        FileReader FileInStream = null;
        if (pDirectory != null && pFilename != null) {
            try {
                FileInStream = new FileReader(String.valueOf(pDirectory) + pFilename);
            }
            catch (IOException iOException) {
                System.err.println("IO exception error while opening ClientServer file (reading) " + pDirectory + pFilename);
                return;
            }
            ConfigFile = new BufferedReader(FileInStream);
            try {
                ((TextComponent)this.getServerIPaddr()).setText(ConfigFile.readLine());
                ((TextComponent)this.getServerdataport()).setText(ConfigFile.readLine());
                ((TextComponent)this.getServercommandport()).setText(ConfigFile.readLine());
                ((TextComponent)this.getServerpassword()).setText(ConfigFile.readLine());
            }
            catch (IOException iOException) {
                System.err.println("IO exception error while reading configuration file " + pDirectory + pFilename);
            }
        }
    }

    public void saveconfig() {
        String pFilename = "cspref.dat";
        FileWriter FileOutStream = null;
        BufferedWriter ConfigFile = null;
        try {
            FileOutStream = new FileWriter(pFilename);
        }
        catch (IOException iOException) {
            System.err.println("IO exception error while opening ClientServer file (writing) " + pFilename);
            return;
        }
        ConfigFile = new BufferedWriter(FileOutStream);
        try {
            ConfigFile.write(this.getServerIPaddr().getText(), 0, this.getServerIPaddr().getText().length());
            ConfigFile.newLine();
            ConfigFile.write(this.getServerdataport().getText(), 0, this.getServerdataport().getText().length());
            ConfigFile.newLine();
            ConfigFile.write(this.getServercommandport().getText(), 0, this.getServercommandport().getText().length());
            ConfigFile.newLine();
            ConfigFile.write(this.getServerpassword().getText(), 0, this.getServerpassword().getText().length());
            ConfigFile.newLine();
            ConfigFile.flush();
        }
        catch (IOException iOException) {
            System.err.println("IO exception error while writing configuration file (writing)" + pFilename);
        }
    }
}
