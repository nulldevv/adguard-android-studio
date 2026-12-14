package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$g0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$g0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final com.adguard.android.management.SupportManager a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = D1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        D1.h item3 = (D1.h) object;
        v3.e item4 = this.i;
        Class type2 = A1.g.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        A1.g item5 = (A1.g) object2;
        v3.e item6 = this.i;
        Class type3 = a1.a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        a1.a item7 = (a1.a) object3;
        v3.e item8 = this.i;
        Class type4 = q0.a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item8.b((Object) kClass4, (String) null);
        q0.a item9 = (q0.a) object4;
        v3.e item10 = this.i;
        Class type5 = D1.a.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item10.b((Object) kClass5, (String) null);
        D1.a item11 = (D1.a) object5;
        v3.e item12 = this.i;
        Class type6 = F5.f.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.H.b(type6);
        Object object6 = item12.b((Object) kClass6, (String) null);
        F5.f item13 = (F5.f) object6;
        v3.e item14 = this.i;
        Class type7 = m3.e.class;
        kotlin.reflect.KClass kClass7 = kotlin.jvm.internal.H.b(type7);
        Object object7 = item14.b((Object) kClass7, (String) null);
        m3.e item15 = (m3.e) object7;
        v3.e item16 = this.i;
        Class type8 = Q3.a.class;
        kotlin.reflect.KClass kClass8 = kotlin.jvm.internal.H.b(type8);
        Object object8 = item16.b((Object) kClass8, (String) null);
        Q3.a item17 = (Q3.a) object8;
        v3.e item18 = this.i;
        Class type9 = m3.N.class;
        kotlin.reflect.KClass kClass9 = kotlin.jvm.internal.H.b(type9);
        Object object9 = item18.b((Object) kClass9, (String) null);
        m3.N item19 = (m3.N) object9;
        com.adguard.android.management.SupportManager supportManager = new com.adguard.android.management.SupportManager(context, item3, item5, item7, item9, item11, item13, item15, item17, item19);
        return supportManager;
    }

    public Object invoke() {
        com.adguard.android.management.SupportManager supportManager = this.a();
        return supportManager;
    }
}
