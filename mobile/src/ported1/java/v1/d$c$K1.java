package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$K1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$K1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final z1.d a() {
        v3.e item = this.e;
        Class type = z1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        z1.e item2 = (z1.e) object;
        v3.e item3 = this.e;
        Class type2 = c1.l.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        c1.l item4 = (c1.l) object2;
        v3.e item5 = this.e;
        Class type3 = X3.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        X3.c item6 = (X3.c) object3;
        return new z1.d(item2, item4, item6);
    }

    public Object invoke() {
        z1.d item = this.a();
        return item;
    }
}
