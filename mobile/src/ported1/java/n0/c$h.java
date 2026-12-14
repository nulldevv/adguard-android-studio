package n0;

/** IntegrationManagerImpl.kt */
public final class c$h extends kotlin.jvm.internal.r implements t7.a {
    public final n0.c e;

    public c$h(n0.c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        e3.b$b item = e3.b.l;
        C3.n item2 = n0.c.Ab();
        item2.info("Request \'react to synchronization is needed event\' is starting to process...");
        n0.c item3 = this.e;
        m3.e item4 = n0.c.yb(item3);
        n0.c item5 = this.e;
        e3.d item6 = n0.c.Fb(item5);
        e3.d$d item7 = e3.d$d.b;
        boolean flag = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
        n0.c item8 = this.e;
        n0.d item9 = n0.c.Gb(item8);
        if (item9 == null) {
            com.adguard.kit.integration.WorkState workState = com.adguard.kit.integration.WorkState.CollectiveWork;
            if (null != workState) {
                n0.b$b item10 = new n0.b$b(flag, false);
                Class type = n0.b$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
                item4.a((Object) kClass, (Object) item10);
                return;
            }
            n0.b$b item11 = new n0.b$b(flag, true);
            Class type2 = n0.b$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
            item4.a((Object) kClass2, (Object) item11);
            return;
        }
        com.adguard.kit.integration.WorkState workState2 = item9.e();
        com.adguard.kit.integration.WorkState workState3 = com.adguard.kit.integration.WorkState.CollectiveWork;
        if (workState2 != workState3) {
            n0.b$b item12 = new n0.b$b(flag, false);
            Class type3 = n0.b$b.class;
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
            item4.a((Object) kClass3, (Object) item12);
            return;
        }
        n0.b$b item13 = new n0.b$b(flag, true);
        Class type4 = n0.b$b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        item4.a((Object) kClass4, (Object) item13);
    }
}
