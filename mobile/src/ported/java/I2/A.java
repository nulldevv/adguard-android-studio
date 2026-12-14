package I2;

/** FiltersViewModel.kt */
public final class A extends I2.p {
    public final D1.h c;
    public final g5.l d;
    public final C5.b e;

    public A(D1.h links, o2.t catalog, m3.e bus, J3.t eventsManager, o2.l store, m3.N threading) {
        super(eventsManager, bus, store, "filters-view-model", (o2.G0) catalog, threading);
        kotlin.jvm.internal.p.g((Object) links, "links");
        kotlin.jvm.internal.p.g((Object) catalog, "catalog");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) store, "store");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.c = links;
        g5.l item = new g5.l();
        this.d = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item2;
    }

    public void e(o2.n updated) {
        kotlin.jvm.internal.p.g((Object) updated, "updated");
        C5.b item = this.e;
        java.util.List list = updated.b();
        D1.h item2 = this.c;
        String text = item2.K("filters_fragment");
        I2.A$a item3 = new I2.A$a(list, text);
        item.e((Object) item3);
        g5.l item4 = this.d;
        C5.b item5 = this.e;
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
    }

    public final g5.l g() {
        return this.d;
    }
}
