package g2;

/** AppRespawnConfigurator.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final g2.c$a e;

    static {
        g2.c$a item = new g2.c$a();
        e = item;
    }

    public c$a() {
        super(2);
    }

    public final void a(y2.e item, y2.g it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.f((Object) it, "it");
        g2.c$a$a item2 = g2.c$a$a.e;
        Class type = s1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item.a((Object) kClass, (B6.a) item2);
        g2.c$a$b item3 = g2.c$a$b.e;
        Class type2 = s1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        item.a((Object) kClass2, (B6.a) item3);
    }

    public Object invoke(Object object, Object object2) {
        y2.e item = (y2.e) object;
        y2.g item2 = (y2.g) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
