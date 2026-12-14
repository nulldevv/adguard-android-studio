package S2;

/** HttpsFilteredAppsViewModel.kt */
public final class b$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$b(Object object) {
        super(1, object, S2.b.class, "onAppsListChangeHandledEvent", "onAppsListChangeHandledEvent(Lcom/adguard/android/management/https/HttpsFilteringManager$AppsListChangeHandledEvent;)V", 0);
    }

    public final void b(J.i$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        S2.b item = (S2.b) object;
        S2.b.i(item, p0);
    }

    public Object invoke(Object object) {
        J.i$a item = (J.i$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
