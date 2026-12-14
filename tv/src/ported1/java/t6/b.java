package t6;

/** boxing.kt */
public final class b {
    private b() {}

    public static final Boolean a(boolean flag) {
        return Boolean.valueOf(flag);
    }

    public static final Integer b(int value) {
        return new Integer(value);
    }
}
