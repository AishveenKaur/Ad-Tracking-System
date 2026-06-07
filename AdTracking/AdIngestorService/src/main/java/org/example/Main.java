package org.example;

import org.example.controller.AdEventController;
import org.example.dispatcher.EventDispatcher;
import org.example.factory.DispatcherFactory;
import org.example.model.AdEvent;
import org.example.model.EventType;
import org.example.service.AdEventService;

public class Main {
    public static void main(String[] args) {

        EventDispatcher dispatcher =DispatcherFactory.getDispatcher("KAFKA");

        AdEventService adEventService =new AdEventService(dispatcher);

        AdEventController controller =new AdEventController(adEventService);

        AdEvent event = new AdEvent(
                "E1",
                "U1",
                "A1",
                "C1",
                System.currentTimeMillis(),
                EventType.IMPRESSION

        );
        controller.trackEvent(event);
    }
}
