package org.example.service;

import org.example.model.AdEvent;
import org.example.model.CampaignMetrics;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MetricsAggregationService {
    private final Map<String, CampaignMetrics> metricsMap = new ConcurrentHashMap<>();

    public CampaignMetrics aggregate(AdEvent event){
        CampaignMetrics metrics = metricsMap.computeIfAbsent(
                event.getCampaignId(),CampaignMetrics::new);

        switch (event.getEventType()){
            case IMPRESSION:
                metrics.increamentImpressions();
                break;
            case CLICK:
                metrics.increamentClicks();
                break;
        }return metrics;
    }
}
