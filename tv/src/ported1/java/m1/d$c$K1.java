package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$K1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$K1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final o1.d a() {
        y2.e item = this.e;
        Class type = o1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o1.e item2 = (o1.e) object;
        y2.e item3 = this.e;
        Class type2 = W0.b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        W0.b item4 = (W0.b) object2;
        y2.e item5 = this.e;
        Class type3 = a3.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        a3.c item6 = (a3.c) object3;
        return new o1.d(item2, item4, item6);
    }

    public Object invoke() {
        o1.d item = this.a();
        return item;
    }
}
