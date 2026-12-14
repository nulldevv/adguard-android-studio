package androidx.core.util;

/** ObjectsCompat.java */
public class ObjectsCompat {
    private ObjectsCompat() {}

    public static boolean equals(Object object, Object object2) {
        return java.util.Objects.equals(object, object2);
    }

    public static int hash(Object[] array) {
        return java.util.Objects.hash(array);
    }

    public static int hashCode(Object object) {
        if (object == null) {
            return 0;
        }
        int value = object.hashCode();
        return value;
    }

    public static Object requireNonNull(Object object) {
        object.getClass();
        return object;
    }

    public static Object requireNonNull(Object object, String text) {
        if (object == null) {
            NullPointerException nullPointerException = new NullPointerException(text);
            throw nullPointerException;
        }
        return object;
    }

    public static String toString(Object object, String text) {
        if (object == null) {
            return text;
        }
        return object.toString();
    }
}
