package org.example.repository;

import org.example.model.CampaignMetrics;

public class RedisMetricsRepository implements MetricsRepository{

    @Override
    public void save(CampaignMetrics metrics){
        System.out.println("Saving to Redis");
    }
}
