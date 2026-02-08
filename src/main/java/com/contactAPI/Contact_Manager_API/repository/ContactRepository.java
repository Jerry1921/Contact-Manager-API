package com.contactAPI.Contact_Manager_API.repository;

import com.contactAPI.Contact_Manager_API.dto.ContactDTO;
import com.contactAPI.Contact_Manager_API.entity.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    //List<Contact> findByFirstName(String firstName);

    @Query("SELECT c FROM Contact c WHERE LOWER(c.firstName) LIKE LOWER(CONCAT('%', :term, '%'))")
    List<Contact> searchByFirstName(@Param("term") String term);

    //List<Contact> findAllByActiveContainingIgnoreCase(String )

    @Query("SELECT c FROM Contact c WHERE c.isActive = false")
    long countByIsActiveFalse();

    @Query("SELECT c FROM Contact c WHERE LOWER(c.category) LIKE LOWER(CONCAT('%', :term, '%'))")
    List<Contact> searchByCategory(@Param("term") String term);

    Page<Contact> findAllByIsActive(Boolean isActive, Pageable pageable);

    void deleteByPhoneNumberStartingWith(String prefix);


}
