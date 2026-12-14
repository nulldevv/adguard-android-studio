package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$l0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$l0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final m.d a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = k1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        k1.d item3 = (k1.d) object;
        v3.e item4 = this.i;
        Class type2 = com.adguard.android.management.filtering.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        com.adguard.android.management.filtering.a item5 = (com.adguard.android.management.filtering.a) object2;
        v3.e item6 = this.i;
        Class type3 = m.b.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        m.b item7 = (m.b) object3;
        v3.e item8 = this.i;
        Class type4 = y.c.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        y.c item9 = (y.c) object4;
        v3.e item10 = this.i;
        Class type5 = C.d.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        C.d item11 = (C.d) object5;
        m.d item12 = new m.d(context, item3, item5, item7, item9, item11);
        return item12;
    }

    public Object invoke() {
        m.d item = this.a();
        return item;
    }
}
