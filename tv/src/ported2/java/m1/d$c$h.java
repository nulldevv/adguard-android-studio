package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$h extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$h(y2.e item) {
        super(0);
        this.e = item;
    }

    public final N2.c a() {
        y2.e item = this.e;
        Class type = z.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        N2.g item2 = (N2.g) object;
        y2.e item3 = this.e;
        Class type2 = z.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        N2.g item4 = (N2.g) object2;
        return new N2.c((N2.g) null, item2, item4, 5);
    }

    public Object invoke() {
        N2.c item = this.a();
        return item;
    }
}
