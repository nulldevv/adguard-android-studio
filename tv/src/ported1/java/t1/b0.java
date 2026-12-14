package t1;

/** WidgetSettingsStorageImpl.kt */
public final class b0 implements t1.a0 {
    public final r3.b a;
    public final a3.c b;
    public java.util.Map c;

    public b0(r3.b prefsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final a3.c b(t1.b0 item) {
        return item.b;
    }

    public java.util.Map a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.WidgetAlpha;
        java.util.Map map = this.c;
        t1.b0$a item3 = new t1.b0$a(this);
        Object object = item.o((h3.c) item2, (Object) map, (kotlin.jvm.functions.Function1) item3);
        return (java.util.Map) object;
    }
}
