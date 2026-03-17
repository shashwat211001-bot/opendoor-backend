package com.opendoor.opendoor_backend.repository;

import com.opendoor.opendoor_backend.model.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {
    List<Enquiry> findByTenantId(Long tenantId);
    List<Enquiry> findByListingId(Long listingId);
}