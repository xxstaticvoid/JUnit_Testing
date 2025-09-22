package mod3milestone;

import java.util.*;

/*
 * 
    The contact service shall be able to add contacts with a unique ID.
    The contact service shall be able to delete contacts per contact ID.
    The contact service shall be able to update contact fields per contact ID. The following fields are updatable:
        firstName
        lastName
        Number
        Address

 * 
 */

public class ContactService {
	
	private static final long maxContactListSize = 9999999999L;
	private Map<Long, Contact> contactList = new HashMap<>();
	
	
	public ContactService() {
		
	}
	
	
	private long currentUniqueId = 1L;
	
	
	public void addContact(String firstName, String lastName, String phone, String address) throws IllegalArgumentException, RuntimeException {
		
		if (this.currentUniqueId >= maxContactListSize) {
			throw new RuntimeException("Max size of contact list exceeded");
		}
		
		try {
			Contact tempContact = new Contact(this.currentUniqueId, firstName, lastName, phone, address);
			contactList.put(this.currentUniqueId, tempContact);
		} catch (IllegalArgumentException exception) {
			throw new IllegalArgumentException(exception);
		}
		
		this.currentUniqueId++;
	}
	
	public void removeContact(Long contactId) {
		contactList.remove(contactId);
	}
	
	
	//Getters
	public Contact getContact(Long contactId) {
		return contactList.get(contactId);
	}
	
	
	public long getNextId() {
		return this.currentUniqueId;
		
	}
	
	
	//Setters
	public void updateFirstName(Long contactId, String firstName) {
		contactList.get(contactId).setFirstName(firstName);
	}
	
	public void updateLastName(Long contactId, String lastName) {
		contactList.get(contactId).setLastName(lastName);
	}
	
	public void updatePhone(Long contactId, String phone) {
		contactList.get(contactId).setPhone(phone);
	}
	
	public void updateAddress(Long contactId, String address) {
		contactList.get(contactId).setAddress(address);
	}
	
	//FIXME: //ONLY USED FOR TESTING
	public void setNextId(Long nextId) {
		this.currentUniqueId = nextId;
	}
	
	
	
	
	
}
