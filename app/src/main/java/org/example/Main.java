package org.example;

import org.example.Constants.NexusConstants;

public class Main {
    public static void main(String[] args) {
        Nexus mynexus = new Nexus(NexusConstants.key);

        System.out.println("Event Code: " + mynexus.getEventCode());
        System.out.println("Now Queuing: " + mynexus.getNowQueuing());

        Stream.main(args);
    }
}