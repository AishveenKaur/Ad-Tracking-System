package org.example.model;

public class CampaignMetrics {
    private final String campaignId;
    private long impressions;
    private long clicks;

    public CampaignMetrics(String campaignId) {
        this.campaignId = campaignId;
    }
    public synchronized void increamentImpressions(){
        impressions++;
    }
    public synchronized void increamentClicks(){
        clicks++;
    }
    public long getImpressions() {
        return impressions;
    }

    public long getClicks() {
        return clicks;
    }
}
