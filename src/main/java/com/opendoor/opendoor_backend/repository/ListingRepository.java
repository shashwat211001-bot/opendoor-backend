package com.opendoor.opendoor_backend.repository;

import com.opendoor.opendoor_backend.model.Listing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ListingRepository extends JpaRepository<Listing, Long> {

    @Query("SELECT l FROM Listing l WHERE " +
            "(:area IS NULL OR LOWER(l.area) LIKE LOWER(CONCAT('%', :area, '%'))) AND " +
            "(:minPrice IS NULL OR l.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR l.price <= :maxPrice) AND " +
            "(:bhk IS NULL OR l.bhk = :bhk) AND " +
            "(:furnished IS NULL OR l.furnished = :furnished) AND " +
            "l.available = true")
    List<Listing> searchListings(@Param("area") String area,
                                 @Param("minPrice") Double minPrice,
                                 @Param("maxPrice") Double maxPrice,
                                 @Param("bhk") Integer bhk,
                                 @Param("furnished") Boolean furnished);
}