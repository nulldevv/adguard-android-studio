package d6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import q6.h;

/** Poly1305.java */
public class i {
    private i() {}

    public static byte[] a(byte[] bytes, byte[] bytes2) {
        if (bytes.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        } else {
            long number = c(bytes, 0, 0) & 67108863L;
            long number2 = c(bytes, 3, 2) & 67108611L;
            long number3 = c(bytes, 6, 4) & 67092735L;
            long number4 = c(bytes, 9, 6) & 66076671L;
            long number5 = c(bytes, 12, 8) & 1048575L;
            long number6 = number3 * 5L;
            long number7 = number4 * 5L;
            long number8 = number5 * 5L;
            byte[] bytes3 = new byte[17];
            long number9 = 0L;
            byte octet = 0;
            long number10 = 0L;
            long number11 = 0L;
            long number12 = number11;
            long number13 = number11;
            long number14 = number9;

            while (octet < bytes2.length) {
                b(bytes3, bytes2, octet);
                number12 += c(bytes3, 0, 0);
                number14 += c(bytes3, 3, 2);
                number9 = number10 + c(bytes3, 6, 4);
                long number15 = number11 + c(bytes3, 9, 6);
                long number16 = number13 + (c(bytes3, 12, 8) | bytes3[16] << 24);
                long number17 = number12 * number + number14 * number8 + number9 * number7 + number15 * number6 + number16 * number2 * 5L;
                number10 = number12 * number2 + number14 * number + number9 * number8 + number15 * number7 + number16 * number6 + (number17 >> 26);
                number11 = number12 * number3 + number14 * number2 + number9 * number + number15 * number8 + number16 * number7 + (number10 >> 26);
                number13 = number12 * number4 + number14 * number3 + number9 * number2 + number15 * number + number16 * number8 + (number11 >> 26);
                number9 = number12 * number5 + number14 * number4 + number9 * number3 + number15 * number2 + number16 * number + (number13 >> 26);
                number12 = (number17 & 67108863L) + (number9 >> 26) * 5L;
                number14 = (number10 & 67108863L) + (number12 >> 26);
                octet += 16;
                number10 = number11 & 67108863L;
                number11 = number13 & 67108863L;
                number13 = number9 & 67108863L;
                number12 &= 67108863L;
            }

            number9 = number10 + (number14 >> 26);
            number10 = number9 & 67108863L;
            number9 = number11 + (number9 >> 26);
            number11 = number9 & 67108863L;
            number9 = number13 + (number9 >> 26);
            number13 = number9 & 67108863L;
            number12 += (number9 >> 26) * 5L;
            number8 = number12 & 67108863L;
            number5 = (number14 & 67108863L) + (number12 >> 26);
            number6 = number8 + 5L;
            number = (number6 >> 26) + number5;
            number3 = number10 + (number >> 26);
            number2 = number11 + (number3 >> 26);
            number12 = number13 + (number2 >> 26) - 67108864L;
            number9 = number12 >> 63;
            number14 = ~number9;
            number = number & 67108863L & number14 | number5 & number9;
            number10 = number3 & 67108863L & number14 | number10 & number9;
            number11 = number2 & 67108863L & number14 | number11 & number9;
            number8 = ((number8 & number9 | number6 & 67108863L & number14 | number << 26) & 4294967295L) + d(bytes, 16);
            number6 = ((number >> 6 | number10 << 20) & 4294967295L) + d(bytes, 20) + (number8 >> 32);
            number10 = ((number10 >> 12 | number11 << 14) & 4294967295L) + d(bytes, 24) + (number6 >> 32);
            number2 = d(bytes, 28);
            bytes = new byte[16];
            e(bytes, number8 & 4294967295L, 0);
            e(bytes, number6 & 4294967295L, 4);
            e(bytes, number10 & 4294967295L, 8);
            e(bytes, ((number11 >> 18 | (number12 & number14 | number13 & number9) << 8) & 4294967295L) + number2 + (number10 >> 32) & 4294967295L, 12);
            return bytes;
        }
    }

    public static void b(byte[] bytes, byte[] bytes2, int number) {
        int number2 = Math.min(16, bytes2.length - number);
        System.arraycopy(bytes2, number, bytes, 0, number2);
        bytes[number2] = 1;
        if (number2 != 16) {
            Arrays.fill(bytes, number2 + 1, bytes.length, (byte)0);
        }
    }

    public static long c(byte[] bytes, int number, int number2) {
        return d(bytes, number) >> number2 & 67108863L;
    }

    public static long d(byte[] bytes, int number) {
        byte octet = bytes[number];
        byte octet2 = bytes[number + 1];
        byte octet3 = bytes[number + 2];
        return ((bytes[number + 3] & 255) << 24 | octet & 255 | (octet2 & 255) << 8 | (octet3 & 255) << 16) & 4294967295L;
    }

    public static void e(byte[] bytes, long number, int number2) {
        int number3 = 0;

        while (number3 < 4) {
            bytes[number2 + number3] = (byte)(255L & number);
            number3++;
            number >>= 8;
        }
    }

    public static void f(byte[] bytes, byte[] bytes2, byte[] bytes3) throws java.security.GeneralSecurityException {
        if (!h.b(a(bytes, bytes2), bytes3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
