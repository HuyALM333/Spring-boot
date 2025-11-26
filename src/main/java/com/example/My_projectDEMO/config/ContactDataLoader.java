package com.example.My_projectDEMO.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import com.example.My_projectDEMO.model.Contact;
import com.example.My_projectDEMO.repository.ContactRepository;

@Configuration
public class ContactDataLoader implements CommandLineRunner {
    @Autowired
    public ContactRepository contactRepository;

    @Override
    public void run(String... args) throws Exception {
        if (contactRepository.count() > 0) {
            return;
        }

        Contact contact1 = new Contact();
        contact1.setName("John Doe");
        contact1.setEmail("john@email.com");
        contact1.setMessage("Hello");

        Contact contact2 = new Contact();
        contact2.setName("Jane Smith");
        contact2.setEmail("jane@email.com");
        contact2.setMessage("Question");

        contactRepository.save(contact1);
        contactRepository.save(contact2);
    }
}