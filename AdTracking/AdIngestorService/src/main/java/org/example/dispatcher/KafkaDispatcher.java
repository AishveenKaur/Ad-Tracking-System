package org.example.dispatcher;

import org.example.model.AdEvent;

public class KafkaDispatcher implements EventDispatcher{

    @Override
    public void dispatch(AdEvent event){
        System.out.println(
                "Publishing event to Kafka : "
                        + event.getEventId()
        );
    }
}
