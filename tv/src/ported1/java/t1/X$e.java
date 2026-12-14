package t1;

/** UiSettingsStorageImpl.kt */
public final class X$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.X e;

    public X$e(t1.X item) {
        super(1);
        this.e = item;
    }

    public final o1.j a(String jsonString) {
        kotlin.jvm.internal.p.f((Object) jsonString, "jsonString");
        t1.X item = this.e;
        a3.c item2 = t1.X.E(item);
        o1.j$a item3 = o1.j.j;
        Object object = item2.a(jsonString, (a3.a) item3);
        return (o1.j) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        o1.j item = this.a(text);
        return item;
    }
}
