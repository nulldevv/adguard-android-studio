package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$f2 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$f2(y2.e item) {
        super(0);
        this.e = item;
    }

    public final t.a a() {
        y2.e item = this.e;
        Class type = t1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.e item2 = (t1.e) object;
        y2.e item3 = this.e;
        Class type2 = s1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        s1.a item4 = (s1.a) object2;
        return new t.a(item2, item4);
    }

    public Object invoke() {
        t.a item = this.a();
        return item;
    }
}
