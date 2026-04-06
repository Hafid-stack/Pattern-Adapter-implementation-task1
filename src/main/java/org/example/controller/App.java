package org.example.controller;

import org.example.implementations.Laptop;
import org.example.implementations.LaptopMonitor;
import org.example.implementations.VideoProjector;

public class App {
    public static void main(String[] args) {


        Laptop laptop = new Laptop();
        laptop.setHdmi(new LaptopMonitor());
        laptop.print("Hello World");
        System.out.println("\n");

        laptop.setHdmi(new VideoProjector());
        laptop.print("Hello World");
    }
}
