package l6;

import java.util.Arrays;

/** AesUtil.java */
public final class a {
    private a() {}

    public static byte[] a(byte[] bytes) {
        if (bytes.length < 16) {
            byte[] bytes2 = Arrays.copyOf(bytes, 16);
            bytes2[bytes.length] = -128;
            return bytes2;
        } else {
            throw new IllegalArgumentException("x must be smaller than a block.");
        }
    }

    public static byte[] b(byte[] bytes) {
        if (bytes.length == 16) {
            byte[] bytes2 = new byte[16];

            for (int index = 0; index < 16; index++) {
                byte octet = (byte)(bytes[index] << 1 & 254);
                bytes2[index] = octet;
                if (index < 15) {
                    bytes2[index] = (byte)((byte)(bytes[index + 1] >> 7 & 1) | octet);
                }
            }

            byte octet2 = bytes2[15];
            bytes2[15] = (byte)((byte)(bytes[0] >> 7 & 135) ^ octet2);
            return bytes2;
        } else {
            throw new IllegalArgumentException("value must be a block.");
        }
    }
}
