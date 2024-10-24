package operations.dividing;

public class Dividing {
    public static double dividing(double a, double b) throws Exception {
        if (b == 0) {
            throw new Exception("Cannot divide by zero");
        }
        return a / b;
    }
}
