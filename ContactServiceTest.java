package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import mod3milestone.ContactService;


class ContactServiceTest {

	@Test
	void testContactServiceClass1() {
		
		ContactService service = new ContactService();
		assertNull(service.getContact(123L));
		assertNull(service.getContact(-5L));
		
		service.addContact("Cooper", "DeJean", "0123456789", "123 Address St");
		
		assertEquals(service.getNextId(), 2L);
		
		assertEquals(service.getContact(1L).getFirstName(), "Cooper");
		assertEquals(service.getContact(1L).getLastName(), "DeJean");
		assertEquals(service.getContact(1L).getPhone(), "0123456789");
		assertEquals(service.getContact(1L).getAddress(), "123 Address St");
		
		service.updateFirstName(1L, "Joseph");
		service.updateLastName(1L, "Ebersole");
		service.updatePhone(1L, "1112223334");
		service.updateAddress(1L, "1300 Mustard Rd");
		
		assertEquals(service.getContact(1L).getFirstName(), "Joseph");
		assertEquals(service.getContact(1L).getLastName(), "Ebersole");
		assertEquals(service.getContact(1L).getPhone(), "1112223334");
		assertEquals(service.getContact(1L).getAddress(), "1300 Mustard Rd");
		
		
		
	}
	
	@Test
	void testContactServiceClass2() {
		
		ContactService service = new ContactService();
		assertDoesNotThrow(() -> service.addContact("Cooper", "DeJean", "0123456789", "123 Address St" )); //valid
		assertThrows(IllegalArgumentException.class, () -> service.addContact(null, "tu", "1112223334" , "12 Addy Rd")); //one null add
		assertThrows(IllegalArgumentException.class, () -> service.addContact(null, null, null, null)); //full null add
		assertThrows(IllegalArgumentException.class, () -> service.addContact("Jordan", "Davis", "123", "42 Wallaby Way"));
		assertThrows(IllegalArgumentException.class, () -> service.addContact("Jordan", "Davis", "1287238979238743", "42 Wallaby Way"));
		
		assertThrows(IllegalArgumentException.class, () -> service.updatePhone(1L, "1287238979238743" ));
	}
	
	@Test
	void testContactServiceClass3() {
		
		ContactService service = new ContactService();
		
		for(int i = 0; i < 25; i++) {
			service.addContact("Jordan", "Davis", "0123456789", "42 Wallaby Way");
		}
		
		assertEquals(service.getNextId(), 26L);
		service.addContact("Devonta", "Smith", "5551231231", "69420 Sheesh Pkwy ");
		assertEquals(service.getContact(26L).getAddress(), "69420 Sheesh Pkwy ");
		assertEquals(service.getContact(11L).getPhone(), "0123456789");
		
		
		
	}

	
	@Test
	void testContactServiceClass4() {
		ContactService service = new ContactService();
		service.setNextId(9999999999L);
		assertThrows(RuntimeException.class, () -> service.addContact("Jordan", "Davis", "1287238979238743", "42 Wallaby Way"));
	}

}
