package org.example.adapter;

import org.example.interfaces.Hdmi;
import org.example.interfaces.Vga;

public class HdmiVgaAdapter implements Hdmi {

    private Vga vga;
    public void setVga(Vga vga) {
        this.vga = vga;
    }
    @Override
    public void hdmiPrint(String data) {

        System.out.println("HdmiVgaAdapter printing data: ");
        byte[] newData = data.getBytes();
        vga.vgaPrint(newData);
        System.out.println("HdmiVgaAdapter done adapting data ");
    }
}
