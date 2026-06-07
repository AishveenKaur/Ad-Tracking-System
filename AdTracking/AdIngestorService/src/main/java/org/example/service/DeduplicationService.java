package org.example.service;

import org.example.model.AdEvent;
import org.example.strategy.DedupStrategy;

public class DeduplicationService {

    private final DedupStrategy dedupStrategy;

    public DeduplicationService(DedupStrategy dedupStrategy) {
        this.dedupStrategy = dedupStrategy;
    }

    public boolean isDuplicate(AdEvent event) {
        return dedupStrategy.isDuplicate(event);
    }
}
