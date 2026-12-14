package b2;

/** TvSuccessLicenseOrTrialActivatedViewModel.kt */
public final class E extends androidx.lifecycle.ViewModel {
    public static final b2.E$a e;
    public static final F2.n f;
    public final E0.a a;
    public final B4.f b;
    public final c4.h c;
    public final p2.K d;

    static {
        b2.E$a item = new b2.E$a((kotlin.jvm.internal.h) null);
        e = item;
        F2.q item2 = F2.q.a;
        Class type = b2.E.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        f = item3;
    }

    public E(E0.a plusManager, B4.f localization, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) localization, "localization");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = plusManager;
        this.b = localization;
        c4.h item = new c4.h();
        this.c = item;
        p2.K item2 = threading.b("tv-success-license-or-trial-activated-view-model");
        this.d = item2;
    }

    public static final F2.n a() {
        return b2.E.f;
    }

    public static final B4.f b(b2.E item) {
        return item.b;
    }

    public static final E0.a c(b2.E item) {
        return item.a;
    }

    public final c4.h d() {
        return this.c;
    }

    public final void e(P1.a strategy) {
        kotlin.jvm.internal.p.f((Object) strategy, "strategy");
        p2.K item = this.d;
        b2.E$c item2 = new b2.E$c(this, strategy);
        ((p2.O) item).a((B6.a) item2);
    }
}
