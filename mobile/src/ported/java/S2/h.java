package S2;

/** RoutingModeViewModel.kt */
public final class h extends androidx.lifecycle.ViewModel {
    public static final S2.h$a e;
    public final Y0.c a;
    public final g5.l b;
    public final C5.b c;
    public final m3.L d;

    static {
        S2.h$a item = new S2.h$a((kotlin.jvm.internal.h) null);
        e = item;
    }

    public h(Y0.c protectionSettingsManager, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) protectionSettingsManager, "protectionSettingsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = protectionSettingsManager;
        g5.l item = new g5.l();
        this.b = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.c = item2;
        m3.L item3 = threading.b("routing-mode-view-model");
        this.d = item3;
    }

    public static final C5.b a(S2.h item) {
        return item.c;
    }

    public static final Y0.c b(S2.h item) {
        return item.a;
    }

    public final boolean c(Integer integer) {
        if (integer != null) {
            z7.k item = new z7.k(81L, 65535L);
            int value = integer.intValue();
            return z7.l.o((z7.e) item, value);
        }
        return false;
    }

    public final g5.l d() {
        return this.b;
    }

    public final void e() {
        m3.L item = this.d;
        S2.h$d item2 = new S2.h$d(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void f(int value) {
        m3.L item = this.d;
        S2.h$e item2 = new S2.h$e(this, value);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void g(com.adguard.android.storage.RoutingMode routingMode) {
        kotlin.jvm.internal.p.g((Object) routingMode, "routingMode");
        m3.L item = this.d;
        S2.h$f item2 = new S2.h$f(this, routingMode);
        ((m3.P) item).d((t7.a) item2);
    }
}
