package org.example.strategy;

import org.example.model.AdEvent;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDedupStrategy implements DedupStrategy{
    private final Set<String> processedEvents = ConcurrentHashMap.newKeySet();

    @Override
    public boolean isDuplicate(AdEvent event) {
        return !processedEvents.add(event.getEventId());
    }
}
