package V2;

/** RecentActivityViewModel.kt */
public final class l$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public l$a(Object object) {
        super(1, object, V2.l.class, "onFilteringLogUpdated", "onFilteringLogUpdated(Lcom/adguard/android/management/filteringlog/FilteringLogUpdatedEvent;)V", 0);
    }

    public final void b(G.o p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        V2.l item = (V2.l) object;
        V2.l.E(item, p0);
    }

    public Object invoke(Object object) {
        G.o item = (G.o) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
