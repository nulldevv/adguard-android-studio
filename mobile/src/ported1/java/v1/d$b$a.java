package v1;

/** BaseRespawnConfigurator.kt */
public final class d$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v1.d i;

    public d$b$a(v3.e item, v1.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final h.k a() {
        v3.e item = this.e;
        Class type = p4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p4.a item2 = (p4.a) object;
        v3.e item3 = this.e;
        Class type2 = p4.d.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p4.d item4 = (p4.d) object2;
        v1.d item5 = this.i;
        C3.f item6 = v1.d.B(item5);
        return new h.k(item2, item4, item6);
    }

    public Object invoke() {
        h.k item = this.a();
        return item;
    }
}
