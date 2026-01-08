package addressBook;


import java.util.Scanner;

public class AddressBook {
	
	public static void displayContacts(AddressBookClass contacts) {
		System.out.println("___Contact Details____ ");
		for(var item:contacts.getContacts()) {
			
			Contact.displayContact(item);
			
			System.out.println("--------------------------- ");
		}
	}

	public static void main(String[] args) {
		System.out.println("Welcome to Address Book Program");
		
		
		
		//Contact contact=new Contact("Keshava","Dev","Vrindavan","Mathura","Uttar Pradesh","1000000","6453789809","keshav@email.com");
		
		
		Scanner sc=new Scanner(System.in);
		boolean addmore;
		
		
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
		addmore=ch=='y'?true:false;
		
		}while(addmore);
		
		displayContacts(contacts);
		
		System.out.println("enter FirstName to edit details : ");
		String name=sc.nextLine();
		
		int contactIndex=contacts.searchByName(name);
		
		if(contactIndex!=-1) {
			contacts.editContact(name,contacts.getContact(contactIndex));
			
			displayContacts(contacts);
		}
		else
			System.out.println("There i no contact with this firstName");
		
		
		System.out.println("enter FirstName to delete contact : ");
		name=sc.nextLine();
		contactIndex=contacts.searchByName(name);
		
		if(contactIndex!=-1) {
			contacts.deleteContact(contacts.getContact(contactIndex));
			
			displayContacts(contacts);
		}
		else
			System.out.println("There i no contact with this firstName");
	}
}
