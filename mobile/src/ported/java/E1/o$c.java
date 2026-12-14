package E1;

/** ExtensionsSettingsStorageImpl.kt */
public final class o$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.o e;

    public o$c(E1.o item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.o item = this.e;
        X3.c item2 = E1.o.f(item);
        z1.g$a item3 = z1.g.n;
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
