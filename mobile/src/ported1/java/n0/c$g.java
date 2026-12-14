package n0;

/** IntegrationManagerImpl.kt */
public final class c$g extends kotlin.jvm.internal.r implements t7.a {
    public final n0.c e;

    public c$g(n0.c item) {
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
        item2.info("Request \'react to Megazord disconnected\' is starting to process...");
        n0.c item3 = this.e;
        n0.d item4 = n0.c.Gb(item3);
        if (item4 != null) {
            return;
        }
        n0.c item5 = this.e;
        t7.a item6 = n0.c.zb(item5);
        Object object = item6.invoke();
        T0.g item7 = (T0.g) object;
        n0.d item8 = item7.r0();
        if (item8 == null) {
            return;
        }
        com.adguard.kit.integration.WorkState workState = item8.e();
        if (workState == null) {
            return;
        }
        com.adguard.kit.integration.WorkState workState2 = com.adguard.kit.integration.WorkState.CollectiveWork;
        if (workState != workState2) {
            if (0 == 0) {
                return;
            }
            n0.c item9 = this.e;
            C3.n item10 = n0.c.Ab();
            item10.info("Failed to synchronize functionality state, restarting the protection");
            t7.a item11 = n0.c.zb(item9);
            Object object2 = item11.invoke();
            T0.g item12 = (T0.g) object2;
            T0.g.T0(item12, false, 1, (Object) null);
            return;
        }
        if (workState == null) {
            return;
        }
        n0.c item13 = this.e;
        C3.n item14 = n0.c.Ab();
        item14.info("Failed to synchronize functionality state, restarting the protection");
        t7.a item15 = n0.c.zb(item13);
        Object object3 = item15.invoke();
        T0.g item16 = (T0.g) object3;
        T0.g.T0(item16, false, 1, (Object) null);
    }
}
