package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$g1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$g1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final H3.f a() {
        v3.e item = this.e;
        Class type = o4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o4.b item2 = (o4.b) object;
        v3.e item3 = this.e;
        Class type2 = X3.c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        X3.c item4 = (X3.c) object2;
        v3.e item5 = this.e;
        Class type3 = D1.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        D1.e item6 = (D1.e) object3;
        v3.e item7 = this.e;
        Class type4 = H3.b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        H3.b item8 = (H3.b) object4;
        E1.k item9 = new E1.k(item2, item4, item6, item8);
        return item9;
    }

    public Object invoke() {
        H3.f item = this.a();
        return item;
    }
}
