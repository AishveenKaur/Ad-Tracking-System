package org.example.service;

import org.example.dispatcher.EventDispatcher;
import org.example.model.AdEvent;

public class ValidationService  {

    public boolean validate(AdEvent event) {
        return event.getEventId() != null
                && event.getUserId() != null
                && event.getAdId() != null
                && event.getCampaignId() != null;
    }
}
