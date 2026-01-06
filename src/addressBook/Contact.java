package addressBook;

public class Contact {

	public String firstName;
	public String lastName;
	public String address;
	public String city;
	public String state;
	public String zip;
	public String phoneNumber;
	public String email;
	
	public Contact(String firstName,String lastName,String address,String city,String state,String zip,String phoneNumber,String email) {
		
		this.firstName=firstName;
		this.lastName=lastName;
		this.address=address;
		this.city=city;
		this.state=state;
		this.zip=zip;
		this.phoneNumber=phoneNumber;
		this.email=email;
	}
	
	public static void displayContact(Contact con) {
		
		System.out.println("Contact Details ");
		System.out.println("FirstName : "+con.firstName);
		System.out.println("LastName : "+con.lastName);
		System.out.println("Address : "+con.address);
		System.out.println("City : "+con.city);
		System.out.println("State : "+con.state);
		System.out.println("zip : "+con.zip);
		System.out.println("PhoneNumber : "+con.phoneNumber);
		System.out.println("Email : "+con.email);
	}
}
