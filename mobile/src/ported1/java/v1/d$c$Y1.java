package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$Y1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$Y1(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final p.a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = A1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        A1.a item3 = (A1.a) object;
        v3.e item4 = this.i;
        Class type2 = com.adguard.android.management.ApplicationLifecycleManager.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager = (com.adguard.android.management.ApplicationLifecycleManager) object2;
        v3.e item5 = this.i;
        Class type3 = F3.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        F3.e item6 = (F3.e) object3;
        v3.e item7 = this.i;
        Class type4 = m3.e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        Object object4 = item7.b((Object) kClass4, (String) null);
        m3.e item8 = (m3.e) object4;
        v3.e item9 = this.i;
        Class type5 = Q3.d.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
        Object object5 = item9.b((Object) kClass5, (String) null);
        Q3.d item10 = (Q3.d) object5;
        v3.e item11 = this.i;
        Class type6 = m3.N.class;
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.H.b(type6);
        Object object6 = item11.b((Object) kClass6, (String) null);
        m3.N item12 = (m3.N) object6;
        p.a item13 = new p.a(context, item3, applicationLifecycleManager, item6, item8, item10, item12);
        return item13;
    }

    public Object invoke() {
        p.a item = this.a();
        return item;
    }
}
