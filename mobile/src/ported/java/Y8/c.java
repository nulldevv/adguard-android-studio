package Y8;

/** Mutex.kt */
public final class c {
    public static final U8.F a;
    public static final U8.F b;

    private c() {}

    static {
        U8.F item = new U8.F("NO_OWNER");
        a = item;
        U8.F item2 = new U8.F("ALREADY_LOCKED_BY_OWNER");
        b = item2;
    }

    public static final Y8.a a(boolean flag) {
        Y8.b item = new Y8.b(flag);
        return item;
    }

    public static Y8.a b(boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return Y8.c.a(flag);
        }
        return Y8.c.a(false);
    }

    public static final U8.F c() {
        return Y8.c.a;
    }
}
