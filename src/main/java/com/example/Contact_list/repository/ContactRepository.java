package com.example.Contact_list.repository;

import com.example.Contact_list.model.Contact;
import org.springframework.data.repository.CrudRepository;

public interface ContactRepository extends CrudRepository<Contact,Long> {
}
