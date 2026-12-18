import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ReportingTest {
    @Test public void defaultsToPune() {
        assertEquals("Pune", Reporting.searchCity(new String[0]));
    }
    @Test public void trimsCustomCity() {
        assertEquals("Nashik", Reporting.searchCity(new String[] {" Nashik "}));
    }
    @Test(expected = IllegalArgumentException.class)
    public void rejectsEmptyCity() {
        Reporting.searchCity(new String[] {" "});
    }
    @Test(expected = IllegalArgumentException.class)
    public void rejectsLongCity() {
        Reporting.searchCity(new String[] {"a".repeat(81)});
    }
}
