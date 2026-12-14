package x3;

/** ListExtensions.kt */
public final class n {
    private n() {}

    public static final Object a(java.util.List list, int value) {
        kotlin.jvm.internal.p.g((Object) list, "<this>");
        if (value < 0) {
            return null;
        }
        int value2 = list.size();
        if (value >= value2) {
            return null;
        }
        Object object = list.get(value);
        return object;
    }
}
