/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import Netscan.NetIf;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Component;
import java.awt.Frame;
import java.awt.List;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventDel
extends Frame
implements ActionListener {
    private Panel ivjContentsPane = null;
    private Button ivjDeleteButton = null;
    private List ivjEventList = null;
    private Button ivjExitButton = null;
    private Panel ivjPanel1 = null;
    private NetIf Root = null;

    public EventDel() {
        this.initialize();
    }

    public EventDel(String title) {
        super(title);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.getExitButton()) {
            this.connEtoM1(e);
        }
        if (e.getSource() == this.getDeleteButton()) {
            this.connEtoM2(e);
        }
    }

    public void addItem(String pItem) {
        this.getEventList().addItem(pItem);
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
            this.deleteSelectedItems();
        }
        catch (Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }

    public void deleteSelectedItems() {
        this.Root.deleteAnEvent(this.getEventList().getSelectedIndex());
        this.dispose();
    }

    private Panel getContentsPane() {
        if (this.ivjContentsPane == null) {
            try {
                this.ivjContentsPane = new Panel();
                this.ivjContentsPane.setName("ContentsPane");
                this.ivjContentsPane.setLayout(null);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjContentsPane;
    }

    private Button getDeleteButton() {
        if (this.ivjDeleteButton == null) {
            try {
                this.ivjDeleteButton = new Button();
                this.ivjDeleteButton.setName("DeleteButton");
                this.ivjDeleteButton.setBounds(67, 197, 112, 33);
                this.ivjDeleteButton.setActionCommand("Delete");
                this.ivjDeleteButton.setLabel("Delete");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjDeleteButton;
    }

    private List getEventList() {
        if (this.ivjEventList == null) {
            try {
                this.ivjEventList = new List();
                this.ivjEventList.setName("EventList");
                this.ivjEventList.setBackground(Color.white);
                this.ivjEventList.setBounds(5, 8, 419, 179);
                this.ivjEventList.setMultipleMode(false);
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjEventList;
    }

    private Button getExitButton() {
        if (this.ivjExitButton == null) {
            try {
                this.ivjExitButton = new Button();
                this.ivjExitButton.setName("ExitButton");
                this.ivjExitButton.setBounds(246, 197, 112, 33);
                this.ivjExitButton.setActionCommand("Exit");
                this.ivjExitButton.setLabel("Return");
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjExitButton;
    }

    private Panel getPanel1() {
        if (this.ivjPanel1 == null) {
            try {
                this.ivjPanel1 = new Panel();
                this.ivjPanel1.setName("Panel1");
                this.ivjPanel1.setLayout(null);
                this.getPanel1().add((Component)this.getEventList(), this.getEventList().getName());
                this.getPanel1().add((Component)this.getDeleteButton(), this.getDeleteButton().getName());
                this.getPanel1().add((Component)this.getExitButton(), this.getExitButton().getName());
            }
            catch (Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPanel1;
    }

    private void handleException(Throwable exception) {
    }

    private void initConnections() {
        this.getExitButton().addActionListener(this);
        this.getDeleteButton().addActionListener(this);
    }

    private void initialize() {
        this.setName("EventDel");
        this.setLayout(new BorderLayout());
        ((Component)this).setBackground(Color.lightGray);
        ((Component)this).setSize(426, 278);
        this.setTitle("Choose event to delete");
        this.add((Component)this.getContentsPane(), "North");
        this.add((Component)this.getPanel1(), "Center");
        this.initConnections();
    }

    public void setParent(NetIf pRoot) {
        this.Root = pRoot;
    }
}
