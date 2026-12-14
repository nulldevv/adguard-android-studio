package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$H1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$H1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final J.j a() {
        y2.e item = this.e;
        Class type = t3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t3.a item2 = (t3.a) object;
        y2.e item3 = this.e;
        Class type2 = p2.M.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p2.M item4 = (p2.M) object2;
        J.k item5 = new J.k(item2, item4);
        return item5;
    }

    public Object invoke() {
        J.j item = this.a();
        return item;
    }
}
