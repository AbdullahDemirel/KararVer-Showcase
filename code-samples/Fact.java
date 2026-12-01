import java.util.Objects;

// Adapted excerpt: package and surrounding engine omitted.
public record Fact(String value, Status status, String source) {
    public enum Status {
        FOUND, NOT_PRESENT, NOT_STATED, CONFLICTING, REVIEW_REQUIRED
    }

    public Fact {
        Objects.requireNonNull(status);
        if (status == Status.FOUND && (value == null || value.isBlank()))
            throw new IllegalArgumentException("Found facts need a value");
    }

    public static Fact unknown() {
        return new Fact(null, Status.NOT_STATED, null);
    }
}
