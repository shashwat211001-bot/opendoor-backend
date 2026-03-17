package com.opendoor.opendoor_backend.dto;

import com.opendoor.opendoor_backend.enums.ConnectionType;
import com.opendoor.opendoor_backend.enums.EnquiryStatus;
import lombok.Data;

@Data
public class EnquiryResponse {
    private Long id;
    private Long listingId;
    private String listingTitle;
    private String area;
    private Double price;
    private ConnectionType connectionType;
    private EnquiryStatus status;
    private String ownerName;
    private String ownerPhone;
    private String tenantName;
}