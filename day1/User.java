// you are a java developer, implement the following functions in Java , get the user details with the attributes
// userid, name, emailid, phone

public class User {
    private String userId;
    private String name;
    private String emailId;
    private String phone;
    // Default constructor
    public User() {
        this.userId = "";
        this.name = "";
        this.emailId = "";
        this.phone = "";
    }

    // Constructor
    public User(String userId, String name, String emailId, String phone) {
        this.userId = userId;
        this.name = name;
        this.emailId = emailId;
        this.phone = phone;
    }

    // Getters
    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    public String getPhone() {
        return phone;
    }
}
