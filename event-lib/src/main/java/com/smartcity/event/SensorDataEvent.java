package com.smartcity.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SensorDataEvent {
    private String sensorId;
    private SensorType type;
    private double value;
    private String unit;
    private Location location;
    private LocalDateTime timestamp;
    private Map<String, Object> metadata;
}

