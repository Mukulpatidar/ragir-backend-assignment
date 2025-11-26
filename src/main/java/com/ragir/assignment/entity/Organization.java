package com.ragir.assignment.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "organizers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, updatable = false)
    private String organizerCode; // e.g., ORG00001

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;
    private String businessType;

    @Enumerated(EnumType.STRING)
    private Status status;

    // Soft Delete Flag
    @Builder.Default
    private boolean deleted = false;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum Status {
        ACTIVE, INACTIVE
    }

	public boolean isDeleted1() {
		// TODO Auto-generated method stub
		return false;
	}

	public void setOrganizerCode(String format) {
		// TODO Auto-generated method stub
		
	}

	public void setStatus(Status active) {
		// TODO Auto-generated method stub
		
	}

	public boolean isDeleted() {
		// TODO Auto-generated method stub
		return false;
	}
}