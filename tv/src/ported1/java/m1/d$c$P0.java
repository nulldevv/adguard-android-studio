package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$P0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final m1.d i;

    public d$c$P0(y2.e item, m1.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final t1.B a() {
        y2.e item = this.e;
        Class type = r3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        r3.b item2 = (r3.b) object;
        m1.d item3 = this.i;
        y2.e item4 = this.e;
        r3.b item5 = m1.d.D(item3, item4, "encrypted-certificates");
        y2.e item6 = this.e;
        Class type2 = a3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item6.b((Object) kClass2, (String) null);
        a3.c item7 = (a3.c) object2;
        t1.C item8 = new t1.C(item2, item5, item7);
        return item8;
    }

    public Object invoke() {
        t1.B item = this.a();
        return item;
    }
}
