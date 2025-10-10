package com.example.Contact_list.adapter;

import com.example.Contact_list.dto.ContactDto;
import com.example.Contact_list.model.Contact;

public class ContactAdapter {
    public ContactDto convertEntityToDto(Contact contact) {
        return new ContactDto(
                contact.getId(),
                contact.getName(),
                contact.getPhone1(),
                contact.getPhone2(),
                contact.getEmail());
    }
}
