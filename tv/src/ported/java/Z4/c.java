package Z4;

/** InsecureNonceChaCha20.java */
public class c extends Z4.d {
    public c(byte[] array, int value) {
        super(array, value);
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
            String text = String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", array2);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int[] array3 = new int[16];
        int[] array4 = this.a;
        Z4.a.c(array3, array4);
        array3[12] = value;
        int length3 = array.length;
        System.arraycopy((Object) array, 0, (Object) array3, 13, length3);
        return array3;
    }

    public byte[] c(byte[] array, java.nio.ByteBuffer byteBuffer) {
        return super.c(array, byteBuffer);
    }

    public void d(java.nio.ByteBuffer byteBuffer, byte[] array, byte[] array2) {
        super.d(byteBuffer, array, array2);
    }

    public int e() {
        return 12;
    }
}
