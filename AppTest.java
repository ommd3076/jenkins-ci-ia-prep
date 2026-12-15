// AppTest.java
public class AppTest {
    public static void main(String[] args) {
        int a = 10, b = 21, sum = a + b;
        System.out.println("Sum = " + sum);
        if (sum == 31) {
            System.out.println("Test passed.");
        } else {
            throw new RuntimeException("Test failed.");
        }
    }
}
// end of program
