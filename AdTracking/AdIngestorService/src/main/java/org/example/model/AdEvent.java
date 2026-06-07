package org.example.model;

public class AdEvent {
    private String eventId;
    private String userId;
    private String adId;
    private String campaignId;
    private long timestamp;
    private EventType eventType;

    public AdEvent(String eventId, String userId, String adId, String campaignId, long timestamp, EventType eventType) {
        this.eventId = eventId;
        this.userId = userId;
        this.adId = adId;
        this.campaignId = campaignId;
        this.timestamp = timestamp;
        this.eventType = eventType;
    }

    public String getEventId() {
        return eventId;
    }

    public String getUserId() {
        return userId;
    }

    public String getAdId() {
        return adId;
    }

    public String getCampaignId() {
        return campaignId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public EventType getEventType() {
        return eventType;
    }
}
