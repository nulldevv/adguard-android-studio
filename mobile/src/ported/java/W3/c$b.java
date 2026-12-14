package W3;

/** CommonRespawnConfigurator.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final W3.c e;

    public c$b(W3.c item) {
        super(2);
        this.e = item;
    }

    public final void a(v3.e item, v3.g it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.g((Object) it, "it");
        W3.c item2 = this.e;
        W3.c$b$a item3 = new W3.c$b$a(item2, item);
        Class type = l4.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (t7.a) item3);
    }

    public Object invoke(Object object, Object object2) {
        v3.e item = (v3.e) object;
        v3.g item2 = (v3.g) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
