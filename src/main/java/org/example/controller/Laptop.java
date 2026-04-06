package org.example.controller;

import org.example.interfaces.Hdmi;

public class Laptop  {

        private  Hdmi hdmi;

    public void print(String data) {
        System.out.println("Laptop printing data via HDMI interface");
        hdmi.hdmiPrint(data);
        System.out.println("\n");
    }

    public void setHdmi(Hdmi hdmi) {
        this.hdmi = hdmi;
    }
}
