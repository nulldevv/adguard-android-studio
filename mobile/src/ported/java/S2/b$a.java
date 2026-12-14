package S2;

/** HttpsFilteredAppsViewModel.kt */
public final class b$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, S2.b.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/FunctionalityAvailableStateChanged;)V", 0);
    }

    public final void b(N0.d p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        S2.b item = (S2.b) object;
        S2.b.j(item, p0);
    }

    public Object invoke(Object object) {
        N0.d item = (N0.d) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
