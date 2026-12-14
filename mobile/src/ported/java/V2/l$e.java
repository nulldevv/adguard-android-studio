package V2;

/** RecentActivityViewModel.kt */
public final class l$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public l$e(Object object) {
        super(1, object, V2.l.class, "onExportResult", "onExportResult(Lcom/adguard/android/management/filteringlog/FilteringLogManager$ExportEvent;)V", 0);
    }

    public final void b(G.n$d p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        V2.l item = (V2.l) object;
        V2.l.D(item, p0);
    }

    public Object invoke(Object object) {
        G.n$d item = (G.n$d) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
