package E1;

/** WidgetSettingsStorageImpl.kt */
public final class b0 implements E1.a0 {
    public final o4.b a;
    public final X3.c b;
    public java.util.Map c;

    public b0(o4.b prefsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final X3.c c(E1.b0 item) {
        return item.b;
    }

    public java.util.Map a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.WidgetAlpha;
        java.util.Map map = this.c;
        E1.b0$a item3 = new E1.b0$a(this);
        Object object = item.c((e4.c) item2, (Object) map, (kotlin.jvm.functions.Function1) item3);
        return (java.util.Map) object;
    }

    public void b(java.util.Map map) {
        o4.b item = this.a;
        z1.p item2 = z1.p.WidgetAlpha;
        E1.b0$b item3 = new E1.b0$b(this);
        item.i((e4.c) item2, (Object) map, (kotlin.jvm.functions.Function1) item3);
    }
}
