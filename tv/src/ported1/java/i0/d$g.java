package i0;

/** IntegrationManagerImpl.kt */
public final class d$g extends kotlin.jvm.internal.r implements B6.a {
    public final i0.d e;

    public d$g(i0.d item) {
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
        item2.info("Request \'react to Megazord disconnected\' is starting to process...");
        i0.d item3 = this.e;
        i0.e item4 = i0.d.p2(item3);
        if (item4 != null) {
            return;
        }
        i0.d item5 = this.e;
        B6.a item6 = i0.d.i2(item5);
        Object object = item6.invoke();
        N0.g item7 = (N0.g) object;
        i0.e item8 = item7.r0();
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
            i0.d item9 = this.e;
            F2.n item10 = i0.d.j2();
            item10.info("Failed to synchronize functionality state, restarting the protection");
            B6.a item11 = i0.d.i2(item9);
            Object object2 = item11.invoke();
            N0.g item12 = (N0.g) object2;
            N0.g.T0(item12, false, 1, (Object) null);
            return;
        }
        if (workState == null) {
            return;
        }
        i0.d item13 = this.e;
        F2.n item14 = i0.d.j2();
        item14.info("Failed to synchronize functionality state, restarting the protection");
        B6.a item15 = i0.d.i2(item13);
        Object object3 = item15.invoke();
        N0.g item16 = (N0.g) object3;
        N0.g.T0(item16, false, 1, (Object) null);
    }
}
