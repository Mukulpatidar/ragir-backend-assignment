package com.ragir.assignment.repository;

import com.ragir.assignment.entity.Organization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    boolean existsByEmail(String email);

    // Custom query for partial search on name, email, or phone
    // Ensures we don't return "soft deleted" items
    @Query("SELECT o FROM Organization o WHERE o.deleted = false AND " +
           "(LOWER(o.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(o.email) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(o.phone) LIKE LOWER(CONCAT('%', :query, '%')))")
    Page<Organization> searchOrganizers(@Param("query") String query, Pageable pageable);
}