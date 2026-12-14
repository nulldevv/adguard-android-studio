package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$D0 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;
    public final v3.e i;

    public d$c$D0(v3.g item, v3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final com.adguard.android.service.WatchdogService$a a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        v3.e item2 = this.i;
        Class type = T0.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        T0.g item3 = (T0.g) object;
        v3.e item4 = this.i;
        Class type2 = a1.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        a1.a item5 = (a1.a) object2;
        v3.e item6 = this.i;
        Class type3 = m3.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        m3.e item7 = (m3.e) object3;
        return new com.adguard.android.service.WatchdogService$a(context, item3, item5, item7);
    }

    public Object invoke() {
        com.adguard.android.service.WatchdogService$a item = this.a();
        return item;
    }
}
