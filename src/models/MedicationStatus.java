package models;
import java.util.Set;


public class MedicationStatus {
    public static final String ADMINISTERED = "Administered";
    public static final String ONGOING = "Ongoing";
    public static final String DELAYED = "Delayed";
    public static final String MISSED = "Missed";

    private static final Set<String> VALID = Set.of(
            ADMINISTERED, ONGOING, DELAYED, MISSED
    );

    public static boolean isValid(String status) {
        return status != null && VALID.contains(status);
    }
}

