package addressBook;

import java.util.ArrayList;

public class AddressBookClass {

	public ArrayList<Contact> contacts=new ArrayList<Contact>();
	
	public void addContact(Contact con) {
		contacts.add(con);
		System.out.println("Added successfully");
	}
	
	public ArrayList<Contact> getContacts(){
		return contacts;
	}
}
