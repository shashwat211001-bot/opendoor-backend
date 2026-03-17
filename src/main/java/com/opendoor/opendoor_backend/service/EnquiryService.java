package com.opendoor.opendoor_backend.service;

import com.opendoor.opendoor_backend.dto.EnquiryRequest;
import com.opendoor.opendoor_backend.dto.EnquiryResponse;
import com.opendoor.opendoor_backend.enums.ConnectionType;
import com.opendoor.opendoor_backend.model.Enquiry;
import com.opendoor.opendoor_backend.model.Listing;
import com.opendoor.opendoor_backend.model.User;
import com.opendoor.opendoor_backend.repository.EnquiryRepository;
import com.opendoor.opendoor_backend.repository.ListingRepository;
import com.opendoor.opendoor_backend.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;
    private final ListingRepository listingRepository;

    public EnquiryResponse createEnquiry(EnquiryRequest request) {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder
                .getContext().getAuthentication().getPrincipal();
        User tenant = userDetails.getUser();

        Listing listing = listingRepository.findById(request.getListingId())
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        Enquiry enquiry = new Enquiry();
        enquiry.setTenant(tenant);
        enquiry.setListing(listing);
        enquiry.setConnectionType(request.getConnectionType());

        enquiryRepository.save(enquiry);
        return mapToResponse(enquiry);
    }

    public List<EnquiryResponse> getMyEnquiries() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder
                .getContext().getAuthentication().getPrincipal();
        User tenant = userDetails.getUser();

        return enquiryRepository.findByTenantId(tenant.getId())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private EnquiryResponse mapToResponse(Enquiry enquiry) {
        EnquiryResponse response = new EnquiryResponse();
        response.setId(enquiry.getId());
        response.setListingId(enquiry.getListing().getId());
        response.setListingTitle(enquiry.getListing().getTitle());
        response.setArea(enquiry.getListing().getArea());
        response.setPrice(enquiry.getListing().getPrice());
        response.setConnectionType(enquiry.getConnectionType());
        response.setStatus(enquiry.getStatus());
        response.setTenantName(enquiry.getTenant().getName());

        if (enquiry.getConnectionType() == ConnectionType.DIRECT) {
            response.setOwnerName(enquiry.getListing().getOwner().getName());
            response.setOwnerPhone(enquiry.getListing().getOwner().getPhone());
        } else {
            response.setOwnerName("Agent will contact you");
            response.setOwnerPhone("Agent will contact you");
        }

        return response;
    }
}