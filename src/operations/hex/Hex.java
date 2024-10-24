package operations.hex;

public class Hex {
    public static String toHex(double a) {
        int intPart = (int) a;
        double intFrackPart = a - intPart;
        String intHex = Integer.toHexString(intPart);
        StringBuilder frackHex = new StringBuilder();

        while (intFrackPart > 0) {
            if (frackHex.length() > 10) {
                break;
            }
            intFrackPart *= 16;
            int fractionalInt = (int) intFrackPart;
            frackHex.append(Integer.toHexString(fractionalInt));
            intFrackPart -= fractionalInt;
        }

        return intHex + "." + frackHex.toString();
    }
}

