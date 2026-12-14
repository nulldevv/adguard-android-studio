package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$v extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$v(y2.e item) {
        super(0);
        this.e = item;
    }

    public final O1.c a() {
        y2.e item = this.e;
        Class type = T2.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        T2.a item2 = (T2.a) object;
        y2.e item3 = this.e;
        Class type2 = a3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        a3.c item4 = (a3.c) object2;
        O1.a item5 = new O1.a(item2, item4);
        return item5;
    }

    public Object invoke() {
        O1.c item = this.a();
        return item;
    }
}
