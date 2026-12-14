package O;

/** ConflictCaseSettingsImpExData.kt */
public final class b$a implements a3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        O.b item2 = this.b(item);
        return item2;
    }

    public O.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.ShownNotificationUniqueIds;
        String text = item.getIdentifier();
        O.b$a$a item2 = O.b$a$a.e;
        java.util.List list = view.m(text, (kotlin.jvm.functions.Function1) item2);
        if (list == null) {
            return new O.b((java.util.Set) null);
        }
        java.util.List list2 = n6.q.j0((Iterable) list);
        if (list2 == null) {
            return new O.b((java.util.Set) null);
        }
        java.util.Set set = n6.q.d1((Iterable) list2);
        return new O.b(set);
    }

    public final O.b c() {
        return new O.b((java.util.Set) null);
    }
}
