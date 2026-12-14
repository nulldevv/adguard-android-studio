package E1;

/** WidgetSettingsStorageImpl.kt */
public final class b0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.b0 e;

    public b0$a(E1.b0 item) {
        super(1);
        this.e = item;
    }

    public final java.util.Map a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.b0 item = this.e;
        X3.c item2 = E1.b0.c(item);
        b4.d$a item3 = b4.d.j;
        X3.a item4 = item3.b();
        Object object = item2.b(it, item4);
        return (java.util.Map) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.Map map = this.a(text);
        return map;
    }
}
