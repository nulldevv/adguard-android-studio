package w9;

import java.io.ByteArrayOutputStream;

/** base16.java */
public class a {
    private a() {}

    public static String a(byte[] bytes) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        for (int index = 0; index < bytes.length; index++) {
            short number = (short)(bytes[index] & 255);
            byte octet = (byte)(number >> 4);
            byte octet2 = (byte)(number & 15);
            byteArrayOutputStream.write("0123456789ABCDEF".charAt(octet));
            byteArrayOutputStream.write("0123456789ABCDEF".charAt(octet2));
        }

        return new String(byteArrayOutputStream.toByteArray());
    }
}
