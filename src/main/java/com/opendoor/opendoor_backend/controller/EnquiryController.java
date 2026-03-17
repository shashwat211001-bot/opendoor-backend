package com.opendoor.opendoor_backend.controller;

import com.opendoor.opendoor_backend.dto.EnquiryRequest;
import com.opendoor.opendoor_backend.dto.EnquiryResponse;
import com.opendoor.opendoor_backend.service.EnquiryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enquiries")
@RequiredArgsConstructor
public class EnquiryController {

    private final EnquiryService enquiryService;

    @PostMapping
    public ResponseEntity<EnquiryResponse> createEnquiry(@RequestBody EnquiryRequest request) {
        return ResponseEntity.ok(enquiryService.createEnquiry(request));
    }

    @GetMapping("/my")
    public ResponseEntity<List<EnquiryResponse>> getMyEnquiries() {
        return ResponseEntity.ok(enquiryService.getMyEnquiries());
    }
}