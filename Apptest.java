public class Apptest {
    public static void main(String[] args) {
        int ketQua = App.cong(2, 3);
        if (ketQua == 5) {
            System.out.println("TEST PASSED: 2 + 3 = 5");
            System.exit(0);
        } else {
            System.out.println("TEST FAILED: Ky vong 5 nhung ra " + ketQua);
            System.exit(1);
        }
    }
}