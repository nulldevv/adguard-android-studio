package I2;

/** AboutAppViewModel.kt */
public final class a extends I2.p {
    public final D1.a c;
    public final g5.l d;
    public final C5.b e;

    public a(D1.a configurations, o2.a catalog, m3.e bus, J3.t eventsManager, o2.l store, m3.N threading) {
        super(eventsManager, bus, store, "about-app-view-model", (o2.G0) catalog, threading);
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        kotlin.jvm.internal.p.g((Object) catalog, "catalog");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) store, "store");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.c = configurations;
        g5.l item = new g5.l();
        this.d = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item2;
    }

    public void e(o2.n updated) {
        kotlin.jvm.internal.p.g((Object) updated, "updated");
        C5.b item = this.e;
        java.util.List list = updated.b();
        D1.a item2 = this.c;
        String text = item2.c();
        D1.a item3 = this.c;
        String text2 = item3.g();
        I2.a$a item4 = new I2.a$a(list, text, text2);
        item.e((Object) item4);
        g5.l item5 = this.d;
        C5.b item6 = this.e;
        ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item6);
    }

    public final g5.l g() {
        return this.d;
    }
}
