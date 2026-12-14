package d6;

/** InsecureNonceXChaCha20.java */
public class g extends d6.d {
    public g(byte[] array, int value) {
        super(array, value);
    }

    public static int[] g(int[] array, int[] array2) {
        int[] array3 = new int[16];
        d6.a.c(array3, array);
        int value = array2[0];
        array3[12] = value;
        int value2 = array2[1];
        array3[13] = value2;
        int value3 = array2[2];
        array3[14] = value3;
        int value4 = array2[3];
        array3[15] = value4;
        d6.a.d(array3);
        int value5 = array3[12];
        array3[4] = value5;
        int value6 = array3[13];
        array3[5] = value6;
        int value7 = array3[14];
        array3[6] = value7;
        int value8 = array3[15];
        array3[7] = value8;
        return java.util.Arrays.copyOf(array3, 8);
    }

    public int[] b(int[] array, int value) {
        int length = array.length;
        int value2 = this.e();
        int value3 = (value2 / 4);
        if (length != value3) {
            int length2 = array.length;
            int value4 = (length2 * 32);
            Integer integer = Integer.valueOf(value4);
            Object[] array2 = new Object[] {integer};
            String text = String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", array2);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int[] array3 = new int[16];
        int[] array4 = this.a;
        int[] array5 = d6.g.g(array4, array);
        d6.a.c(array3, array5);
        array3[12] = value;
        array3[13] = 0;
        int value5 = array[4];
        array3[14] = value5;
        int value6 = array[5];
        array3[15] = value6;
        return array3;
    }

    public byte[] c(byte[] array, java.nio.ByteBuffer byteBuffer) {
        return super.c(array, byteBuffer);
    }

    public void d(java.nio.ByteBuffer byteBuffer, byte[] array, byte[] array2) {
        super.d(byteBuffer, array, array2);
    }

    public int e() {
        return 24;
    }
}
