package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$q extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$q(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final k1.a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = E.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        E.d item3 = (E.d) object;
        v3.e item4 = this.i;
        Class type2 = E.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        E.f item5 = (E.f) object2;
        v3.e item6 = this.i;
        Class type3 = p0.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        p0.a item7 = (p0.a) object3;
        v3.e item8 = this.i;
        Class type4 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        com.adguard.android.management.filtering.a item9 = (com.adguard.android.management.filtering.a) object4;
        v3.e item10 = this.i;
        Class type5 = y.c.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        y.c item11 = (y.c) object5;
        v3.e item12 = this.i;
        Class type6 = m3.N.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.H.b(type6);
        Object object6 = item12.b((Object) kClass6, (String) null);
        m3.N item13 = (m3.N) object6;
        k1.a item14 = new k1.a(context, item3, item5, item7, item9, item11, item13);
        return item14;
    }

    public Object invoke() {
        k1.a item = this.a();
        return item;
    }
}
