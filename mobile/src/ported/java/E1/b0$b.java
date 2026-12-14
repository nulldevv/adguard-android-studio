package E1;

/** WidgetSettingsStorageImpl.kt */
public final class b0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.b0 e;

    public b0$b(E1.b0 item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.Map map) {
        kotlin.jvm.internal.p.g((Object) map, "map");
        E1.b0 item = this.e;
        X3.c item2 = E1.b0.c(item);
        b4.e$a item3 = b4.e.i;
        X3.b item4 = item3.a(map);
        return item2.c(item4);
    }

    public Object invoke(Object object) {
        java.util.Map map = (java.util.Map) object;
        String text = this.a(map);
        return text;
    }
}
