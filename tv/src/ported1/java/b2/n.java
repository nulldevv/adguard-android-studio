package b2;

/** TvDialogDisableIntegrationViewModel.kt */
public final class n extends androidx.lifecycle.ViewModel {
    public final i0.c a;
    public final p2.K b;

    public n(i0.c integrationManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) integrationManager, "integrationManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = integrationManager;
        p2.K item = threading.b("tv-disable-integration-dialog-vm");
        this.b = item;
    }

    public static final i0.c a(b2.n item) {
        return item.a;
    }

    public final void b() {
        p2.K item = this.b;
        b2.n$a item2 = new b2.n$a(this);
        ((p2.O) item).a((B6.a) item2);
    }
}
