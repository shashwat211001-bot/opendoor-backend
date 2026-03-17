package com.opendoor.opendoor_backend.service;

import com.opendoor.opendoor_backend.dto.ListingRequest;
import com.opendoor.opendoor_backend.dto.ListingResponse;
import com.opendoor.opendoor_backend.model.Listing;
import com.opendoor.opendoor_backend.model.User;
import com.opendoor.opendoor_backend.repository.ListingRepository;
import com.opendoor.opendoor_backend.repository.UserRepository;
import com.opendoor.opendoor_backend.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ListingService {

    private final ListingRepository listingRepository;
    private final UserRepository userRepository;

    public ListingResponse createListing(ListingRequest request) {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder
                .getContext().getAuthentication().getPrincipal();
        User owner = userDetails.getUser();

        Listing listing = new Listing();
        listing.setOwner(owner);
        listing.setTitle(request.getTitle());
        listing.setDescription(request.getDescription());
        listing.setArea(request.getArea());
        listing.setCity(request.getCity());
        listing.setPrice(request.getPrice());
        listing.setBhk(request.getBhk());
        listing.setFurnished(request.getFurnished());
        listing.setOwnerRules(request.getOwnerRules());

        listingRepository.save(listing);
        return mapToResponse(listing);
    }

    public List<ListingResponse> searchListings(String area, Double minPrice,
                                                Double maxPrice, Integer bhk,
                                                Boolean furnished) {
        return listingRepository.searchListings(area, minPrice, maxPrice, bhk, furnished)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ListingResponse> getAllListings() {
        return listingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public ListingResponse getListingById(Long id) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));
        return mapToResponse(listing);
    }

    private ListingResponse mapToResponse(Listing listing) {
        ListingResponse response = new ListingResponse();
        response.setId(listing.getId());
        response.setTitle(listing.getTitle());
        response.setDescription(listing.getDescription());
        response.setArea(listing.getArea());
        response.setCity(listing.getCity());
        response.setPrice(listing.getPrice());
        response.setBhk(listing.getBhk());
        response.setFurnished(listing.getFurnished());
        response.setAvailable(listing.getAvailable());
        response.setOwnerRules(listing.getOwnerRules());
        response.setOwnerName(listing.getOwner().getName());
        response.setOwnerPhone(listing.getOwner().getPhone());
        return response;
    }
}