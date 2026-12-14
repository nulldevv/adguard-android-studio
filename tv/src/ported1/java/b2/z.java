package b2;

/** TvOnboardingBrowsingSecurityViewModel.kt */
public final class z extends androidx.lifecycle.ViewModel {
    public final U0.a a;
    public final p2.K b;

    public z(U0.a settingsManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = settingsManager;
        p2.K item = threading.b("tv-onboarding-browsing-security-vm");
        this.b = item;
    }

    public static final U0.a a(b2.z item) {
        return item.a;
    }

    public final void b() {
        p2.K item = this.b;
        b2.z$a item2 = new b2.z$a(this);
        ((p2.O) item).a((B6.a) item2);
    }
}
