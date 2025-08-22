public class NewTourist {
    private String name;
    private String description;
    private String location;

    // Default constructor
    public NewTourist() {
        this.name = "";
        this.description = "";
        this.location = "";
    }

    // Parameterized constructor
    public NewTourist(String name, String description, String location) {
        this.name = name;
        this.description = description;
        this.location = location;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Override toString for better readability
    @Override
    public String toString() {
        return "NewTourist{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}