package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$e extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$e(y2.e item) {
        super(0);
        this.e = item;
    }

    public final N2.b a() {
        y2.e item = this.e;
        Class type = N2.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        N2.c item2 = (N2.c) object;
        y2.e item3 = this.e;
        Class type2 = N2.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        N2.e item4 = (N2.e) object2;
        return new N2.b(item2, item4);
    }

    public Object invoke() {
        N2.b item = this.a();
        return item;
    }
}
