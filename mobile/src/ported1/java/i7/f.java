package i7;

/** Comparisons.kt */
public final class f implements java.util.Comparator {
    public static final i7.f e;

    static {
        i7.f item = new i7.f();
        e = item;
    }

    public f() {}

    public int a(Comparable a, Comparable b) {
        kotlin.jvm.internal.p.g((Object) a, "a");
        kotlin.jvm.internal.p.g((Object) b, "b");
        return a.compareTo((Object) b);
    }

    public int compare(Object object, Object object2) {
        Comparable comparable = (Comparable) object;
        Comparable comparable2 = (Comparable) object2;
        return this.a(comparable, comparable2);
    }

    public final java.util.Comparator reversed() {
        i7.g item = i7.g.e;
        return item;
    }
}
