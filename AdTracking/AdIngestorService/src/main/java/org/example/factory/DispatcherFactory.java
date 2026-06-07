package org.example.factory;

import org.example.dispatcher.EventDispatcher;
import org.example.dispatcher.KafkaDispatcher;

public class DispatcherFactory {

    public static EventDispatcher getDispatcher(String type) {
        if ("KAFKA".equalsIgnoreCase(type)) {
            return new KafkaDispatcher();
        }
        throw new IllegalArgumentException("Unsupported dispatcher type");
    }
}
