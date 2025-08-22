public class UserRegistration {
    private User user;

    public UserRegistration() {
        user = new User();
    }

    public void registerUser(String userId, String name, String emailId, String phone) {
        //use regex for validating emailid and phone number with pattern for phone number 10digits
        String emailRegex = "^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        String phoneRegex = "^[0-9]{10}$";
        if (!emailId.matches(emailRegex)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (!phone.matches(phoneRegex)) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
        
        if (userId == null || name == null || emailId == null || phone == null) {
            throw new IllegalArgumentException("User details cannot be null");
        }


        user = new User(userId, name, emailId, phone);
    }

    public User getUser() {
        return user;
    }
}
