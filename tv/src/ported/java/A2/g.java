package A2;

/** CollectionExtensions.kt */
public final class g {
    private g() {}

    public static final boolean a(java.util.Collection collection) {
        kotlin.jvm.internal.p.f((Object) collection, "<this>");
        boolean flag = collection.isEmpty();
        return (flag ^ true);
    }

    public static final java.util.Collection b(java.util.Collection collection) {
        if (collection == null) {
            return null;
        }
        boolean flag = collection.isEmpty();
        if (!flag) {
            return collection;
        }
        return null;
    }
}
