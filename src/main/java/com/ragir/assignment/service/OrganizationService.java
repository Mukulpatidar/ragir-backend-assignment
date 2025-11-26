package com.ragir.assignment.service;

import com.ragir.assignment.dto.OrganizerRequest;
import com.ragir.assignment.dto.OrganizerResponse;
import com.ragir.assignment.entity.Organization;
import com.ragir.assignment.repository.OrganizationRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus; // Import Standard Status
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException; // Import Built-in Exception

@Service
public class OrganizationService {

    @Autowired
    private OrganizationRepository repository;

    public OrganizerResponse createOrganizer(OrganizerRequest request) {
        // 1. Validate Email Uniqueness
        if (repository.existsByEmail(request.getEmail())) {
            // Using built-in Spring exception (409 Conflict)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        // 2. Map DTO to Entity
        Organization org = new Organization();
        BeanUtils.copyProperties(request, org);
        org.setStatus(Organization.Status.ACTIVE);
        
        // 3. Generate Code
        long count = repository.count() + 1;
        org.setOrganizerCode(String.format("ORG%05d", count));

        Organization savedOrg = repository.save(org);
        return mapToResponse(savedOrg);
    }

    public OrganizerResponse getOrganizer(Long id) {
        Organization org = repository.findById(id)
                .filter(o -> !o.isDeleted()) 
                // Using built-in Spring exception (404 Not Found)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizer not found with id: " + id));
        return mapToResponse(org);
    }

    public Page<OrganizerResponse> searchOrganizers(String query, Pageable pageable) {
        return repository.searchOrganizers(query, pageable)
                .map(this::mapToResponse);
    }

    private OrganizerResponse mapToResponse(Organization org) {
        OrganizerResponse response = new OrganizerResponse();
        BeanUtils.copyProperties(org, response);
        return response;
    }
}