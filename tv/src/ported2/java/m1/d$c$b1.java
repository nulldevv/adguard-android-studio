package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$b1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$b1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final t1.i a() {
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
        t1.j item5 = new t1.j(item2, item4);
        return item5;
    }

    public Object invoke() {
        t1.i item = this.a();
        return item;
    }
}
