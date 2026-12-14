package t1;

/** UiSettingsStorageImpl.kt */
public final class X$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.X e;

    public X$b(t1.X item) {
        super(1);
        this.e = item;
    }

    public final o1.b a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.X item = this.e;
        a3.c item2 = t1.X.E(item);
        o1.b$a item3 = o1.b.i;
        Object object = item2.a(it, (a3.a) item3);
        return (o1.b) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        o1.b item = this.a(text);
        return item;
    }
}
