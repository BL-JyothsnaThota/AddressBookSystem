package addressBook;

public class AddressBook {

	public static void main(String[] args) {
		System.out.println("Welcome to Address Book Program");
		
		Contact contact=new Contact("Keshava","Dev","Vrindavan","Mathura","Uttar Pradesh","1000000","6453789809","keshav@email.com");
		
		System.out.println("Contact Details: ");
		System.out.println("FirstName : "+contact.firstName);
		System.out.println("LastName : "+contact.lastName);
		System.out.println("Address : "+contact.address);
		System.out.println("City : "+contact.city);
		System.out.println("State : "+contact.state);
		System.out.println("zip : "+contact.zip);
		System.out.println("PhoneNumber : "+contact.phoneNumber);
		System.out.println("Email : "+contact.email);
		
	}
}
