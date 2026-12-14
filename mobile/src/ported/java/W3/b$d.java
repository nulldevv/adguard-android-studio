package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final m3.e e;

    public b$d(m3.e item) {
        super(1);
        this.e = item;
    }

    public final void a(e4.c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        m3.e item = this.e;
        e4.b item2 = new e4.b(it);
        Class type = e4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }

    public Object invoke(Object object) {
        e4.c item = (e4.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
