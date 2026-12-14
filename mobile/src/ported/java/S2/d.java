package S2;

/** HttpsFilteringViewModel.kt */
public final class d extends I2.p {
    public final J.i c;
    public final g5.l d;
    public final C5.b e;

    public d(o2.L catalog, J.i httpsFilteringManager, m3.e bus, J3.t eventsManager, o2.l store, m3.N threading) {
        super(eventsManager, bus, store, "https-filtering-vm", (o2.G0) catalog, threading);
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
        C5.b item = this.e;
        java.util.List list = updated.b();
        J.i item2 = this.c;
        J.l item3 = item2.B4();
        boolean flag = item3.e();
        X4.a item4 = X4.b.j(flag);
        S2.d$a item5 = new S2.d$a(list, item4);
        item.e((Object) item5);
        g5.l item6 = this.d;
        C5.b item7 = this.e;
        ((androidx.lifecycle.MutableLiveData) item6).postValue((Object) item7);
    }

    public final g5.l g() {
        return this.d;
    }
}
