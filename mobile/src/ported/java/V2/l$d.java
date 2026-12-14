package V2;

/** RecentActivityViewModel.kt */
public final class l$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public l$d(Object object) {
        super(1, object, V2.l.class, "onExportProgress", "onExportProgress(Lcom/adguard/android/management/filteringlog/FilteringLogManager$ExportProgressEvent;)V", 0);
    }

    public final void b(G.n$f p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        V2.l item = (V2.l) object;
        V2.l.C(item, p0);
    }

    public Object invoke(Object object) {
        G.n$f item = (G.n$f) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
