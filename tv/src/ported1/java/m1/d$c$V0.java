package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$V0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$V0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final t1.P a() {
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
        Class type3 = t3.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        o3.a item6 = (o3.a) object3;
        t1.Q item7 = new t1.Q(item2, item4, item6);
        return item7;
    }

    public Object invoke() {
        t1.P item = this.a();
        return item;
    }
}
