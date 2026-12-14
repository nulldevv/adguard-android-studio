package t1;

/** FilteringPermissionsStorageImpl.kt */
public final class q implements t1.p {
    public final r3.b a;
    public final a3.c b;
    public java.util.List c;

    public q(r3.b prefsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final a3.c c(t1.q item) {
        return item.b;
    }

    public java.util.List a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.FilteringPermissionsList;
        java.util.List list = this.c;
        t1.q$a item3 = new t1.q$a(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void b(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.FilteringPermissionsList;
        java.util.Collection collection = A2.g.b((java.util.Collection) list);
        t1.q$b item3 = new t1.q$b(this);
        item.s((h3.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }
}
