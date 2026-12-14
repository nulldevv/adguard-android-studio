package t1;

/** WidgetSettingsStorageImpl.kt */
public final class b0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.b0 e;

    public b0$a(t1.b0 item) {
        super(1);
        this.e = item;
    }

    public final java.util.Map a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.b0 item = this.e;
        a3.c item2 = t1.b0.b(item);
        e3.d$a item3 = e3.d.j;
        a3.a item4 = item3.b();
        Object object = item2.a(it, item4);
        return (java.util.Map) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.Map map = this.a(text);
        return map;
    }
}
