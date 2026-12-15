package m5;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/** Bytes.java */
public final class h {
    private h() {}

    public static byte[] a(byte[]... value) throws java.security.GeneralSecurityException {
        int number = value.length;
        int number2 = 0;

        int number3;
        for (number3 = 0; number2 < number; number2++) {
            byte[] bytes = value[number2];
            if (number3 > Integer.MAX_VALUE - bytes.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }

            number3 += bytes.length;
        }

        byte[] bytes2 = new byte[number3];
        number = value.length;
        number2 = 0;

        for (int index = 0; number2 < number; number2++) {
            byte[] bytes3 = value[number2];
            System.arraycopy(bytes3, 0, bytes2, index, bytes3.length);
            index += bytes3.length;
        }

        return bytes2;
    }

    public static final boolean b(byte[] bytes, byte[] bytes2) {
        return MessageDigest.isEqual(bytes, bytes2);
    }

    public static final void c(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int number) {
        if (number >= 0 && byteBuffer2.remaining() >= number && byteBuffer3.remaining() >= number && byteBuffer.remaining() >= number) {
            for (int index = 0; index < number; index++) {
                byteBuffer.put((byte)(byteBuffer2.get() ^ byteBuffer3.get()));
            }
        } else {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
    }

    public static final byte[] d(byte[] bytes, int number, byte[] bytes2, int number2, int number3) {
        if (number3 >= 0 && bytes.length - number3 >= number && bytes2.length - number3 >= number2) {
            byte[] bytes3 = new byte[number3];

            for (int index = 0; index < number3; index++) {
                bytes3[index] = (byte)(bytes[index + number] ^ bytes2[index + number2]);
            }

            return bytes3;
        } else {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
    }

    public static final byte[] e(byte[] bytes, byte[] bytes2) {
        if (bytes.length == bytes2.length) {
            return d(bytes, 0, bytes2, 0, bytes.length);
        } else {
            throw new IllegalArgumentException("The lengths of x and y should match.");
        }
    }

    public static final byte[] f(byte[] bytes, byte[] bytes2) {
        if (bytes.length < bytes2.length) {
            throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
        } else {
            int number = bytes.length;
            int number2 = bytes2.length;
            bytes = Arrays.copyOf(bytes, bytes.length);

            for (int index = 0; index < bytes2.length; index++) {
                int number3 = number - number2 + index;
                bytes[number3] ^= bytes2[index];
            }

            return bytes;
        }
    }
}
