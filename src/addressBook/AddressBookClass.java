package addressBook;

import java.util.ArrayList;
import java.util.Scanner;

public class AddressBookClass {

	public ArrayList<Contact> contacts=new ArrayList<Contact>();
	
	public void addContact(Contact con) {
		contacts.add(con);
		System.out.println("Added successfully");
	}
	
	public ArrayList<Contact> getContacts(){
		return contacts;
	}
	
	public Contact getContact(int index) {
		return contacts.get(index);
	}
	
	public int searchByName(String name) {
		for(int i=0;i<contacts.size();i++) {
			
			if(contacts.get(i).firstName.equalsIgnoreCase(name))
				return i;
		}
		return -1;
		
	}
	
	public void deleteContact(Contact person) {
		contacts.remove(person);
		System.out.println("Contact deleted");
	}
	
	public void editContact(String firstName,Contact person) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter new Address (press enter to keep same) : ");
		String address=sc.nextLine();
		if(!(address.isEmpty() || address.trim().isEmpty()))
				person.address=address;
		
		System.out.print("Enter new City (press enter to keep same) : ");
		String city=sc.nextLine();
		if(!(city.isEmpty() || city.trim().isEmpty()))
			person.city=city;
		
		System.out.print("Enter new State (press enter to keep same) :  ");
		String state=sc.nextLine();
		if(!(state.isEmpty() || state.trim().isEmpty()))
			person.state=state;
		
		System.out.print("Enter new Zip (press enter to keep same) : ");
		String zip=sc.nextLine();
		if(!(zip.isEmpty() || zip.trim().isEmpty()))
			person.zip=zip;
		
		System.out.print("Enter new PhoneNumber (press enter to keep same) : ");
		String phoneNumber=sc.nextLine();
		if(!(phoneNumber.isEmpty() || phoneNumber.trim().isEmpty()))
			person.phoneNumber=phoneNumber;
		
		System.out.print("Enter new Email (press enter to keep same) : ");
		String email=sc.nextLine();
		if(!(email.isEmpty() || email.trim().isEmpty()))
			person.email=email;
	}
}
