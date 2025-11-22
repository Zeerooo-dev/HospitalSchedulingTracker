package models;
import java.util.Set;

public class UserRole {
    public static final String DOCTOR = "DOCTOR";
    public static final String NURSE = "NURSE";

    private static final Set<String> VALID = Set.of(DOCTOR, NURSE);

    public static boolean isValid(String role) {
        return role != null && VALID.contains(role);
    }
}

