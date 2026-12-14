package b2;

/** TvTrackingProtectionViewModel.kt */
public final class F extends androidx.lifecycle.ViewModel {
    public final com.adguard.android.management.filtering.a a;
    public final c4.h b;
    public final p2.K c;

    public F(com.adguard.android.management.filtering.a filteringManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = filteringManager;
        c4.h item = new c4.h();
        this.b = item;
        p2.K item2 = threading.b("tv-tracking-protection-vm");
        this.c = item2;
    }

    public static final com.adguard.android.management.filtering.a a(b2.F item) {
        return item.a;
    }

    public final c4.h b() {
        return this.b;
    }

    public final void c() {
        p2.K item = this.c;
        b2.F$b item2 = new b2.F$b(this);
        ((p2.O) item).a((B6.a) item2);
    }

    public final void d(boolean flag) {
        p2.K item = this.c;
        b2.F$c item2 = new b2.F$c(this, flag);
        ((p2.O) item).a((B6.a) item2);
    }
}
