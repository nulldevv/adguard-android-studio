package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$g1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$g1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final K2.f a() {
        y2.e item = this.e;
        Class type = r3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        r3.b item2 = (r3.b) object;
        y2.e item3 = this.e;
        Class type2 = a3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        a3.c item4 = (a3.c) object2;
        y2.e item5 = this.e;
        Class type3 = s1.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        s1.e item6 = (s1.e) object3;
        y2.e item7 = this.e;
        Class type4 = K2.b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        K2.b item8 = (K2.b) object4;
        t1.k item9 = new t1.k(item2, item4, item6, item8);
        return item9;
    }

    public Object invoke() {
        K2.f item = this.a();
        return item;
    }
}
