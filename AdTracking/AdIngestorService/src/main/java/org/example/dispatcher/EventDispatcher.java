package org.example.dispatcher;

import org.example.model.AdEvent;

public interface EventDispatcher {
    void dispatch(AdEvent event);
}
