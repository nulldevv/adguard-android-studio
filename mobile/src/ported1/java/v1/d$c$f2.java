package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$f2 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$f2(v3.e item) {
        super(0);
        this.e = item;
    }

    public final v.a a() {
        v3.e item = this.e;
        Class type = E1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.e item2 = (E1.e) object;
        v3.e item3 = this.e;
        Class type2 = D1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        D1.a item4 = (D1.a) object2;
        return new v.a(item2, item4);
    }

    public Object invoke() {
        v.a item = this.a();
        return item;
    }
}
