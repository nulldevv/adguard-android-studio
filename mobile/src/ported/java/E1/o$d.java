package E1;

/** ExtensionsSettingsStorageImpl.kt */
public final class o$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.o e;

    public o$d(E1.o item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List items) {
        kotlin.jvm.internal.p.g((Object) items, "items");
        E1.o item = this.e;
        X3.c item2 = E1.o.f(item);
        a4.b item3 = new a4.b(items);
        return item2.c((X3.b) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
