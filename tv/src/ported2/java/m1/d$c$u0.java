package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$u0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$u0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final t4.n a() {
        y2.e item = this.e;
        Class type = A4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t4.n$c item2 = (t4.n$c) object;
        y2.e item3 = this.e;
        Class type2 = p2.M.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p2.M item4 = (p2.M) object2;
        return new t4.n(item2, item4);
    }

    public Object invoke() {
        t4.n item = this.a();
        return item;
    }
}
