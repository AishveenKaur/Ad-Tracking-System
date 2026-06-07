package org.example.strategy;

import org.example.model.AdEvent;

public interface DedupStrategy {
    boolean isDuplicate(AdEvent event);
}
