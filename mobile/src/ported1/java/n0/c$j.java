package n0;

/** IntegrationManagerImpl.kt */
public final class c$j extends kotlin.jvm.internal.r implements t7.a {
    public final n0.c e;
    public final boolean i;

    public c$j(n0.c item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        e3.b$b item = e3.b.l;
        C3.n item2 = n0.c.Ab();
        item2.info("Request \'set integration state\' is starting to process...");
        n0.c item3 = this.e;
        E1.D item4 = n0.c.Bb(item3);
        boolean flag = this.i;
        Boolean item5 = Boolean.valueOf(flag);
        item4.a(item5);
        n0.c item6 = this.e;
        E1.D item7 = n0.c.Bb(item6);
        long value = System.currentTimeMillis();
        Long item8 = Long.valueOf(value);
        item7.d(item8);
        n0.c item9 = this.e;
        m3.e item10 = n0.c.yb(item9);
        n0.c item11 = this.e;
        e3.d item12 = n0.c.Fb(item11);
        e3.d$d item13 = e3.d$d.b;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item12, (Object) item13);
        n0.c item14 = this.e;
        n0.d item15 = n0.c.Gb(item14);
        if (item15 == null) {
            com.adguard.kit.integration.WorkState workState = com.adguard.kit.integration.WorkState.CollectiveWork;
            if (null != workState) {
                n0.b$b item16 = new n0.b$b(flag2, false);
                Class type = n0.b$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
                item10.a((Object) kClass, (Object) item16);
                return;
            }
            n0.b$b item17 = new n0.b$b(flag2, true);
            Class type2 = n0.b$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
            item10.a((Object) kClass2, (Object) item17);
            return;
        }
        com.adguard.kit.integration.WorkState workState2 = item15.e();
        com.adguard.kit.integration.WorkState workState3 = com.adguard.kit.integration.WorkState.CollectiveWork;
        if (workState2 != workState3) {
            n0.b$b item18 = new n0.b$b(flag2, false);
            Class type3 = n0.b$b.class;
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
            item10.a((Object) kClass3, (Object) item18);
            return;
        }
        n0.b$b item19 = new n0.b$b(flag2, true);
        Class type4 = n0.b$b.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
        item10.a((Object) kClass4, (Object) item19);
    }
}
