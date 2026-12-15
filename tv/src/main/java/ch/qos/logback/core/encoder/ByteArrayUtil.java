package ch.qos.logback.core.encoder;

import java.io.ByteArrayOutputStream;

public class ByteArrayUtil {
    public static byte[] hexStringToByteArray(String text) {
        int number = text.length() / 2;
        byte[] bytes = new byte[number];

        for (int index = 0; index < number; index++) {
            int number2 = index * 2;
            bytes[index] = (byte)(Integer.parseInt(text.substring(number2, number2 + 2), 16) & 0xFF);
        }

        return bytes;
    }

    public static int readInt(byte[] bytes, int number) {
        int number2 = 0;

        int number3;
        for (number3 = 0; number2 < 4; number2++) {
            number3 += (bytes[number + number2] & 255) << 24 - number2 * 8;
        }

        return number3;
    }

    public static String toHexString(byte[] bytes) {
        StringBuilder builder = new StringBuilder();
        int number = bytes.length;

        for (int index = 0; index < number; index++) {
            String text = Integer.toHexString(bytes[index] & 255);
            if (text.length() == 1) {
                builder.append('0');
            }

            builder.append(text);
        }

        return builder.toString();
    }

    public static void writeInt(ByteArrayOutputStream byteArrayOutputStream, int number) {
        for (int index = 0; index < 4; index++) {
            byteArrayOutputStream.write((byte)(number >>> 24 - index * 8));
        }
    }

    public static void writeInt(byte[] bytes, int number, int number2) {
        for (int index = 0; index < 4; index++) {
            bytes[number + index] = (byte)(number2 >>> 24 - index * 8);
        }
    }
}
