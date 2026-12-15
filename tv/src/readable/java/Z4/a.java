package Z4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

/** ChaCha20Util.java */
public final class a {
    private a() {}

    public static final int[] a = e(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    public static void a(int[] indices, int number, int number2, int number3, int number4) {
        int number5 = indices[number] + indices[number2];
        indices[number] = number5;
        number5 = b(number5 ^ indices[number4], 16);
        indices[number4] = number5;
        number5 = indices[number3] + number5;
        indices[number3] = number5;
        number5 = b(indices[number2] ^ number5, 12);
        indices[number2] = number5;
        number5 = indices[number] + number5;
        indices[number] = number5;
        number = b(indices[number4] ^ number5, 8);
        indices[number4] = number;
        number = indices[number3] + number;
        indices[number3] = number;
        indices[number2] = b(indices[number2] ^ number, 7);
    }

    public static int b(int number, int number2) {
        return number >>> -number2 | number << number2;
    }

    public static void c(int[] indices, int[] indices2) {
        int[] indices3 = a;
        System.arraycopy(indices3, 0, indices, 0, indices3.length);
        System.arraycopy(indices2, 0, indices, indices3.length, 8);
    }

    public static void d(int[] indices) {
        for (int index = 0; index < 10; index++) {
            a(indices, 0, 4, 8, 12);
            a(indices, 1, 5, 9, 13);
            a(indices, 2, 6, 10, 14);
            a(indices, 3, 7, 11, 15);
            a(indices, 0, 5, 10, 15);
            a(indices, 1, 6, 11, 12);
            a(indices, 2, 7, 8, 13);
            a(indices, 3, 4, 9, 14);
        }
    }

    public static int[] e(byte[] bytes) {
        IntBuffer intBuffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] indices = new int[intBuffer.remaining()];
        intBuffer.get(indices);
        return indices;
    }
}
