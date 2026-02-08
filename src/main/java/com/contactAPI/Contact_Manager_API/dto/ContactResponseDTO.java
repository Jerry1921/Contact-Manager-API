package com.contactAPI.Contact_Manager_API.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContactResponseDTO {
    private Long id;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String email;



    private String category;
}

// this is made to abstract the view of client and not exposing db directly
// it is used for GET method
