package lib.services.rules;

public class Violation {
    
    private final String message;

    public Violation(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public static Violation createViolation(String message) {
        return new Violation(message);
    }
    
}
