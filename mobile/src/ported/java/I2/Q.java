package I2;

/** PrivateBrowserOnboardingViewModel.kt */
public final class Q extends M5.a {
    public final j1.c b;
    public final m3.L c;

    public Q(j1.c uiSettingsManager, J3.t eventsManager, m3.N threading) {
        super(eventsManager);
        kotlin.jvm.internal.p.g((Object) uiSettingsManager, "uiSettingsManager");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.b = uiSettingsManager;
        m3.L item = threading.b("private-browser-view-model");
        this.c = item;
    }

    public static final j1.c c(I2.Q item) {
        return item.b;
    }

    public final void d() {
        m3.L item = this.c;
        I2.Q$a item2 = new I2.Q$a(this);
        ((m3.P) item).d((t7.a) item2);
    }
}
