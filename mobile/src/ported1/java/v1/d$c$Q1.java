package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$Q1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;

    public d$c$Q1(v3.e item) {
        super(0);
        this.e = item;
    }

    public final com.adguard.android.management.ApplicationLifecycleManager a() {
        v3.e item = this.e;
        Class type = m3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        m3.e item2 = (m3.e) object;
        v3.e item3 = this.e;
        Class type2 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        m3.N item4 = (m3.N) object2;
        return new com.adguard.android.management.ApplicationLifecycleManager(item2, item4);
    }

    public Object invoke() {
        com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager = this.a();
        return applicationLifecycleManager;
    }
}
