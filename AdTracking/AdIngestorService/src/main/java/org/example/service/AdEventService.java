package org.example.service;

import org.example.dispatcher.EventDispatcher;
import org.example.model.AdEvent;
import org.example.strategy.DedupStrategy;
import org.example.strategy.InMemoryDedupStrategy;

public class AdEventService {

    private final ValidationService validationService;
    private final DeduplicationService deduplicationService;
    private final EnrichmentService enrichmentService;
    private final EventDispatcher dispatcher;

    public AdEventService(EventDispatcher dispatcher) {

        this.validationService = new ValidationService();

        DedupStrategy dedupStrategy =new InMemoryDedupStrategy();

        this.deduplicationService =new DeduplicationService(dedupStrategy);

        this.enrichmentService =new EnrichmentService();

        this.dispatcher = dispatcher;
    }

    public void processEvent(AdEvent event) {

        if (!validationService.validate(event)) {
            System.out.println("Invalid event");
            return;
        }

        if (deduplicationService.isDuplicate(event)) {
            System.out.println("Duplicate event");
            return;
        }

        enrichmentService.enrich(event);
        dispatcher.dispatch(event);
    }
}