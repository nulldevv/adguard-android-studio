package E1;

/** FilteringPermissionsStorageImpl.kt */
public final class q implements E1.p {
    public final o4.b a;
    public final X3.c b;
    public java.util.List c;

    public q(o4.b prefsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final X3.c c(E1.q item) {
        return item.b;
    }

    public java.util.List a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.FilteringPermissionsList;
        java.util.List list = this.c;
        E1.q$a item3 = new E1.q$a(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void b(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.FilteringPermissionsList;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.q$b item3 = new E1.q$b(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }
}
