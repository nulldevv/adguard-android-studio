package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$c0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$c0(v3.e item) {
        super(0);
        this.e = item;
    }

    public final D.i a() {
        v3.e item = this.e;
        Class type = k1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        k1.d item2 = (k1.d) object;
        v3.e item3 = this.e;
        Class type2 = m3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.e item4 = (m3.e) object2;
        v3.e item5 = this.e;
        Class type3 = a1.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        a1.a item6 = (a1.a) object3;
        v3.e item7 = this.e;
        Class type4 = m3.N.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        m3.N item8 = (m3.N) object4;
        com.adguard.android.management.filtering.c item9 = new com.adguard.android.management.filtering.c(item2, item4, item6, item8, false, 16, (kotlin.jvm.internal.h) null);
        return item9;
    }

    public Object invoke() {
        D.i item = this.a();
        return item;
    }
}
