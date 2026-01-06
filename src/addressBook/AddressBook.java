package addressBook;

import java.util.Scanner;

public class AddressBook {

	public static void main(String[] args) {
		System.out.println("Welcome to Address Book Program");
		
		
		
		//Contact contact=new Contact("Keshava","Dev","Vrindavan","Mathura","Uttar Pradesh","1000000","6453789809","keshav@email.com");
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter FirstName : ");
		String firstName=sc.nextLine();
		
		System.out.println("Enter LastName : ");
		String lastName=sc.nextLine();
		
		System.out.println("Enter Address : ");
		String address=sc.nextLine();
		
		System.out.println("Enter City : ");
		String city=sc.nextLine();
		
		System.out.println("Enter State : ");
		String state=sc.nextLine();
		
		System.out.println("Enter Zip : ");
		String zip=sc.nextLine();
		
		System.out.println("Enter PhoneNumber : ");
		String phoneNumber=sc.nextLine();
		
		System.out.println("Enter Email : ");
		String email=sc.nextLine();
		
		Contact contact=new Contact(firstName,lastName,address,city,state,zip,phoneNumber,email);
		
		AddressBookClass contacts=new AddressBookClass();
		
		contacts.addContact(contact);
		
		for(var item:contacts.getContacts()) {
			
			Contact.displayContact(item);
		}
		
		
		
	}
}
