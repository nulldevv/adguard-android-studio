package o1;

/** CompaniesDataProvider.kt */
public final class d$d extends kotlin.jvm.internal.r implements B6.a {
    public static final o1.d$d e;

    static {
        o1.d$d item = new o1.d$d();
        e = item;
    }

    public d$d() {
        super(0);
    }

    public final java.util.HashSet a() {
        t4.b item = t4.b.a;
        java.util.List list = t4.b.f(item, "/preset/public_suffix_list.dat", false, 2, (Object) null);
        if (list == null) {
            return null;
        }
        return n6.q.X0((Iterable) list);
    }

    public Object invoke() {
        java.util.HashSet hashSet = this.a();
        return hashSet;
    }
}
