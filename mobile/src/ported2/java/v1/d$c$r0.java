package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$r0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$r0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final T4.b a() {
        v3.e item = this.e;
        Class type = G0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        G0.c item2 = (G0.c) object;
        v3.e item3 = this.e;
        Class type2 = H.x.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        H.x item4 = (H.x) object2;
        v3.e item5 = this.e;
        Class type3 = C2.c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        C2.c item6 = (C2.c) object3;
        v3.e item7 = this.e;
        Class type4 = m3.e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        m3.e item8 = (m3.e) object4;
        v3.e item9 = this.e;
        Class type5 = D2.a.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        D2.a item10 = (D2.a) object5;
        C2.f item11 = new C2.f(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        T4.b item = this.a();
        return item;
    }
}
