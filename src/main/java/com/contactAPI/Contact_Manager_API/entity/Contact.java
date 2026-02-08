package com.contactAPI.Contact_Manager_API.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Contact {

    @Id
    @GeneratedValue
    private Long id;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String email;

    private Boolean isActive = true;

    private String category;

    @CreationTimestamp
    @Column(updatable = true)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist(){
        if (isActive == null){
            isActive = true;
        }
    }


}
