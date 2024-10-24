package operations.tetration;

public class Tetration {
    public static double tetration(double a, double b) {
        double result = a;
        for (int i = 0; i < b; i++) {
            result = Math.pow(a, result);
        }
        return result;
    }
}
