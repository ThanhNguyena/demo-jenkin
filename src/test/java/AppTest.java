import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class AppTest {
    private final App app = new App();

    @Test
    void testcong() {
        assertEquals(5, app.cong(2, 3), "2 + 3 phai bang 5");
    }

    @Test
    void testtru() {
        assertEquals(1, app.tru(3, 2), "3 - 2 phai bang 1");
    }
}