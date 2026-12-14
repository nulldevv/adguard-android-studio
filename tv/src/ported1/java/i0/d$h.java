package i0;

/** IntegrationManagerImpl.kt */
public final class d$h extends kotlin.jvm.internal.r implements B6.a {
    public final i0.d e;

    public d$h(i0.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        j2.b$b item = j2.b.l;
        F2.n item2 = i0.d.j2();
        item2.info("Request \'react to synchronization is needed event\' is starting to process...");
        i0.d item3 = this.e;
        p2.e item4 = i0.d.h2(item3);
        i0.d item5 = this.e;
        j2.d item6 = i0.d.o2(item5);
        j2.d$d item7 = j2.d$d.b;
        boolean flag = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
        i0.d item8 = this.e;
        i0.e item9 = i0.d.p2(item8);
        if (item9 == null) {
            com.adguard.kit.integration.WorkState workState = com.adguard.kit.integration.WorkState.CollectiveWork;
            if (null != workState) {
                i0.c$b item10 = new i0.c$b(flag, false);
                Class type = i0.c$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                item4.b((Object) kClass, (Object) item10);
                return;
            }
            i0.c$b item11 = new i0.c$b(flag, true);
            Class type2 = i0.c$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
            item4.b((Object) kClass2, (Object) item11);
            return;
        }
        com.adguard.kit.integration.WorkState workState2 = item9.e();
        com.adguard.kit.integration.WorkState workState3 = com.adguard.kit.integration.WorkState.CollectiveWork;
        if (workState2 != workState3) {
            i0.c$b item12 = new i0.c$b(flag, false);
            Class type3 = i0.c$b.class;
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
            item4.b((Object) kClass3, (Object) item12);
            return;
        }
        i0.c$b item13 = new i0.c$b(flag, true);
        Class type4 = i0.c$b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        item4.b((Object) kClass4, (Object) item13);
    }
}
