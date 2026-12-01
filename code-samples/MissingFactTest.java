import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Showcase adaptation of the core's missing-versus-absent invariant.
class MissingFactTest {
    @Test void missingDoesNotMeanAbsent() {
        var missing = Fact.unknown();
        var absent = new Fact(null, Fact.Status.NOT_PRESENT, "manual:example");
        assertEquals(Fact.Status.NOT_STATED, missing.status());
        assertNotEquals(absent.status(), missing.status());
        assertNull(missing.value());
    }
}
