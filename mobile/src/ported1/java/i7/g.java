package i7;

/** Comparisons.kt */
public final class g implements java.util.Comparator {
    public static final i7.g e;

    static {
        i7.g item = new i7.g();
        e = item;
    }

    public g() {}

    public int a(Comparable a, Comparable b) {
        kotlin.jvm.internal.p.g((Object) a, "a");
        kotlin.jvm.internal.p.g((Object) b, "b");
        return b.compareTo((Object) a);
    }

    public int compare(Object object, Object object2) {
        Comparable comparable = (Comparable) object;
        Comparable comparable2 = (Comparable) object2;
        return this.a(comparable, comparable2);
    }

    public final java.util.Comparator reversed() {
        i7.f item = i7.f.e;
        return item;
    }
}
