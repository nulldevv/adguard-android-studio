package X1;

/** BrowsingSecurityViewModel.kt */
public final class a extends Y1.b {
    public final com.adguard.android.management.filtering.a d;

    public a(E0.a plusManager, com.adguard.android.management.filtering.a filteringManager, M2.s eventsManager, p2.M threading) {
        super(plusManager, eventsManager, threading);
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.d = filteringManager;
    }

    public final boolean a() {
        com.adguard.android.management.filtering.a item = this.d;
        return item.m0();
    }

    public final void b(boolean flag) {
        com.adguard.android.management.filtering.a item = this.d;
        item.F0(flag);
    }
}
