package com.my.phamacy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString

public class DocumentDto {
    @JsonProperty("address_name")
    private String addressName;

    @JsonProperty("place_name")
    private String placeName;

    @JsonProperty("phone")
    private double phone;

    @JsonProperty("x")
    private double longitude;

    @JsonProperty("y")
    private double latitude;

    @JsonProperty
    private String distance;
}
