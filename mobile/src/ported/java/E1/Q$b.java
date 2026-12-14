package E1;

/** ProtectionSettingsStorageImpl.kt */
public final class Q$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.Q e;

    public Q$b(E1.Q item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.Q item = this.e;
        X3.c item2 = E1.Q.b(item);
        z1.o$a item3 = z1.o.j;
        a4.a item4 = new a4.a((X3.a) item3);
        Object object = item2.b(it, (X3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
