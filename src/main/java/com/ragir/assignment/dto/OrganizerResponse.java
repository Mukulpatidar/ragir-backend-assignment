package com.ragir.assignment.dto;

import com.ragir.assignment.entity.Organization;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OrganizerResponse {
    private Long id;
    private String organizerCode;
    private String name;
    private String email;
    private String phone;
    private String businessType;
    private Organization.Status status;
    private LocalDateTime createdAt;
}