package org.example.repository;

import org.example.model.CampaignMetrics;

public interface MetricsRepository {
    void save(CampaignMetrics metrics);
}
