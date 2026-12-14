package q6;

/** Comparisons.kt */
public final class f implements java.util.Comparator {
    public static final q6.f e;

    static {
        q6.f item = new q6.f();
        e = item;
    }

    public f() {}

    public int a(Comparable a, Comparable b) {
        kotlin.jvm.internal.p.f((Object) a, "a");
        kotlin.jvm.internal.p.f((Object) b, "b");
        return a.compareTo((Object) b);
    }

    public int compare(Object object, Object object2) {
        Comparable comparable = (Comparable) object;
        Comparable comparable2 = (Comparable) object2;
        return this.a(comparable, comparable2);
    }

    public final java.util.Comparator reversed() {
        q6.g item = q6.g.e;
        return item;
    }
}
