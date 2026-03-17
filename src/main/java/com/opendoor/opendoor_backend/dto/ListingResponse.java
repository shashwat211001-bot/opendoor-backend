package com.opendoor.opendoor_backend.dto;

import lombok.Data;

@Data
public class ListingResponse {
    private Long id;
    private String title;
    private String description;
    private String area;
    private String city;
    private Double price;
    private Integer bhk;
    private Boolean furnished;
    private Boolean available;
    private String ownerRules;
    private String ownerName;
    private String ownerPhone;
}