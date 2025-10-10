package com.example.Contact_list.service;

import com.example.Contact_list.model.Contact;
import com.example.Contact_list.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class ContactServiceImpl implements ContactService {
    private final ContactRepository contactRepository;

    @Autowired
    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public Optional<Contact> getContactById(Long id) {
        return Optional.of(contactRepository.findById(id).orElse(new Contact()));

    }

    @Override
    public List<Contact> getAllContact() {
        // List<Contact> resultList = new ArrayList<>();
       // contactRepository.findAll().forEach(resultList::add);
       // return resultList;
        return (List<Contact>) contactRepository.findAll();
        //return StreamSupport.stream(contactRepository.findAll().spliterator(),false).toList();
    }

    @Override
    public Contact addContact(Contact contact) {
        return contactRepository.save(contact);

    }

    @Override
    public Contact removeContact(Contact contact) {
         contactRepository.delete(contact);
        return contact;
    }

}
