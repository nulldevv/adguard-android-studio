package b2;

/** TvLogInLicenseKeyViewModel.kt */
public final class x extends androidx.lifecycle.ViewModel {
    public final E0.a a;
    public final c4.h b;
    public final p2.K c;

    public x(E0.a plusManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = plusManager;
        c4.h item = new c4.h();
        this.b = item;
        p2.K item2 = threading.b("tv-log-in-license-key-vm");
        this.c = item2;
    }

    public static final E0.a a(b2.x item) {
        return item.a;
    }

    public final void b(String key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        p2.K item = this.c;
        b2.x$a item2 = new b2.x$a(this, key);
        ((p2.O) item).a((B6.a) item2);
    }

    public final c4.h c() {
        return this.b;
    }
}
