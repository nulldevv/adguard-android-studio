package E1;

/** UiSettingsStorageImpl.kt */
public final class X$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.X e;

    public X$g(E1.X item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List listValue) {
        kotlin.jvm.internal.p.g((Object) listValue, "listValue");
        E1.X item = this.e;
        X3.c item2 = E1.X.a(item);
        E1.X$g$a item3 = new E1.X$g$a(listValue);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
