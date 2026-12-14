package E1;

/** UiSettingsStorageImpl.kt */
public final class X$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.X e;

    public X$j(E1.X item) {
        super(1);
        this.e = item;
    }

    public final z1.r a(String jsonString) {
        kotlin.jvm.internal.p.g((Object) jsonString, "jsonString");
        E1.X item = this.e;
        X3.c item2 = E1.X.a(item);
        z1.r$a item3 = z1.r.j;
        Object object = item2.b(jsonString, (X3.a) item3);
        return (z1.r) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        z1.r item = this.a(text);
        return item;
    }
}
