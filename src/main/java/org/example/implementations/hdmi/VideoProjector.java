package org.example.implementations.hdmi;

import org.example.interfaces.Hdmi;

public class VideoProjector implements Hdmi {
    @Override
    public void hdmiPrint(String data) {
        System.out.println("Video Projector printing: " + data);

    }
}
