package H6;

/** Range.kt */
public final class e$a {
    private e$a() {}

    public static boolean a(H6.e item, Comparable value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        Comparable comparable = item.getStart();
        int value2 = value.compareTo((Object) comparable);
        if (value2 < 0) {
            return false;
        }
        Comparable comparable2 = item.getEndInclusive();
        int value3 = value.compareTo((Object) comparable2);
        if (value3 > 0) {
            return false;
        }
        return true;
    }

    public static boolean b(H6.e item) {
        Comparable comparable = item.getStart();
        Comparable comparable2 = item.getEndInclusive();
        int value = comparable.compareTo((Object) comparable2);
        if (value <= 0) {
            return false;
        }
        return true;
    }
}
