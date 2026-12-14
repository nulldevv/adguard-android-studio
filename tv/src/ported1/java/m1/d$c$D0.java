package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$D0 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;
    public final y2.e i;

    public d$c$D0(y2.g item, y2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final com.adguard.android.service.WatchdogService$a a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        y2.e item2 = this.i;
        Class type = N0.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.b((Object) kClass, (String) null);
        N0.g item3 = (N0.g) object;
        y2.e item4 = this.i;
        Class type2 = U0.a.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item4.b((Object) kClass2, (String) null);
        U0.a item5 = (U0.a) object2;
        y2.e item6 = this.i;
        Class type3 = p2.e.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item6.b((Object) kClass3, (String) null);
        p2.e item7 = (p2.e) object3;
        return new com.adguard.android.service.WatchdogService$a(context, item3, item5, item7);
    }

    public Object invoke() {
        com.adguard.android.service.WatchdogService$a item = this.a();
        return item;
    }
}
