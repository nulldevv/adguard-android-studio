package S2;

/** HttpsFilteredWebsitesViewModel.kt */
public final class c extends I2.p {
    public final J.i c;
    public final g5.l d;
    public final C5.b e;

    public c(o2.K catalog, J.i httpsFilteringManager, m3.e bus, J3.t eventsManager, o2.l store, m3.N threading) {
        super(eventsManager, bus, store, "https-filtered-websites", (o2.G0) catalog, threading);
        kotlin.jvm.internal.p.g((Object) catalog, "catalog");
        kotlin.jvm.internal.p.g((Object) httpsFilteringManager, "httpsFilteringManager");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) store, "store");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.c = httpsFilteringManager;
        g5.l item = new g5.l();
        this.d = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item2;
    }

    public void e(o2.n updated) {
        kotlin.jvm.internal.p.g((Object) updated, "updated");
        J.i item = this.c;
        J.l item2 = item.B4();
        boolean flag = item2.f();
        boolean flag2 = item2.d();
        C5.b item3 = this.e;
        java.util.List list = updated.b();
        if (!flag) {
            X4.a item4 = X4.b.j(false);
            S2.c$a item5 = new S2.c$a(list, flag, flag2, item4);
            item3.e((Object) item5);
            g5.l item6 = this.d;
            C5.b item7 = this.e;
            ((androidx.lifecycle.MutableLiveData) item6).postValue((Object) item7);
            return;
        }
        if (!flag2) {
            X4.a item8 = X4.b.j(false);
            S2.c$a item9 = new S2.c$a(list, flag, flag2, item8);
            item3.e((Object) item9);
            g5.l item10 = this.d;
            C5.b item11 = this.e;
            ((androidx.lifecycle.MutableLiveData) item10).postValue((Object) item11);
            return;
        }
        X4.a item12 = X4.b.j(true);
        S2.c$a item13 = new S2.c$a(list, flag, flag2, item12);
        item3.e((Object) item13);
        g5.l item14 = this.d;
        C5.b item15 = this.e;
        ((androidx.lifecycle.MutableLiveData) item14).postValue((Object) item15);
    }

    public final g5.l g() {
        return this.d;
    }
}
