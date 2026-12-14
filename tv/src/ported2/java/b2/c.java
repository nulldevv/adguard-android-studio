package b2;

/** TvAdGuardVpnViewModel.kt */
public final class c extends androidx.lifecycle.ViewModel {
    public static final b2.c$b l;
    public final s1.h a;
    public final U0.a b;
    public final d2.c c;
    public final i0.c d;
    public final p2.e e;
    public final p2.K f;
    public final java.util.ArrayList g;
    public i0.b h;
    public boolean i;
    public final c4.h j;
    public final c4.h k;

    static {
        b2.c$b item = new b2.c$b((kotlin.jvm.internal.h) null);
        l = item;
    }

    public c(s1.h links, U0.a settingsManager, d2.c appStoreDetector, i0.c integrationManager, p2.e bus, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) links, "links");
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) appStoreDetector, "appStoreDetector");
        kotlin.jvm.internal.p.f((Object) integrationManager, "integrationManager");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = links;
        this.b = settingsManager;
        this.c = appStoreDetector;
        this.d = integrationManager;
        this.e = bus;
        p2.K item = threading.b("tv-adguard-vpn-vm");
        this.f = item;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.g = arrayList;
        c4.h item2 = new c4.h();
        this.j = item2;
        c4.h item3 = new c4.h();
        this.k = item3;
        b2.c$a item4 = new b2.c$a((Object) this);
        Class type = i0.c$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        s2.a item5 = bus.c((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item4);
        arrayList.add((Object) item5);
    }

    public static final i0.c a(b2.c item) {
        return item.d;
    }

    public static final i0.b b(b2.c item) {
        return item.h;
    }

    public static final boolean c(b2.c item) {
        return item.i;
    }

    public static final void d(b2.c item, i0.c$b item2) {
        item.l(item2);
    }

    public static final void e(b2.c item, i0.b item2) {
        item.h = item2;
    }

    public static final void f(b2.c item, boolean flag) {
        item.i = flag;
    }

    public static final b2.c$c g(b2.c item, i0.b item2) {
        return item.o(item2);
    }

    public final c4.h h() {
        return this.j;
    }

    public final c4.h i() {
        return this.k;
    }

    public final void j() {
        s1.h item = this.a;
        U0.a item2 = this.b;
        com.adguard.android.storage.UpdateChannel updateChannel = item2.V();
        String text = updateChannel.getChannelName();
        d2.c item3 = this.c;
        boolean flag = item3.a();
        String text2 = String.valueOf(flag);
        String text3 = item.E("tv_adguard_vpn_fragment", text, text2);
        U0.a item4 = this.b;
        com.adguard.android.storage.UpdateChannel updateChannel2 = item4.V();
        int[] array = b2.c$f.a;
        int value = ((Enum) updateChannel2).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            b2.c$e$b item5 = new b2.c$e$b("com.adguard.vpn", text3);
            c4.h item6 = this.k;
            ((androidx.lifecycle.MutableLiveData) item6).postValue((Object) item5);
            return;
        }
        if (value2 == 2) {
            b2.c$e$b item7 = new b2.c$e$b("com.adguard.vpn", text3);
            c4.h item8 = this.k;
            ((androidx.lifecycle.MutableLiveData) item8).postValue((Object) item7);
            return;
        }
        if (value2 != 3) {
            m6.l item9 = new m6.l();
            throw item9;
        }
        b2.c$e$d item10 = new b2.c$e$d(text3);
        c4.h item11 = this.k;
        ((androidx.lifecycle.MutableLiveData) item11).postValue((Object) item10);
    }

    public final void k() {
        p2.K item = this.f;
        b2.c$g item2 = new b2.c$g(this);
        ((p2.O) item).a((B6.a) item2);
    }

    public final void l(i0.c$b item) {
        this.n();
    }

    public final void m() {
        c4.h item = this.k;
        b2.c$e$a item2 = b2.c$e$a.a;
        ((androidx.lifecycle.MutableLiveData) item).postValue((Object) item2);
    }

    public final void n() {
        p2.K item = this.f;
        b2.c$h item2 = new b2.c$h(this);
        ((p2.O) item).a((B6.a) item2);
    }

    public final b2.c$c o(i0.b item) {
        i0.b$e item2 = i0.b$e.b;
        boolean flag = kotlin.jvm.internal.p.a((Object) item, (Object) item2);
        if (!flag) {
            boolean flag2 = item instanceof i0.b$b;
            if (!flag2) {
                i0.b$a item3 = i0.b$a.b;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
                if (!flag3) {
                    i0.b$f item4 = i0.b$f.b;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) item, (Object) item4);
                    if (!flag4) {
                        i0.b$d item5 = i0.b$d.b;
                        boolean flag5 = kotlin.jvm.internal.p.a((Object) item, (Object) item5);
                        if (!flag5) {
                            m6.l item6 = new m6.l();
                            throw item6;
                        }
                        b2.c$d item7 = b2.c$d.Failure;
                        b2.c$c$b item8 = new b2.c$c$b(false, item7);
                        return item8;
                    }
                    b2.c$d item9 = b2.c$d.UpdateVpn;
                    b2.c$c$b item10 = new b2.c$c$b(false, item9);
                    return item10;
                }
                b2.c$d item11 = b2.c$d.UpdateAdGuard;
                b2.c$c$b item12 = new b2.c$c$b(false, item11);
                return item12;
            }
            i0.b$b item13 = (i0.b$b) item;
            boolean flag6 = item13.a();
            b2.c$d item14 = b2.c$d.None;
            b2.c$c$b item15 = new b2.c$c$b(flag6, item14);
            return item15;
        }
        b2.c$c$a item16 = b2.c$c$a.a;
        return item16;
    }

    public void onCleared() {
        super.onCleared();
        p2.e item = this.e;
        java.util.ArrayList arrayList = this.g;
        p2.e$a.b(item, (java.util.List) arrayList, false, 2, (Object) null);
    }
}
