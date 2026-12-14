package A2;

/** AnyArrayExtensions.kt */
public final class a {
    private a() {}

    public static final Long a(Object[] array, int value) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        Object object = n6.i.O(array, value);
        boolean flag = object instanceof Long;
        if (!flag) {
            return null;
        }
        Long item = (Long) object;
        return item;
    }

    public static final String b(Object[] array, int value) {
        kotlin.jvm.internal.p.f((Object) array, "<this>");
        Object object = n6.i.O(array, value);
        boolean flag = object instanceof String;
        if (!flag) {
            return null;
        }
        String text = (String) object;
        return text;
    }
}
