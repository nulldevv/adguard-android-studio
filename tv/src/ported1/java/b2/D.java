package b2;

/** TvResetLicenseViewModel.kt */
public final class D extends androidx.lifecycle.ViewModel {
    public final E0.a a;
    public final c4.h b;
    public final p2.K c;

    public D(E0.a plusManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = plusManager;
        c4.h item = new c4.h();
        this.b = item;
        p2.K item2 = threading.b("reset-license");
        this.c = item2;
    }

    public static final E0.a a(b2.D item) {
        return item.a;
    }

    public final c4.h b() {
        return this.b;
    }

    public final void c() {
        p2.K item = this.c;
        b2.D$b item2 = new b2.D$b(this);
        ((p2.O) item).a((B6.a) item2);
    }
}
