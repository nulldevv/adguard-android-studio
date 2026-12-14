package v1;

/** BaseRespawnConfigurator.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final v1.d e;

    public d$b(v1.d item) {
        super(2);
        this.e = item;
    }

    public final void a(v3.e item, v3.g it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.g((Object) it, "it");
        v1.d item2 = this.e;
        v1.d$b$a item3 = new v1.d$b$a(item, item2);
        Class type = h.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (t7.a) item3);
        v1.d$b$b item4 = new v1.d$b$b(item);
        Class type2 = C3.o.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        item.a((Object) kClass2, (t7.a) item4);
    }

    public Object invoke(Object object, Object object2) {
        v3.e item = (v3.e) object;
        v3.g item2 = (v3.g) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
