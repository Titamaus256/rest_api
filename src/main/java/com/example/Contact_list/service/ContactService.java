package com.example.Contact_list.service;

import com.example.Contact_list.model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {
    Optional<Contact> getContactById(Long id);// получить книгу по id
    List<Contact> getAllContact();// получить список всех книг
    Contact addContact(Contact contact);//
    Contact removeContact(Contact contact);
}
