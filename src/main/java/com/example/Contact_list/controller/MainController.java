package com.example.Contact_list.controller;

import com.example.Contact_list.model.Contact;
import com.example.Contact_list.service.ContactServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Slf4j
@RequestMapping("/api/contact")
public class MainController {
    @Autowired
    private  final ContactServiceImpl contactService;

    public MainController(ContactServiceImpl contactService) {
        this.contactService = contactService;
    }

    @GetMapping ("/{id}")
    public ResponseEntity<Contact> getContactById(@PathVariable Long id) {
        Optional<Contact> contact = contactService.getContactById(id);
        return contact.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Contact> getAllContact(){
        return contactService.getAllContact();
    }

    @PostMapping
    public Contact addContact(@RequestBody Contact contact) {
        return contactService.addContact(contact);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeContact(@PathVariable Contact id){
        contactService.removeContact(id);
        return ResponseEntity.noContent().build();
    }
    @ExceptionHandler
    public ResponseEntity<String> defaultErrorHandler(HttpServletRequest req, Exception e){

        return null;
    }
}

