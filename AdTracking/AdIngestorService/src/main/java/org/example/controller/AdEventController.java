package org.example.controller;

import org.example.dispatcher.EventDispatcher;
import org.example.model.AdEvent;
import org.example.service.AdEventService;

public class AdEventController {

    private final AdEventService adEventService;

    public AdEventController(AdEventService adEventService) {
        this.adEventService = adEventService;
    }

    public void trackEvent(AdEvent event) {
        adEventService.processEvent(event);
    }
}