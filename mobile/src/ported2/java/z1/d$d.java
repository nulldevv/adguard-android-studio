package z1;

/** CompaniesDataProvider.kt */
public final class d$d extends kotlin.jvm.internal.r implements t7.a {
    public static final z1.d$d e;

    static {
        z1.d$d item = new z1.d$d();
        e = item;
    }

    public d$d() {
        super(0);
    }

    public final java.util.HashSet a() {
        x5.b item = x5.b.a;
        java.util.List list = x5.b.f(item, "/preset/public_suffix_list.dat", false, 2, (Object) null);
        if (list == null) {
            return null;
        }
        return f7.q.X0((Iterable) list);
    }

    public Object invoke() {
        java.util.HashSet hashSet = this.a();
        return hashSet;
    }
}
