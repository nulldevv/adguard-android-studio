package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$D extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$D(y2.e item) {
        super(0);
        this.e = item;
    }

    public final h.g a() {
        y2.e item = this.e;
        Class type = h.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        h.k item2 = (h.k) object;
        y2.e item3 = this.e;
        Class type2 = U0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        U0.a item4 = (U0.a) object2;
        h.h item5 = new h.h(item2, item4);
        return item5;
    }

    public Object invoke() {
        h.g item = this.a();
        return item;
    }
}
