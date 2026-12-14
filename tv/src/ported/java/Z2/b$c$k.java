package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$c$k extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public b$c$k(y2.e item) {
        super(0);
        this.e = item;
    }

    public final I3.k a() {
        y2.e item = this.e;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p2.e item2 = (p2.e) object;
        y2.e item3 = this.e;
        Class type2 = t4.t.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        t4.t item4 = (t4.t) object2;
        y2.e item5 = this.e;
        Class type3 = p2.M.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        p2.M item6 = (p2.M) object3;
        return new I3.k(item2, item4, item6);
    }

    public Object invoke() {
        I3.k item = this.a();
        return item;
    }
}
