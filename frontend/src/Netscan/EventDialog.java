/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.NetIf;
import java.awt.Button;
import java.awt.Color;
import java.awt.Component;
import java.awt.Frame;
import java.awt.Label;
import java.awt.List;
import java.awt.Panel;
import java.awt.SystemColor;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventDialog
extends Frame
implements ActionListener {
    private Panel ivjContentsPane = null;
    private Button ivjEventCancelButton = null;
    private List ivjEventList = null;
    private Button ivjEventSelectedButton = null;
    private NetIf Parent = null;
    public int Event;
    private TextField ivjDayField = null;
    private TextField ivjHourField = null;
    private Label ivjLabel1 = null;
    private TextField ivjMinuteField = null;
    private TextField ivjMonthField = null;
    private String DestinationHost;
    private Label ivjLabel2 = null;
    private Label ivjLabel3 = null;
    private Label ivjLabel4 = null;

    public EventDialog() {
        this.initialize();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.getEventCancelButton()) {
            this.connEtoM1(e);
        }
        if (e.getSource() == this.getEventSelectedButton()) {
            this.connEtoM2(e);
        }
    }

    public void addEvent(String EventDescription) {
        this.getEventList().addItem(EventDescription);
    }

    public void clearList() {
        this.getEventList().removeAll();
    }

    private void connEtoM1(ActionEvent arg1) {
        try {
            this.dispose();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    private void connEtoM2(ActionEvent arg1) {
        try {
            this.eventSelected();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    public void eventSelected() {
        if (this.getEventList().getSelectedIndex() < 0 || this.getDayField().getText().length() == 0 || this.getMonthField().getText().length() == 0 || this.getMinuteField().getText().length() == 0 || this.getHourField().getText().length() == 0) {
            this.Parent.Console.append(">> Data needed for event not complete\n");
        } else {
            this.dispose();
            this.Parent.mountevent(this.DestinationHost, this.getEventList().getSelectedIndex(), this.getHourField().getText(), this.getMinuteField().getText(), this.getMonthField().getText(), this.getDayField().getText());
            this.Parent.addlocalevent(String.valueOf(this.getDayField().getText()) + "/" + this.getMonthField().getText() + " " + this.getHourField().getText() + ":" + this.getMinuteField().getText() + " " + this.getEventList().getSelectedItem());
        }
    }

    private Panel getContentsPane() {
        if (this.ivjContentsPane == null) {
            try {
                this.ivjContentsPane = new Panel();
                this.ivjContentsPane.setName("ContentsPane");
                this.ivjContentsPane.setLayout(null);
                this.ivjContentsPane.setBackground(Color.lightGray);
                this.ivjContentsPane.setBounds(-4, -4, 444, 307);
                this.getContentsPane().add((Component)this.getEventList(), this.getEventList().getName());
                this.getContentsPane().add((Component)this.getEventSelectedButton(), this.getEventSelectedButton().getName());
                this.getContentsPane().add((Component)this.getEventCancelButton(), this.getEventCancelButton().getName());
                this.getContentsPane().add((Component)this.getDayField(), this.getDayField().getName());
                this.getContentsPane().add((Component)this.getMonthField(), this.getMonthField().getName());
                this.getContentsPane().add((Component)this.getHourField(), this.getHourField().getName());
                this.getContentsPane().add((Component)this.getMinuteField(), this.getMinuteField().getName());
                this.getContentsPane().add((Component)this.getLabel1(), this.getLabel1().getName());
                this.getContentsPane().add((Component)this.getLabel2(), this.getLabel2().getName());
                this.getContentsPane().add((Component)this.getLabel4(), this.getLabel4().getName());
                this.getContentsPane().add((Component)this.getLabel3(), this.getLabel3().getName());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjContentsPane;
    }

    private TextField getDayField() {
        if (this.ivjDayField == null) {
            try {
                this.ivjDayField = new TextField();
                this.ivjDayField.setName("DayField");
                ((Component)this.ivjDayField).setBackground(SystemColor.info);
                this.ivjDayField.setBounds(344, 59, 66, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjDayField;
    }

    private Button getEventCancelButton() {
        if (this.ivjEventCancelButton == null) {
            try {
                this.ivjEventCancelButton = new Button();
                this.ivjEventCancelButton.setName("EventCancelButton");
                this.ivjEventCancelButton.setBounds(323, 247, 86, 23);
                this.ivjEventCancelButton.setActionCommand("EventCancel");
                this.ivjEventCancelButton.setLabel("Cancel");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjEventCancelButton;
    }

    private List getEventList() {
        if (this.ivjEventList == null) {
            try {
                this.ivjEventList = new List();
                this.ivjEventList.setName("EventList");
                this.ivjEventList.setBackground(Color.white);
                this.ivjEventList.setBounds(42, 59, 173, 211);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjEventList;
    }

    private Button getEventSelectedButton() {
        if (this.ivjEventSelectedButton == null) {
            try {
                this.ivjEventSelectedButton = new Button();
                this.ivjEventSelectedButton.setName("EventSelectedButton");
                this.ivjEventSelectedButton.setBounds(237, 247, 86, 23);
                this.ivjEventSelectedButton.setActionCommand("EventSelected");
                this.ivjEventSelectedButton.setLabel("Ok");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjEventSelectedButton;
    }

    private TextField getHourField() {
        if (this.ivjHourField == null) {
            try {
                this.ivjHourField = new TextField();
                this.ivjHourField.setName("HourField");
                ((Component)this.ivjHourField).setBackground(SystemColor.info);
                this.ivjHourField.setBounds(344, 118, 66, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjHourField;
    }

    private Label getLabel1() {
        if (this.ivjLabel1 == null) {
            try {
                this.ivjLabel1 = new Label();
                this.ivjLabel1.setName("Label1");
                this.ivjLabel1.setText("Day (e.g.: 01) :");
                this.ivjLabel1.setBounds(245, 59, 84, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel1;
    }

    private Label getLabel2() {
        if (this.ivjLabel2 == null) {
            try {
                this.ivjLabel2 = new Label();
                this.ivjLabel2.setName("Label2");
                this.ivjLabel2.setText("Month (e.g.: 01) :");
                this.ivjLabel2.setBounds(245, 89, 95, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel2;
    }

    private Label getLabel3() {
        if (this.ivjLabel3 == null) {
            try {
                this.ivjLabel3 = new Label();
                this.ivjLabel3.setName("Label3");
                this.ivjLabel3.setText("Hour (e.g.: 0) :");
                this.ivjLabel3.setBounds(245, 118, 95, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel3;
    }

    private Label getLabel4() {
        if (this.ivjLabel4 == null) {
            try {
                this.ivjLabel4 = new Label();
                this.ivjLabel4.setName("Label4");
                this.ivjLabel4.setText("Minute (e.g.: 30) :");
                this.ivjLabel4.setBounds(245, 147, 95, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabel4;
    }

    private TextField getMinuteField() {
        if (this.ivjMinuteField == null) {
            try {
                this.ivjMinuteField = new TextField();
                this.ivjMinuteField.setName("MinuteField");
                ((Component)this.ivjMinuteField).setBackground(SystemColor.info);
                this.ivjMinuteField.setBounds(344, 147, 66, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMinuteField;
    }

    private TextField getMonthField() {
        if (this.ivjMonthField == null) {
            try {
                this.ivjMonthField = new TextField();
                this.ivjMonthField.setName("MonthField");
                ((Component)this.ivjMonthField).setBackground(SystemColor.info);
                this.ivjMonthField.setBounds(344, 89, 66, 23);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjMonthField;
    }

    private void handleException(Throwable exception) {
    }

    private void initConnections() {
        this.getEventCancelButton().addActionListener(this);
        this.getEventSelectedButton().addActionListener(this);
    }

    private void initialize() {
        this.setName("EventDialog");
        this.setTitle("Eventlist");
        this.setLayout(null);
        this.addNotify();
        ((Component)this).setSize(443, 307);
        this.setResizable(false);
        this.add((Component)this.getContentsPane(), this.getContentsPane().getName());
        this.initConnections();
    }

    public void setDestination(String pIp) {
        this.DestinationHost = pIp;
    }

    public void setParent(NetIf pParent) {
        this.Parent = pParent;
    }
}
