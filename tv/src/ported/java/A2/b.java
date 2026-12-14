package A2;

/** BooleanExtensions.kt */
public final class b {
    private b() {}

    public static final Boolean a(boolean flag) {
        if (!flag) {
            return Boolean.valueOf(flag);
        }
        return null;
    }

    public static final Boolean b(boolean flag) {
        if (!flag) {
            return null;
        }
        Boolean item = Boolean.valueOf(flag);
        return item;
    }
}
