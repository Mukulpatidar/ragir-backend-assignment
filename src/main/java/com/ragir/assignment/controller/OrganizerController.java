package com.ragir.assignment.controller;

import com.ragir.assignment.dto.OrganizerRequest;
import com.ragir.assignment.dto.OrganizerResponse;
import com.ragir.assignment.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    @Autowired
    private OrganizationService service;

    // 1. Create new organizer
    @PostMapping
    public ResponseEntity<OrganizerResponse> createOrganizer(@Valid @RequestBody OrganizerRequest request) {
        return new ResponseEntity<>(service.createOrganizer(request), HttpStatus.CREATED);
    }

    // 2. Fetch single organizer
    @GetMapping("/{id}")
    public ResponseEntity<OrganizerResponse> getOrganizer(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrganizer(id));
    }

    // 3. Searchable dropdown with pagination
    @GetMapping("/search")
    public ResponseEntity<Page<OrganizerResponse>> searchOrganizers(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        
        Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        PageRequest pageRequest = PageRequest.of(page, size, sort);
        
        return ResponseEntity.ok(service.searchOrganizers(q, pageRequest));
    }
}