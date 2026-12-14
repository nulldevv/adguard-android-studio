package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$o0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$o0(y2.e item) {
        super(0);
        this.e = item;
    }

    public final h.e a() {
        y2.e item = this.e;
        Class type = t1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        t1.e item2 = (t1.e) object;
        y2.e item3 = this.e;
        Class type2 = T2.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        T2.a item4 = (T2.a) object2;
        y2.e item5 = this.e;
        Class type3 = p2.M.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        p2.M item6 = (p2.M) object3;
        return new h.e(item2, item4, item6);
    }

    public Object invoke() {
        h.e item = this.a();
        return item;
    }
}
