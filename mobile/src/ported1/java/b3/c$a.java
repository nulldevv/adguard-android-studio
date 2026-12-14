package b3;

/** AppRespawnConfigurator.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final b3.c$a e;

    static {
        b3.c$a item = new b3.c$a();
        e = item;
    }

    public c$a() {
        super(2);
    }

    public final void a(v3.e item, v3.g it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.g((Object) it, "it");
        b3.c$a$a item2 = b3.c$a$a.e;
        Class type = D1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (t7.a) item2);
        b3.c$a$b item3 = b3.c$a$b.e;
        Class type2 = D1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        item.a((Object) kClass2, (t7.a) item3);
    }

    public Object invoke(Object object, Object object2) {
        v3.e item = (v3.e) object;
        v3.g item2 = (v3.g) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
