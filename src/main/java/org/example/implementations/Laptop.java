package org.example.implementations;

import org.example.interfaces.Hdmi;
import org.example.interfaces.Vga;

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
