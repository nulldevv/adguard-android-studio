package j9;

/** Validate.java */
public final class d {
    private d() {}

    public static void a(String text) {
        throw new IllegalArgumentException(text);
    }

    public static void b(boolean flag) {
        if (flag) {
            throw new IllegalArgumentException("Must be false");
        }
    }

    public static void c(boolean flag, String text) {
        if (flag) {
            throw new IllegalArgumentException(text);
        }
    }

    public static void d(boolean flag) {
        if (!flag) {
            throw new IllegalArgumentException("Must be true");
        }
    }

    public static void e(boolean flag, String text) {
        if (!flag) {
            throw new IllegalArgumentException(text);
        }
    }

    public static void f(Object[] items) {
        g(items, "Array must not contain any null objects");
    }

    public static void g(Object[] items, String text) {
        int number = items.length;

        for (int index = 0; index < number; index++) {
            if (items[index] == null) {
                throw new IllegalArgumentException(text);
            }
        }
    }

    public static void h(String text) {
        if (text == null || text.length() == 0) {
            throw new IllegalArgumentException("String must not be empty");
        }
    }

    public static void i(String text, String text2) {
        if (text == null || text.length() == 0) {
            throw new IllegalArgumentException(text2);
        }
    }

    public static void j(Object value) {
        if (value == null) {
            throw new IllegalArgumentException("Object must not be null");
        }
    }

    public static void k(Object value, String text) {
        if (value == null) {
            throw new IllegalArgumentException(text);
        }
    }
}
