package com.addressbook.service;
import java.util.List;
import com.addressbook.entity.*;
import java.util.ArrayList;
import org.springframework.stereotype.Service;

@Service
public class AddressBookService {
	List<Contact> contactList = new ArrayList<>(); 
    public List<Contact> getContacts(){
    	return contactList;
    }
    public Contact addContact(Contact contact) {
    	contactList.add(contact);
    	return contact;
    }
    public Contact editContact(String firstName , Contact updatedContact) {
    	for(Contact contact : contactList) {
    		if(contact.getFirstName().equalsIgnoreCase(firstName)) {
    			contact.setLastName(updatedContact.getLastName());
    			contact.setAddress(updatedContact.getAddress());
    			contact.setCity(updatedContact.getCity());
                contact.setState(updatedContact.getState());
                contact.setZip(updatedContact.getZip());
                contact.setPhoneNumber(updatedContact.getPhoneNumber());
                contact.setEmail(updatedContact.getEmail());
                
                return contact;	
    		}
    	}
    	return null;
    }
    
    public boolean DeleteContact(String name) {
    	for(Contact contact : contactList) {
    		if(contact.getFirstName().equalsIgnoreCase(name)) {
    			contactList.remove(contact);
    			return true;
    		}
    	}
    	return false;
    }
}
