package A2;

/** ByteArrayExtensions.kt */
public final class d {
    private d() {}

    public static final boolean a(byte[] array) {
        boolean flag = A2.d.b(array);
        return (flag ^ true);
    }

    public static final boolean b(byte[] array) {
        if (array == null) {
            return true;
        }
        int length = array.length;
        if (length != 0) {
            return false;
        }
        return true;
    }

    public static final byte[] c(byte[] array) {
        boolean flag = A2.d.a(array);
        if (!flag) {
            return null;
        }
        return array;
    }
}
