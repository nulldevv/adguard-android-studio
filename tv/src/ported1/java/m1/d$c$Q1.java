package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$Q1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public d$c$Q1(y2.e item) {
        super(0);
        this.e = item;
    }

    public final com.adguard.android.management.ApplicationLifecycleManager a() {
        y2.e item = this.e;
        Class type = p2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        p2.e item2 = (p2.e) object;
        y2.e item3 = this.e;
        Class type2 = p2.M.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        p2.M item4 = (p2.M) object2;
        return new com.adguard.android.management.ApplicationLifecycleManager(item2, item4);
    }

    public Object invoke() {
        com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager = this.a();
        return applicationLifecycleManager;
    }
}
