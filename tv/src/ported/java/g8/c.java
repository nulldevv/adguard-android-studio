package g8;

/** Mutex.kt */
public final class c {
    public static final c8.F a;
    public static final c8.F b;

    private c() {}

    static {
        c8.F item = new c8.F("NO_OWNER");
        a = item;
        c8.F item2 = new c8.F("ALREADY_LOCKED_BY_OWNER");
        b = item2;
    }

    public static final g8.a a(boolean flag) {
        g8.b item = new g8.b(flag);
        return item;
    }

    public static g8.a b(boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return g8.c.a(flag);
        }
        return g8.c.a(false);
    }

    public static final c8.F c() {
        return g8.c.a;
    }
}
