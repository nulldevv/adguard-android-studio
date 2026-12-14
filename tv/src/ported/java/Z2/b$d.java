package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p2.e e;

    public b$d(p2.e item) {
        super(1);
        this.e = item;
    }

    public final void a(h3.c it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        p2.e item = this.e;
        h3.b item2 = new h3.b(it);
        Class type = h3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item.b((Object) kClass, (Object) item2);
    }

    public Object invoke(Object object) {
        h3.c item = (h3.c) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
