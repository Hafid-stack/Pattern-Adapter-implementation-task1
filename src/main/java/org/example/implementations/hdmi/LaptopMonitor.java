package org.example.implementations.hdmi;

import org.example.interfaces.Hdmi;

public class LaptopMonitor implements Hdmi {
    @Override
    public void hdmiPrint(String data) {

        System.out.println("Laptop Monitor printing: " + data);
    }
}
