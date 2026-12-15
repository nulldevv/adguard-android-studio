package q6;

/** Hex.java */
public final class m {
    private m() {}

    public static byte[] a(String text) {
        if (text.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        } else {
            int number = text.length() / 2;
            byte[] bytes = new byte[number];

            for (int index = 0; index < number; index++) {
                int number2 = index * 2;
                int number3 = Character.digit(text.charAt(number2), 16);
                number2 = Character.digit(text.charAt(number2 + 1), 16);
                if (number3 == -1 || number2 == -1) {
                    throw new IllegalArgumentException("input is not hexadecimal");
                }

                bytes[index] = (byte)(number3 * 16 + number2);
            }

            return bytes;
        }
    }

    public static String b(byte[] bytes) {
        StringBuilder builder = new StringBuilder(bytes.length * 2);
        int number = bytes.length;

        for (int index = 0; index < number; index++) {
            int number2 = bytes[index] & 255;
            builder.append("0123456789abcdef".charAt(number2 / 16));
            builder.append("0123456789abcdef".charAt(number2 % 16));
        }

        return builder.toString();
    }
}
