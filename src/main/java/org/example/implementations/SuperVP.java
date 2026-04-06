package org.example.implementations;

import org.example.interfaces.Hdmi;
import org.example.interfaces.Vga;

public class SuperVP implements Vga, Hdmi {
    @Override
    public void hdmiPrint(String data) {
        System.out.println(".........super VP using HDMI........");
        System.out.println(data);
    }

    @Override
    public void vgaPrint(byte[] data) {

        System.out.println(".........super VP using VGA........");
        String dataString = new String(data);
        System.out.println(dataString);

    }
}
