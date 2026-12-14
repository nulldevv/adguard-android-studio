package ch.qos.logback.classic.spi;

public class EventArgUtil {
    public EventArgUtil() {}

    public static Object[] arrangeArguments(Object[] array) {
        return array;
    }

    public static final Throwable extractThrowable(Object[] array) {
        if (array == null) {
            return null;
        }
        int length = array.length;
        if (length != 0) {
            int length2 = array.length;
            int value = (length2 + -1);
            Object object = array[value];
            boolean flag = object instanceof Throwable;
            if (!flag) {
                return null;
            }
            return (Throwable) object;
        }
        return null;
    }

    public static boolean successfulExtraction(Throwable throwable) {
        if (throwable == null) {
            return false;
        }
        return true;
    }

    public static Object[] trimmedCopy(Object[] array) {
        if (array == null) {
            IllegalStateException illegalStateException = new IllegalStateException("non-sensical empty or null argument array");
            throw illegalStateException;
        }
        int length = array.length;
        if (length == 0) {
            IllegalStateException illegalStateException2 = new IllegalStateException("non-sensical empty or null argument array");
            throw illegalStateException2;
        }
        int length2 = array.length;
        int value = (length2 + -1);
        Object[] array2 = new Object[value];
        System.arraycopy((Object) array, 0, (Object) array2, 0, value);
        return array2;
    }
}
