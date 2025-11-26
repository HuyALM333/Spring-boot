package com.example.My_projectDEMO.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.My_projectDEMO.repository.ContactRepository;
import com.example.My_projectDEMO.model.Contact;
import java.util.List;

@Service
public class ContactService {
    @Autowired     
    private ContactRepository contactRepository;

    public List<Contact> getAllContacts(){
        return contactRepository.findAll();
    }
    
    //Đếm số lượng liên hệ
    public long countContacts() {
        return contactRepository.count();
    }

    public Contact saveContact(Contact contact){
        return contactRepository.save(contact);
    }

    public void deleteContact(int id){
        contactRepository.deleteById(id);
    }

    public Contact updateContact(int id, Contact contact){
        contact.setId(id);
        return contactRepository.save(contact);
    }
    public Contact getContactById(int id){
        return contactRepository.findById(id).orElse(null);
    }
}

