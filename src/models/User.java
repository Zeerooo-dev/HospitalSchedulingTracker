package models;

public abstract class User {
    private String id;
    private String name;
    private String role;

    protected User(String id, String name, String role) {
        if (!UserRole.isValid(role)) {
            throw new IllegalArgumentException("Invalid role");
        }
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }

    public abstract void landingPage(system.HospitalSystem system, java.util.Scanner scanner);
}
