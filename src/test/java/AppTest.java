import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class AppTest {
    private final App app = new App();

    @Test
    void testCongBaoPhuHet() {
    assertAll("Kiem tra toan bo truong hop phep cong",
        () -> assertEquals(5, app.cong(2, 3), "Cong hai so duong"),
        () -> assertEquals(-5, app.cong(-2, -3), "Cong hai so am"),
        () -> assertEquals(3, app.cong(-2, 5), "Cong so am va so duong"),
        () -> assertEquals(0, app.cong(5, -5), "Cong hai so doi nhau"),
        () -> assertEquals(7, app.cong(7, 0), "Cong voi so 0"),
        () -> assertEquals(0, app.cong(0, 0), "Cong hai so 0")
    );
}
    @Test
    void testtru() {
        assertEquals(1, app.tru(3, 2), "3 - 2 phai bang 1");
    }
}