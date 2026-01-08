package addressBook;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MultipleAddressBook {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		boolean addMoreCon;
		boolean addMoreBook;
		
		Map<String,AddressBookClass> multipleBooks=new HashMap<>();
		
		do {
		
		
		System.out.print("Enter Book Name:");
		String bookName=sc.nextLine();
		
		
		AddressBookClass contacts=new AddressBookClass();
		
		do {
		System.out.print("Enter FirstName : ");
		String firstName=sc.nextLine();
		
		System.out.print("Enter LastName : ");
		String lastName=sc.nextLine();
		
		System.out.print("Enter Address : ");
		String address=sc.nextLine();
		
		System.out.print("Enter City : ");
		String city=sc.nextLine();
		
		System.out.print("Enter State : ");
		String state=sc.nextLine();
		
		System.out.print("Enter Zip : ");
		String zip=sc.nextLine();
		
		System.out.print("Enter PhoneNumber : ");
		String phoneNumber=sc.nextLine();
		
		System.out.print("Enter Email : ");
		String email=sc.nextLine();
		
		Contact contact=new Contact(firstName,lastName,address,city,state,zip,phoneNumber,email);
	
		
		contacts.addContact(contact);
		
		System.out.println("Do you want to add another Contact ? (Y/N)");
		char ch=sc.nextLine().toLowerCase().charAt(0);
		addMoreCon=ch=='y'?true:false;
		
		}while(addMoreCon);
		
		multipleBooks.put(bookName, contacts);
		
		System.out.println("Do you want to add another Book ? (Y/N)");
		char ch=sc.nextLine().toLowerCase().charAt(0);
		addMoreBook=ch=='y'?true:false;
		
		}while(addMoreBook);
		
		for (Map.Entry<String, AddressBookClass> entry : multipleBooks.entrySet()) {

		    String bookName = entry.getKey();
		    AddressBookClass addressBook = entry.getValue();

		    System.out.println("📘 Address Book Name: " + bookName);

		    if (addressBook.contacts.isEmpty()) {
		        System.out.println("No contacts found.");
		    } else {
		        for (Contact contact : addressBook.contacts) {
		            Contact.displayContact(contact);
		        }
		    }
		}
		
		
	}

}
