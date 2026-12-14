package S2;

/** ProxyViewModel.kt */
public final class g extends I2.p {
    public final I0.d c;
    public final n0.b d;
    public final g5.l e;
    public final C5.b f;

    public g(I0.d outboundProxyManager, n0.b integrationManager, o2.i0 catalog, m3.e bus, J3.t eventsManager, o2.l store, m3.N threading) {
        super(eventsManager, bus, store, "proxy-view-model", (o2.G0) catalog, threading);
        kotlin.jvm.internal.p.g((Object) outboundProxyManager, "outboundProxyManager");
        kotlin.jvm.internal.p.g((Object) integrationManager, "integrationManager");
        kotlin.jvm.internal.p.g((Object) catalog, "catalog");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) store, "store");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.c = outboundProxyManager;
        this.d = integrationManager;
        g5.l item = new g5.l();
        this.e = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.f = item2;
    }

    public void e(o2.n updated) {
        kotlin.jvm.internal.p.g((Object) updated, "updated");
        I0.d item = this.c;
        boolean flag = item.f0();
        n0.b item2 = this.d;
        boolean flag2 = item2.A8();
        C5.b item3 = this.f;
        java.util.List list = updated.b();
        if (!flag) {
            X4.a item4 = X4.b.j(false);
            I0.d item5 = this.c;
            boolean flag3 = item5.F4();
            S2.g$a item6 = new S2.g$a(list, item4, flag2, flag3);
            item3.e((Object) item6);
            g5.l item7 = this.e;
            C5.b item8 = this.f;
            ((androidx.lifecycle.MutableLiveData) item7).postValue((Object) item8);
            return;
        }
        if (flag2) {
            X4.a item9 = X4.b.j(false);
            I0.d item10 = this.c;
            boolean flag4 = item10.F4();
            S2.g$a item11 = new S2.g$a(list, item9, flag2, flag4);
            item3.e((Object) item11);
            g5.l item12 = this.e;
            C5.b item13 = this.f;
            ((androidx.lifecycle.MutableLiveData) item12).postValue((Object) item13);
            return;
        }
        X4.a item14 = X4.b.j(true);
        I0.d item15 = this.c;
        boolean flag5 = item15.F4();
        S2.g$a item16 = new S2.g$a(list, item14, flag2, flag5);
        item3.e((Object) item16);
        g5.l item17 = this.e;
        C5.b item18 = this.f;
        ((androidx.lifecycle.MutableLiveData) item17).postValue((Object) item18);
    }

    public final g5.l g() {
        return this.e;
    }
}
