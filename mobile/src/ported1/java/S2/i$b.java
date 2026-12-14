package S2;

/** SecurityCertificateViewModel.kt */
public final class i$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public i$b(Object object) {
        super(1, object, S2.i.class, "onFailure", "onFailure(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Error;)V", 0);
    }

    public final void b(J.i$c$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        S2.i item = (S2.i) object;
        S2.i.g(item, p0);
    }

    public Object invoke(Object object) {
        J.i$c$a item = (J.i$c$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
