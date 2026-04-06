package org.example.adapter;

import org.example.implementations.vga.TV;
import org.example.interfaces.Hdmi;
import org.example.interfaces.Vga;

public class HdmiVgaAdapter2  extends TV implements Hdmi {


    @Override
    public void hdmiPrint(String data) {

        System.out.println("HdmiVgaAdapter printing data: ");
        byte[] newData = data.getBytes();
        super.vgaPrint(newData);
        System.out.println("HdmiVgaAdapter done adapting data ");
    }
}
