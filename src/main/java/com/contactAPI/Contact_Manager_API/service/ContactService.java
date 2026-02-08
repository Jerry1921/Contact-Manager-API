package com.contactAPI.Contact_Manager_API.service;

import com.contactAPI.Contact_Manager_API.dto.ContactDTO;
import com.contactAPI.Contact_Manager_API.dto.ContactResponseDTO;
import com.contactAPI.Contact_Manager_API.entity.Contact;
import com.contactAPI.Contact_Manager_API.exception.ResourceNotFoundException;
import com.contactAPI.Contact_Manager_API.repository.ContactRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository contactRepository;

    public Contact createContact(ContactDTO contactDTO){
        Contact contact = Contact.builder().email(contactDTO.getEmail()).firstName(contactDTO.getFirstName())
                .lastName(contactDTO.getLastName()).isActive(contactDTO.getIsActive())
                .phoneNumber(contactDTO.getPhoneNumber()).category(contactDTO.getCategory()).build();
        return contactRepository.save(contact);
    }

    public ContactResponseDTO getContactById(Long id){
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id" +id));
        return mapToResponseDTO(contact);
    }


    public List<ContactResponseDTO> searchContactsByFirstName(String term){
        List<Contact> contacts = contactRepository.searchByFirstName(term);

        List<ContactResponseDTO> dtos = new ArrayList<>();
        for (Contact contact : contacts) {
            dtos.add(mapToResponseDTO(contact));
        }
        return dtos;
    }


    public List<ContactResponseDTO> searchContactsByCategory(String term){
        List<Contact> contacts = contactRepository.searchByCategory(term);

        List<ContactResponseDTO> dtos = new ArrayList<>();
        for (Contact contact : contacts) {
            dtos.add(mapToResponseDTO(contact));
        }
        return dtos;
    }

    public Page<Contact> getContactByIsActive(Boolean isActive, Pageable pageable){
        return contactRepository.findAllByIsActive(isActive, pageable);
    }


    private ContactResponseDTO mapToResponseDTO(Contact contact){
        return ContactResponseDTO.builder()
                .id(contact.getId()).firstName(contact.getFirstName()).lastName(contact.getLastName())
                .phoneNumber(contact.getPhoneNumber()).email(contact.getEmail()).category(contact.getCategory())
                .build();
    }

    public long getInactiveContactCount(){
        return contactRepository.countByIsActiveFalse();
    }

    @Transactional
    public void deleteContactByPhoneNumber(String prefix){
        contactRepository.deleteByPhoneNumberStartingWith(prefix);
    }

    public List<Contact> saveAllContacts(List<Contact> contacts){
        return contactRepository.saveAll(contacts);
    }







}
