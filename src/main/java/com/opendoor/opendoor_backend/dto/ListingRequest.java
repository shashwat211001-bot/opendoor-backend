package com.opendoor.opendoor_backend.dto;

import lombok.Data;

@Data
public class ListingRequest {
    private String title;
    private String description;
    private String area;
    private String city;
    private Double price;
    private Integer bhk;
    private Boolean furnished;
    private String ownerRules;
}