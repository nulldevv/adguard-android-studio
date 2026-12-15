package h8;

import kotlin.jvm.internal.p;

/** utfEncoding.kt */
public final class j {
    private j() {}

    public static final byte[] a(String[] strings) {
        p.g(strings, "strings");
        int number = strings.length;
        int number2 = 0;

        int number3;
        for (number3 = 0; number2 < number; number2++) {
            number3 += strings[number2].length();
        }

        byte[] bytes = new byte[number3];
        int number4 = strings.length;
        number2 = 0;

        for (int index = 0; number2 < number4; number2++) {
            String text = strings[number2];
            int number5 = text.length();

            for (int index2 = 0; index2 < number5; index++) {
                bytes[index] = (byte)text.charAt(index2);
                index2++;
            }
        }

        return bytes;
    }
}
