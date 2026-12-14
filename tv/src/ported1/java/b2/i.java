package b2;

/** TvDialogAdvancedViewModel.kt */
public final class i extends androidx.lifecycle.ViewModel {
    public final f1.a a;
    public final c4.h b;
    public final p2.K c;

    public i(f1.a vpnSettingsManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) vpnSettingsManager, "vpnSettingsManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = vpnSettingsManager;
        c4.h item = new c4.h();
        this.b = item;
        p2.K item2 = threading.b("tv-advanced-dialog-view-model");
        this.c = item2;
    }

    public static final f1.a a(b2.i item) {
        return item.a;
    }

    public final c4.h b() {
        return this.b;
    }

    public final void c() {
        p2.K item = this.c;
        b2.i$b item2 = new b2.i$b(this);
        ((p2.O) item).a((B6.a) item2);
    }

    public final void d(boolean flag) {
        p2.K item = this.c;
        b2.i$c item2 = new b2.i$c(this, flag);
        ((p2.O) item).a((B6.a) item2);
    }
}
