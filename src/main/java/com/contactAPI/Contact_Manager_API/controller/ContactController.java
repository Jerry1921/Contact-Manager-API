package com.contactAPI.Contact_Manager_API.controller;

import com.contactAPI.Contact_Manager_API.dto.ContactDTO;
import com.contactAPI.Contact_Manager_API.dto.ContactResponseDTO;
import com.contactAPI.Contact_Manager_API.entity.Contact;
import com.contactAPI.Contact_Manager_API.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<Contact> createContactDTO(@RequestBody ContactDTO contact){
        return ResponseEntity.ok(contactService.createContact(contact));
    }

   @GetMapping("/{id}")
    public ResponseEntity<ContactResponseDTO> getContactById(@PathVariable Long id){
        return ResponseEntity.ok(contactService.getContactById(id));
    }

    @GetMapping("/name")
    public ResponseEntity<List<ContactResponseDTO>> searchByName(@RequestParam("term") String term){
        return ResponseEntity.ok(contactService.searchContactsByFirstName(term));
    }

    @GetMapping("/search/category")
    public ResponseEntity<List<ContactResponseDTO>> searchByCategory(@RequestParam("term") String term){
        return ResponseEntity.ok(contactService.searchContactsByCategory(term));
    }

    @GetMapping("/active/{isActive}")
    public ResponseEntity<Page<Contact>> getContactByActive(
            @PathVariable Boolean isActive,
            @RequestParam int size,
            @RequestParam int page,
            @RequestParam String sortBy){

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        return ResponseEntity.ok(contactService.getContactByIsActive(isActive, pageable));
    }

    @GetMapping("/count-inactive")
    public ResponseEntity<Long> getCountOfInactiveContacts(){
        return ResponseEntity.ok(contactService.getInactiveContactCount());
    }

    @DeleteMapping("/delete-by-prefix")
    public ResponseEntity<Void> deleteContactByPhoneNumber(@RequestParam String prefix){
        contactService.deleteContactByPhoneNumber(prefix);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/mass")
    public ResponseEntity<List<Contact>> createMultipleContacts(@RequestBody List<Contact> contacts){
        List<Contact> savedContacts = contactService.saveAllContacts(contacts);
        return ResponseEntity.ok(savedContacts);
    }








}
