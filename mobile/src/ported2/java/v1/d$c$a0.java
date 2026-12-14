package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$a0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$a0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final Y0.c a() {
        v3.e item = this.e;
        Class type = E1.P.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        E1.P item2 = (E1.P) object;
        v3.e item3 = this.e;
        Class type2 = a1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        a1.a item4 = (a1.a) object2;
        v3.e item5 = this.e;
        Class type3 = Y0.d.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        Y0.d item6 = (Y0.d) object3;
        v3.e item7 = this.e;
        Class type4 = m3.e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        m3.e item8 = (m3.e) object4;
        v3.e item9 = this.e;
        Class type5 = m3.N.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        m3.N item10 = (m3.N) object5;
        Y0.f item11 = new Y0.f(item2, item4, item6, item8, item10);
        return item11;
    }

    public Object invoke() {
        Y0.c item = this.a();
        return item;
    }
}
