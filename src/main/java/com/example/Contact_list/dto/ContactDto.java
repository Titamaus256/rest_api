package com.example.Contact_list.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ContactDto {
    Long id;
    String name;
    String phone1;
    String phone2;
    String email;
}

