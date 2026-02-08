package com.contactAPI.Contact_Manager_API.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactDTO {



    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String email;



    private String category;


    private Boolean isActive;
}
