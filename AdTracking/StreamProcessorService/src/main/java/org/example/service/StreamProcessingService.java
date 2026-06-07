package org.example.service;

import org.example.model.AdEvent;
import org.example.model.CampaignMetrics;
import org.example.repository.MetricsRepository;

public class StreamProcessingService {
    private final MetricsAggregationService metricsAggregationService;
    private final BillingService billingService;
    private final MetricsRepository metricsRepository;


    public StreamProcessingService(MetricsAggregationService metricsAggregationService, BillingService billingService, MetricsRepository metricsRepository) {
        this.metricsAggregationService = metricsAggregationService;
        this.billingService = billingService;
        this.metricsRepository = metricsRepository;
    }

    public void processEvent(AdEvent adEvent){
        CampaignMetrics metrics = metricsAggregationService.aggregate(adEvent);
        double cost= billingService.calculateCost(metrics.getImpressions(),200);
        metricsRepository.save(metrics);
    }
}
