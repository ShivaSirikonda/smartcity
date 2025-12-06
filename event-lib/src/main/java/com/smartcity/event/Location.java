package com.smartcity.event;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
class Location {
    private double latitude;
    private double longitude;
    private String address;
    private String zoneId;
}