package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import mod3milestone.Contact;

class ContactTest {


	@Test
	void testContactClass1() {
		
		//Contact 1
		var testContact = new Contact(1L, "Jalen", "Hurts", "0123456789", "123 Address St");
		
		assertEquals(testContact.getFirstName(), "Jalen");
		assertEquals(testContact.getLastName(), "Hurts");
		assertEquals(testContact.getPhone(), "0123456789");
		assertEquals(testContact.getAddress(), "123 Address St");
		
		assertTrue(testContact.getFirstName().length() <= 10);
		assertTrue(testContact.getLastName().length() <= 10);
		assertTrue(testContact.getPhone().length() == 10);
		assertTrue(testContact.getAddress().length() <= 30);
		
	}
	
	@Test
	void testContactClass2() {
		
		//Contact 2
		var testContact = new Contact(69L, "Cooper", "DeJean", "0123456789", "123 Address St");
		testContact.setFirstName("FirstName");
		testContact.setLastName("LastName");
		testContact.setPhone("9999999991");
		testContact.setAddress("42 Wallaby Way");
		assertEquals(testContact.getFirstName(), "FirstName");
		assertEquals(testContact.getLastName(), "LastName");
		assertEquals(testContact.getPhone(), "9999999991");
		assertEquals(testContact.getAddress(), "42 Wallaby Way"); 
			
	}
	
	
	
	@Test
	void testContactClass3() {
		
		//test instantiation
		assertThrows(IllegalArgumentException.class, () -> new Contact(100000000000L, "Saquon", "Barkley", "000123456", "555 Jupiter Pluto Ln"));
		assertThrows(IllegalArgumentException.class, () -> new Contact(-5L, "Saquon", "Barkley", "1231231239", "1567 Bikini Bottom"));
		assertThrows(IllegalArgumentException.class, () -> new Contact(12L, "Saquon", "Barkley", "00012345678999", "1567 Bikini Bottom"));
		
		
		assertThrows(IllegalArgumentException.class, () -> new Contact(100L, "Jalen", "Hurts", null, "1567 Bikini Bottom"));
		assertThrows(IllegalArgumentException.class, () -> new Contact(55555L, null, null, null, null));
		assertDoesNotThrow(() -> new Contact(69L, "Cooper", "DeJean", "0123456789", "123 Address St"));
		
		var testContact = new Contact(69L, "AJ", "Brown", "0123456789", "123 Address St");
		assertThrows(IllegalArgumentException.class, () -> testContact.setPhone("99999999999999999"));
		assertThrows(IllegalArgumentException.class, () -> testContact.setPhone("999"));
	}
	
	
	
	
	@Test
	void testContactClass4() {
		var testContact = new Contact(123L, "Saquonnnnnnnnn", "Barkleyyyyyyy", "5558889990", "99999999999999999999999999 Suuuppppp"
										+ "eeeerrrrr Long Address Streettttttttttttt");
		
		//test string cuts on initialization
		assertEquals("Saquonnnnn", testContact.getFirstName());
		assertEquals("Barkleyyyy", testContact.getLastName());
		assertEquals("5558889990", testContact.getPhone());
		assertEquals("99999999999999999999999999 Suu", testContact.getAddress());
		
		testContact.setFirstName("first name that is too long");
		testContact.setLastName("last name that is too long");
		testContact.setAddress("99999999999999999999999999 Suuupppppeeeerrrrr Long Address Streettttttttttttt");
		assertEquals("first name", testContact.getFirstName());
		assertEquals("last name ", testContact.getLastName());
		assertEquals("99999999999999999999999999 Suu", testContact.getAddress());
		
		
	}

}
	
	
	
