package t1;

/** ExtensionsSettingsStorageImpl.kt */
public final class o$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.o e;

    public o$c(t1.o item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.o item = this.e;
        a3.c item2 = t1.o.d(item);
        o1.g$a item3 = o1.g.n;
        d3.a item4 = new d3.a((a3.a) item3);
        Object object = item2.a(it, (a3.a) item4);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
