package E1;

/** UiSettingsStorageImpl.kt */
public final class X$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.X e;

    public X$c(E1.X item) {
        super(1);
        this.e = item;
    }

    public final z1.b a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.X item = this.e;
        X3.c item2 = E1.X.a(item);
        z1.b$a item3 = z1.b.i;
        Object object = item2.b(it, (X3.a) item3);
        return (z1.b) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        z1.b item = this.a(text);
        return item;
    }
}
