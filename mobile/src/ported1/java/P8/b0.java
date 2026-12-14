package P8;

/** EventLoop.common.kt */
public final class b0 {
    public static final U8.F a;
    public static final U8.F b;

    private b0() {}

    static {
        U8.F item = new U8.F("REMOVED_TASK");
        a = item;
        U8.F item2 = new U8.F("CLOSED_EMPTY");
        b = item2;
    }

    public static final U8.F a() {
        return P8.b0.b;
    }

    public static final U8.F b() {
        return P8.b0.a;
    }
}
