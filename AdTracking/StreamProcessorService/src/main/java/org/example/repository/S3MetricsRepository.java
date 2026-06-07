package org.example.repository;

import org.example.model.CampaignMetrics;

public class S3MetricsRepository implements MetricsRepository{
    @Override
    public void save(CampaignMetrics metrics) {
        System.out.println("Sav to S3");
    }
}
