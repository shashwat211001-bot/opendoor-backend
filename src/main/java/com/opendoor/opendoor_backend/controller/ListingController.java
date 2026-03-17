package com.opendoor.opendoor_backend.controller;

import com.opendoor.opendoor_backend.dto.ListingRequest;
import com.opendoor.opendoor_backend.dto.ListingResponse;
import com.opendoor.opendoor_backend.service.ListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/listings")
@RequiredArgsConstructor
public class ListingController {

    private final ListingService listingService;

    @PostMapping
    public ResponseEntity<ListingResponse> createListing(@RequestBody ListingRequest request) {
        return ResponseEntity.ok(listingService.createListing(request));
    }

    @GetMapping
    public ResponseEntity<List<ListingResponse>> getAllListings() {
        return ResponseEntity.ok(listingService.getAllListings());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ListingResponse> getListingById(@PathVariable Long id) {
        return ResponseEntity.ok(listingService.getListingById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ListingResponse>> searchListings(
            @RequestParam(required = false) String area,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer bhk,
            @RequestParam(required = false) Boolean furnished) {
        return ResponseEntity.ok(listingService.searchListings(area, minPrice, maxPrice, bhk, furnished));
    }
}