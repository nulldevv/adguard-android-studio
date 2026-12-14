package q6;

/** Comparisons.kt */
public final class g implements java.util.Comparator {
    public static final q6.g e;

    static {
        q6.g item = new q6.g();
        e = item;
    }

    public g() {}

    public int a(Comparable a, Comparable b) {
        kotlin.jvm.internal.p.f((Object) a, "a");
        kotlin.jvm.internal.p.f((Object) b, "b");
        return b.compareTo((Object) a);
    }

    public int compare(Object object, Object object2) {
        Comparable comparable = (Comparable) object;
        Comparable comparable2 = (Comparable) object2;
        return this.a(comparable, comparable2);
    }

    public final java.util.Comparator reversed() {
        q6.f item = q6.f.e;
        return item;
    }
}
