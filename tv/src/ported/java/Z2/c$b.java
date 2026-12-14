package Z2;

/** CommonRespawnConfigurator.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final Z2.c e;

    public c$b(Z2.c item) {
        super(2);
        this.e = item;
    }

    public final void a(y2.e item, y2.g it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.f((Object) it, "it");
        Z2.c item2 = this.e;
        Z2.c$b$a item3 = new Z2.c$b$a(item2, item);
        Class type = o3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item.a((Object) kClass, (B6.a) item3);
    }

    public Object invoke(Object object, Object object2) {
        y2.e item = (y2.e) object;
        y2.g item2 = (y2.g) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
