package P2;

/** LowLevelPreferencesViewModel.kt */
public final class e extends I2.p {
    public final com.adguard.android.management.filtering.a c;
    public final y.c d;
    public final I0.d e;
    public final Y0.c f;
    public final l1.a g;
    public final Z0.a h;
    public final J.i i;
    public final j1.c j;
    public final x.a k;
    public final m3.e l;
    public final java.util.ArrayList m;

    public e(com.adguard.android.management.filtering.a item, y.c item2, I0.d item3, Y0.c item4, l1.a item5, Z0.a item6, J.i item7, j1.c item8, x.a item9, m3.e item10, o2.a0 item11, J3.t item12, o2.l item13, m3.N item14) {
        super(item12, item10, item13, "low-level-settings", (o2.G0) item11, item14);
        kotlin.jvm.internal.p.g((Object) item, "filteringManager");
        kotlin.jvm.internal.p.g((Object) item2, "dnsFilteringManager");
        kotlin.jvm.internal.p.g((Object) item3, "outboundProxyManager");
        kotlin.jvm.internal.p.g((Object) item4, "protectionSettingsManager");
        kotlin.jvm.internal.p.g((Object) item5, "vpnSettingsManager");
        kotlin.jvm.internal.p.g((Object) item6, "samsungPayManager");
        kotlin.jvm.internal.p.g((Object) item7, "httpsFilteringManager");
        kotlin.jvm.internal.p.g((Object) item8, "uiSettingsManager");
        kotlin.jvm.internal.p.g((Object) item9, "distributionManager");
        kotlin.jvm.internal.p.g((Object) item10, "bus");
        kotlin.jvm.internal.p.g((Object) item11, "catalog");
        kotlin.jvm.internal.p.g((Object) item12, "eventsManager");
        kotlin.jvm.internal.p.g((Object) item13, "store");
        kotlin.jvm.internal.p.g((Object) item14, "threading");
        this.c = item;
        this.d = item2;
        this.e = item3;
        this.f = item4;
        this.g = item5;
        this.h = item6;
        this.i = item7;
        this.j = item8;
        this.k = item9;
        this.l = item10;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.m = arrayList;
        P2.e$a item15 = new P2.e$a((Object) this);
        Class type = w3.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        p3.a item16 = item10.b((Object) kClass, true, true, true, (kotlin.jvm.functions.Function1) item15);
        arrayList.add((Object) item16);
    }

    public static final x.a g(P2.e item) {
        return item.k;
    }

    public static final y.c h(P2.e item) {
        return item.d;
    }

    public static final com.adguard.android.management.filtering.a i(P2.e item) {
        return item.c;
    }

    public static final J.i j(P2.e item) {
        return item.i;
    }

    public static final I0.d k(P2.e item) {
        return item.e;
    }

    public static final Y0.c l(P2.e item) {
        return item.f;
    }

    public static final Z0.a m(P2.e item) {
        return item.h;
    }

    public static final o2.m n(P2.e item) {
        return ((I2.p) item).d();
    }

    public static final j1.c o(P2.e item) {
        return item.j;
    }

    public static final l1.a p(P2.e item) {
        return item.g;
    }

    public static final void q(P2.e item, w3.e item2) {
        item.r(item2);
    }

    private final void r(w3.e item) {
        o2.m item2 = this.d();
        m3.L item3 = item2.s();
        P2.e$b item4 = new P2.e$b(this);
        ((m3.P) item3).d((t7.a) item4);
    }

    public void onCleared() {
        m3.e item = this.l;
        java.util.ArrayList arrayList = this.m;
        m3.e$a.c(item, (java.util.List) arrayList, false, 2, (Object) null);
        super.onCleared();
    }

    public final void s() {
        o2.m item = this.d();
        m3.L item2 = item.s();
        P2.e$c item3 = new P2.e$c(this);
        ((m3.P) item2).d((t7.a) item3);
    }
}
