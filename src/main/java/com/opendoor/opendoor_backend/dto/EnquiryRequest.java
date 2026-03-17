package com.opendoor.opendoor_backend.dto;

import com.opendoor.opendoor_backend.enums.ConnectionType;
import lombok.Data;

@Data
public class EnquiryRequest {
    private Long listingId;
    private ConnectionType connectionType;
}