package io.sentry.util;

/** Objects.java */
public final class p {
    private p() {}

    public static boolean a(Object object, Object object2) {
        if (object == object2) {
            return true;
        }
        if (object == null) {
            return false;
        }
        boolean flag = object.equals(object2);
        if (!flag) {
            return false;
        }
        return true;
    }

    public static int b(Object[] array) {
        return java.util.Arrays.hashCode(array);
    }

    public static Object c(Object object, String text) {
        if (object == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return object;
    }
}
