package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final Z2.b$b e;

    static {
        Z2.b$b item = new Z2.b$b();
        e = item;
    }

    public b$b() {
        super(2);
    }

    public final void a(y2.e item, y2.g it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.f((Object) it, "it");
        Z2.b$b$a item2 = new Z2.b$b$a(item);
        Class type = z4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item.a((Object) kClass, (B6.a) item2);
        Z2.b$b$b item3 = new Z2.b$b$b(item);
        Class type2 = z4.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        item.a((Object) kClass2, (B6.a) item3);
        Z2.b$b$c item4 = new Z2.b$b$c(item);
        Class type3 = z4.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        item.a((Object) kClass3, (B6.a) item4);
    }

    public Object invoke(Object object, Object object2) {
        y2.e item = (y2.e) object;
        y2.g item2 = (y2.g) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
