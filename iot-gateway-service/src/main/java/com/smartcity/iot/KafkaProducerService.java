package com.smartcity.iot;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {
    
    private final KafkaTemplate<String, SensorEvent> kafkaTemplate;
    
    public void sendSensorEvent(SensorEvent event) {
        String topic = "sensor-data";
        kafkaTemplate.send(topic, event.getSensorId(), event);
        log.info("Sent sensor event: {} = {}", event.getSensorId(), event.getValue());
    }
}