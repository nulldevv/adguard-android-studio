package w9;

import java.io.ByteArrayOutputStream;

/** base64.java */
public class c {
    private c() {}

    public static String a(byte[] bytes, int number, String text, boolean flag) {
        String text2 = b(bytes);
        StringBuffer buffer = new StringBuffer();
        int number2 = 0;

        while (number2 < text2.length()) {
            buffer.append(text);
            int number3 = number2 + number;
            if (number3 >= text2.length()) {
                buffer.append(text2.substring(number2));
                if (flag) {
                    buffer.append(" )");
                }
            } else {
                buffer.append(text2.substring(number2, number3));
                buffer.append("\n");
            }

            number2 = number3;
        }

        return buffer.toString();
    }

    public static String b(byte[] bytes) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        for (int index = 0; index < (bytes.length + 2) / 3; index++) {
            short[] values = new short[3];
            short[] values2 = new short[4];

            for (int index2 = 0; index2 < 3; index2++) {
                int number = index * 3 + index2;
                if (number < bytes.length) {
                    values[index2] = (short)(bytes[number] & 255);
                } else {
                    values[index2] = -1;
                }
            }

            values2[0] = (short)(values[0] >> 2);
            short number2 = values[1];
            if (number2 == -1) {
                values2[1] = (short)((values[0] & 3) << 4);
            } else {
                values2[1] = (short)(((values[0] & 3) << 4) + (number2 >> 4));
            }

            short number3 = values[1];
            if (number3 == -1) {
                values2[3] = 64;
                values2[2] = 64;
            } else {
                number2 = values[2];
                if (number2 == -1) {
                    values2[2] = (short)((number3 & 15) << 2);
                    values2[3] = 64;
                } else {
                    values2[2] = (short)(((number3 & 15) << 2) + (number2 >> 6));
                    values2[3] = (short)(values[2] & 63);
                }
            }

            for (int index3 = 0; index3 < 4; index3++) {
                byteArrayOutputStream.write("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".charAt(values2[index3]));
            }
        }

        return new String(byteArrayOutputStream.toByteArray());
    }
}
