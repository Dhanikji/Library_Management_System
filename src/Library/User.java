package Library;

public class User {
	protected String userName;
	protected String email;
	protected String phoneNumber;

	public User(String userName, String email, String phoneNumber) {
		this.userName = userName;
		this.email = email;
		this.phoneNumber = phoneNumber;
	}

	public String getName() {
		return userName;
	}

	public String getEmail() {
		return email;
	}

	public String getNumber() {
		return phoneNumber;
	}
}
