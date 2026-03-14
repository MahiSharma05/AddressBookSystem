package com.addressbook.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.addressbook.entity.Contact;
import com.addressbook.service.AddressBookService;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {
	@Autowired
	AddressBookService service;

	@GetMapping
	public List<Contact> getContacts(){
		return service.getContacts();
	}

	@PostMapping
	public Contact addContact(@RequestBody Contact contact) {
		return service.addContact(contact);
	}
	
	@PutMapping("/edit/{name}")
	public Contact editContact(@PathVariable("name") String name,
	                           @RequestBody Contact contact) {

	    return service.editContact(name, contact);
	}
	
	@DeleteMapping("/delete/{name}")
	public String deleteContact(@PathVariable("name") String name) {
		boolean deleted = service.DeleteContact(name);
		if(deleted) {
			return "Contact deleted successfully.";
		}
		else {
			return "Contact not found.";
		}
	}
}