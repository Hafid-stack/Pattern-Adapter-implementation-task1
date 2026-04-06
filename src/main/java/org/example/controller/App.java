package org.example.controller;

import org.example.adapter.HdmiVgaAdapter;
import org.example.adapter.HdmiVgaAdapter2;
import org.example.implementations.SuperVP;
import org.example.implementations.hdmi.LaptopMonitor;
import org.example.implementations.hdmi.VideoProjector;
import org.example.implementations.vga.TV;

public class App {
    public static void main(String[] args) {


        Laptop laptop = new Laptop();
        laptop.setHdmi(new LaptopMonitor());
        laptop.print("Hello World 1");
        System.out.println("\n");

        laptop.setHdmi(new VideoProjector());
        laptop.print("Hello World 2" );


        HdmiVgaAdapter hdmiVgaAdapter = new HdmiVgaAdapter();
        hdmiVgaAdapter.setVga(new TV());
        laptop.setHdmi(hdmiVgaAdapter);
        laptop.print("Hello World 3");

        HdmiVgaAdapter hdmiVgaAdapter2 = new HdmiVgaAdapter();
        hdmiVgaAdapter2.setVga(new SuperVP());
        laptop.setHdmi(hdmiVgaAdapter2);
        laptop.print("Hello World 4");


        laptop.setHdmi(new SuperVP());
        laptop.print("Hello World 5");

        HdmiVgaAdapter2 hdmiVgaAdapter22 = new HdmiVgaAdapter2();

        //hdmiVgaAdapter22.hdmiPrint("Hello World 6");
        laptop.setHdmi(hdmiVgaAdapter22);
        laptop.print("Hello World 7");



    }
}
