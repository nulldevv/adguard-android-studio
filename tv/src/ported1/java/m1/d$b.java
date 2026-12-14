package m1;

/** BaseRespawnConfigurator.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final m1.d e;

    public d$b(m1.d item) {
        super(2);
        this.e = item;
    }

    public final void a(y2.e item, y2.g it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$inflate");
        kotlin.jvm.internal.p.f((Object) it, "it");
        m1.d item2 = this.e;
        m1.d$b$a item3 = new m1.d$b$a(item, item2);
        Class type = h.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item.a((Object) kClass, (B6.a) item3);
        m1.d$b$b item4 = new m1.d$b$b(item);
        Class type2 = F2.o.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        item.a((Object) kClass2, (B6.a) item4);
    }

    public Object invoke(Object object, Object object2) {
        y2.e item = (y2.e) object;
        y2.g item2 = (y2.g) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
