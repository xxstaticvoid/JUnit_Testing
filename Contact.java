package mod3milestone;

/*
The contact object shall have a required unique contact ID string that cannot be longer than 10 characters. The contact ID shall not be null and shall not be updatable.
The contact object shall have a required firstName String field that cannot be longer than 10 characters. The firstName field shall not be null.
The contact object shall have a required lastName String field that cannot be longer than 10 characters. The lastName field shall not be null.
The contact object shall have a required phone String field that must be exactly 10 digits. The phone field shall not be null.
The contact object shall have a required address field that must be no longer than 30 characters. The address field shall not be null.
*/


public class Contact {
	private final long contactId;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	
	
	public Contact(long uniqueId, String firstName, String lastName, String phone, String address) throws IllegalArgumentException{
		
		if (firstName == null || lastName == null || phone == null || address == null) {
			throw new IllegalArgumentException("Cant instantiate contact with null values");
		}
		
		
		if (uniqueId >= 10000000000L) {
			throw new IllegalArgumentException("Cant instantiate contact with ID that big");
		} else if (uniqueId <= 0) {
			throw new IllegalArgumentException("Cant instantiate contact with negative ID");
		} else {
			this.contactId = uniqueId;
		}
		
		this.firstName = (firstName.length() <= 10) ? firstName : firstName.substring(0,10);
		this.lastName = (lastName.length() <= 10) ? lastName : lastName.substring(0,10);
		
		if(phone.length() != 10) {
			throw new IllegalArgumentException("Phone must have length 10");
		} else {
			this.phone = phone;
		}
		
		this.address = (address.length() <= 30) ? address : address.substring(0,30);
		
	}
	
	
	//Getters
	public String getFirstName() { return this.firstName; }
	public String getLastName() { return this.lastName; }
	public String getPhone() { return this.phone; }
	public String getAddress() { return this.address; }
	
	
	
	
	
	//Setters
	public void setFirstName(String firstName) throws IllegalArgumentException {
		if (firstName == null) {
			throw new IllegalArgumentException("Cant change value to null");
		}
		this.firstName = (firstName.length() <= 10) ? firstName : firstName.substring(0,10);
	}
	
	public void setLastName(String lastName) throws IllegalArgumentException {
		if (lastName == null) {
			throw new IllegalArgumentException("Cant change value to null");
		}
		this.lastName = (lastName.length() <= 10) ? lastName : lastName.substring(0,10);
	}
	
	public void setPhone(String phone) throws IllegalArgumentException {
		if (phone == null) {
			throw new IllegalArgumentException("Cant change value to null");
		}
		
		if(phone.length() != 10) {
			throw new IllegalArgumentException("Phone must have length 10");
		}
		
		this.phone = phone;
	}
	
	public void setAddress(String address) throws IllegalArgumentException {
		if (address == null) {
			throw new IllegalArgumentException("Cant change value to null");
		}
		this.address = (address.length() <= 30) ? address : address.substring(0,30);
	}
	
	
}
