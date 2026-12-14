package i0;

/** IntegrationManagerImpl.kt */
public final class d$j extends kotlin.jvm.internal.r implements B6.a {
    public final i0.d e;
    public final boolean i;

    public d$j(i0.d item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        j2.b$b item = j2.b.l;
        F2.n item2 = i0.d.j2();
        item2.info("Request \'set integration state\' is starting to process...");
        i0.d item3 = this.e;
        t1.D item4 = i0.d.k2(item3);
        boolean flag = this.i;
        Boolean item5 = Boolean.valueOf(flag);
        item4.a(item5);
        i0.d item6 = this.e;
        t1.D item7 = i0.d.k2(item6);
        long value = System.currentTimeMillis();
        Long item8 = Long.valueOf(value);
        item7.d(item8);
        i0.d item9 = this.e;
        p2.e item10 = i0.d.h2(item9);
        i0.d item11 = this.e;
        j2.d item12 = i0.d.o2(item11);
        j2.d$d item13 = j2.d$d.b;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item12, (Object) item13);
        i0.d item14 = this.e;
        i0.e item15 = i0.d.p2(item14);
        if (item15 == null) {
            com.adguard.kit.integration.WorkState workState = com.adguard.kit.integration.WorkState.CollectiveWork;
            if (null != workState) {
                i0.c$b item16 = new i0.c$b(flag2, false);
                Class type = i0.c$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                item10.b((Object) kClass, (Object) item16);
                return;
            }
            i0.c$b item17 = new i0.c$b(flag2, true);
            Class type2 = i0.c$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
            item10.b((Object) kClass2, (Object) item17);
            return;
        }
        com.adguard.kit.integration.WorkState workState2 = item15.e();
        com.adguard.kit.integration.WorkState workState3 = com.adguard.kit.integration.WorkState.CollectiveWork;
        if (workState2 != workState3) {
            i0.c$b item18 = new i0.c$b(flag2, false);
            Class type3 = i0.c$b.class;
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
            item10.b((Object) kClass3, (Object) item18);
            return;
        }
        i0.c$b item19 = new i0.c$b(flag2, true);
        Class type4 = i0.c$b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        item10.b((Object) kClass4, (Object) item19);
    }
}
