package com.smartcity.iot;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SensorEvent {
    private String sensorId;
    private String sensorType;  // traffic, pollution, etc.
    private double value;
    private double latitude;
    private double longitude;
    private LocalDateTime timestamp;
}