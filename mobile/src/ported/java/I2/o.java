package I2;

/** BrowsingSecurityViewModel.kt */
public final class o extends Q2.b {
    public final com.adguard.android.management.filtering.a d;

    public o(K0.a plusManager, com.adguard.android.management.filtering.a filteringManager, J3.t eventsManager, m3.N threading) {
        super(plusManager, eventsManager, threading);
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.d = filteringManager;
    }

    public final boolean e() {
        com.adguard.android.management.filtering.a item = this.d;
        return item.j3();
    }

    public final X4.a f() {
        com.adguard.android.management.filtering.a item = this.d;
        boolean flag = item.j3();
        return X4.b.j(flag);
    }

    public final void g(boolean flag) {
        com.adguard.android.management.filtering.a item = this.d;
        item.i5(flag);
    }
}
