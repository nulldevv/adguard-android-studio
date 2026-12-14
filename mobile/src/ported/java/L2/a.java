package L2;

/** AutomaticDnsViewModel.kt */
public final class a extends androidx.lifecycle.ViewModel {
    public final y.c a;
    public final n0.b b;
    public final I0.d c;
    public final w3.f d;
    public final Y0.c e;
    public final m3.e f;
    public final g5.l g;
    public final m3.L h;
    public final C5.b i;
    public final java.util.ArrayList j;

    public a(y.c dnsFilteringManager, n0.b integrationManager, I0.d outboundProxyManager, w3.f privateDnsConflictManager, Y0.c protectionSettingsManager, m3.e bus, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) dnsFilteringManager, "dnsFilteringManager");
        kotlin.jvm.internal.p.g((Object) integrationManager, "integrationManager");
        kotlin.jvm.internal.p.g((Object) outboundProxyManager, "outboundProxyManager");
        kotlin.jvm.internal.p.g((Object) privateDnsConflictManager, "privateDnsConflictManager");
        kotlin.jvm.internal.p.g((Object) protectionSettingsManager, "protectionSettingsManager");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = dnsFilteringManager;
        this.b = integrationManager;
        this.c = outboundProxyManager;
        this.d = privateDnsConflictManager;
        this.e = protectionSettingsManager;
        this.f = bus;
        g5.l item = new g5.l();
        this.g = item;
        m3.L item2 = threading.b("automatic-dns-view-model");
        this.h = item2;
        C5.b item3 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.i = item3;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.j = arrayList;
        L2.a$a item4 = new L2.a$a((Object) this);
        Class type = n0.b$c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        p3.a item5 = bus.b((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item4);
        arrayList.add((Object) item5);
        L2.a$b item6 = new L2.a$b((Object) this);
        Class type2 = w3.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        p3.a item7 = bus.b((Object) kClass2, false, false, true, (kotlin.jvm.functions.Function1) item6);
        arrayList.add((Object) item7);
        L2.a$c item8 = new L2.a$c((Object) this);
        Class type3 = T0.i.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        p3.a item9 = bus.b((Object) kClass3, false, false, true, (kotlin.jvm.functions.Function1) item8);
        arrayList.add((Object) item9);
    }

    public static final C5.b a(L2.a item) {
        return item.i;
    }

    public static final y.c b(L2.a item) {
        return item.a;
    }

    public static final n0.b c(L2.a item) {
        return item.b;
    }

    public static final I0.d d(L2.a item) {
        return item.c;
    }

    public static final w3.f e(L2.a item) {
        return item.d;
    }

    public static final Y0.c f(L2.a item) {
        return item.e;
    }

    public static final void g(L2.a item, n0.b$c item2) {
        item.m(item2);
    }

    public static final void h(L2.a item, w3.e item2) {
        item.n(item2);
    }

    public static final void i(L2.a item, T0.i item2) {
        item.o(item2);
    }

    public static final void j(L2.a item) {
        item.q();
    }

    private final void q() {
        m3.L item = this.h;
        L2.a$k item2 = new L2.a$k(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void k() {
        m3.L item = this.h;
        L2.a$f item2 = new L2.a$f(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final g5.l l() {
        return this.g;
    }

    public final void m(n0.b$c item) {
        m3.L item2 = this.h;
        L2.a$g item3 = new L2.a$g(this);
        ((m3.P) item2).d((t7.a) item3);
    }

    public final void n(w3.e item) {
        m3.L item2 = this.h;
        L2.a$h item3 = new L2.a$h(this);
        ((m3.P) item2).d((t7.a) item3);
    }

    public final void o(T0.i item) {
        m3.L item2 = this.h;
        L2.a$i item3 = new L2.a$i(this);
        ((m3.P) item2).d((t7.a) item3);
    }

    public void onCleared() {
        super.onCleared();
        m3.e item = this.f;
        java.util.ArrayList arrayList = this.j;
        m3.e$a.c(item, (java.util.List) arrayList, false, 2, (Object) null);
    }

    public final void p() {
        m3.L item = this.h;
        L2.a$j item2 = new L2.a$j(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void r() {
        m3.L item = this.h;
        L2.a$l item2 = new L2.a$l(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void s() {
        m3.L item = this.h;
        L2.a$m item2 = new L2.a$m(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void t(java.util.List upstreams) {
        kotlin.jvm.internal.p.g((Object) upstreams, "upstreams");
        m3.L item = this.h;
        L2.a$n item2 = new L2.a$n(this, upstreams);
        ((m3.P) item).d((t7.a) item2);
    }
}
