package org.example.consumer;

import org.example.model.AdEvent;
import org.example.service.StreamProcessingService;

public class KafkaConsumer {
    private final StreamProcessingService streamProcessingService;

    public KafkaConsumer(StreamProcessingService streamProcessingService) {
        this.streamProcessingService = streamProcessingService;
    }

    public void consume(AdEvent adEvent){
        streamProcessingService.processEvent(adEvent);
    }
}
