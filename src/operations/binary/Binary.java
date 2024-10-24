package operations.binary;

public class Binary {
    public static String toBinary(double a) {
        int intPart = (int) a;
        double intFrackPart = a - intPart;
        String intBinary = Integer.toBinaryString(intPart);
        StringBuilder frackBinary = new StringBuilder();

        while (intFrackPart > 0) {
            if (frackBinary.length() > 10) {
                break;
            }
            intFrackPart *= 2;
            if (intFrackPart >= 1) {
                frackBinary.append(1);
                intFrackPart -= 1;
            } else {
                frackBinary.append(0);
            }
        }

        return intBinary + "." + frackBinary.toString();
    }
}
