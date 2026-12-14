package S;

/** ConflictCaseSettingsImpExData.kt */
public final class c$a implements X3.a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        S.c item2 = this.b(item);
        return item2;
    }

    public S.c b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.ShownNotificationUniqueIds;
        String text = item.getIdentifier();
        S.c$a$a item2 = S.c$a$a.e;
        java.util.List list = view.m(text, (kotlin.jvm.functions.Function1) item2);
        if (list == null) {
            return new S.c((java.util.Set) null);
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        if (list2 == null) {
            return new S.c((java.util.Set) null);
        }
        java.util.Set set = f7.q.d1((Iterable) list2);
        return new S.c(set);
    }

    public final S.c c() {
        return new S.c((java.util.Set) null);
    }
}
