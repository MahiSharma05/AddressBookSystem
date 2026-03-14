package com.addressbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AddressBookSystemApplication {

	public static void main(String[] args) {
		System.out.println("Welcome to Address Book.");
		SpringApplication.run(AddressBookSystemApplication.class, args);
	}

}
