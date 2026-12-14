package I2;

/** LicenseOrTrialSuccessActivationViewModel.kt */
public final class N extends M5.a {
    public static final I2.N$a f;
    public static final C3.n g;
    public final K0.a b;
    public final F5.f c;
    public final g5.l d;
    public final m3.L e;

    static {
        I2.N$a item = new I2.N$a((kotlin.jvm.internal.h) null);
        f = item;
        C3.q item2 = C3.q.a;
        Class type = I2.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        g = item3;
    }

    public N(K0.a plusManager, F5.f localization, J3.t eventsManager, m3.N threading) {
        super(eventsManager);
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) localization, "localization");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.b = plusManager;
        this.c = localization;
        g5.l item = new g5.l();
        this.d = item;
        m3.L item2 = threading.b("license-or-trial-success-activation-vm");
        this.e = item2;
    }

    public static final C3.n c() {
        return I2.N.g;
    }

    public static final F5.f d(I2.N item) {
        return item.c;
    }

    public static final K0.a e(I2.N item) {
        return item.b;
    }

    public final g5.l f() {
        return this.d;
    }

    public final void g(w2.b strategy) {
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        m3.L item = this.e;
        I2.N$c item2 = new I2.N$c(this, strategy);
        ((m3.P) item).d((t7.a) item2);
    }
}
