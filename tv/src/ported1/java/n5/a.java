package n5;

/** Bytes.java */
public final class a {
    public final byte[] a;

    public a(byte[] array, int value, int value2) {
        byte[] array2 = new byte[value2];
        this.a = array2;
        System.arraycopy((Object) array, value, (Object) array2, 0, value2);
    }

    public static n5.a a(byte[] array) {
        if (array == null) {
            NullPointerException nullPointerException = new NullPointerException("data must be non-null");
            throw nullPointerException;
        }
        int length = array.length;
        return n5.a.b(array, 0, length);
    }

    public static n5.a b(byte[] array, int value, int value2) {
        if (array == null) {
            NullPointerException nullPointerException = new NullPointerException("data must be non-null");
            throw nullPointerException;
        }
        return new n5.a(array, value, value2);
    }

    public int c() {
        byte[] array = this.a;
        return array.length;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof n5.a;
        if (flag) {
            n5.a item = (n5.a) object;
            byte[] array = item.a;
            byte[] array2 = this.a;
            return java.util.Arrays.equals(array, array2);
        }
        return false;
    }

    public int hashCode() {
        byte[] array = this.a;
        return java.util.Arrays.hashCode(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Bytes(");
        byte[] array = this.a;
        String text = m5.m.b(array);
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
