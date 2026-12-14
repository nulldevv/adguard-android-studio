package E1;

/** UiSettingsStorageImpl.kt */
public final class X$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.X e;

    public X$e(E1.X item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String json) {
        kotlin.jvm.internal.p.g((Object) json, "json");
        E1.X item = this.e;
        X3.c item2 = E1.X.a(item);
        E1.X$e$a item3 = E1.X$e$a.e;
        Object object = item2.a(json, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
