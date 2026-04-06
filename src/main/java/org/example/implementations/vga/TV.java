package org.example.implementations.vga;

import org.example.interfaces.Vga;

public class TV implements Vga {
    @Override
    public void vgaPrint(byte[] data) {
        System.out.println("TV printing: " + new String(data));
    }
}
