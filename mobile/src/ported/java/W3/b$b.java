package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final W3.b$b e;

    static {
        W3.b$b item = new W3.b$b();
        e = item;
    }

    public b$b() {
        super(2);
    }

    public final void a(v3.e item, v3.g it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.g((Object) it, "it");
        W3.b$b$a item2 = new W3.b$b$a(item);
        Class type = D5.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (t7.a) item2);
        W3.b$b$b item3 = new W3.b$b$b(item);
        Class type2 = D5.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        item.a((Object) kClass2, (t7.a) item3);
        W3.b$b$c item4 = new W3.b$b$c(item);
        Class type3 = D5.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        item.a((Object) kClass3, (t7.a) item4);
    }

    public Object invoke(Object object, Object object2) {
        v3.e item = (v3.e) object;
        v3.g item2 = (v3.g) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
