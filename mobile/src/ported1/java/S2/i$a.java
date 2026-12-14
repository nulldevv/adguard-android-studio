package S2;

/** SecurityCertificateViewModel.kt */
public final class i$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public i$a(Object object) {
        super(1, object, S2.i.class, "onCertificateExported", "onCertificateExported(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Success;)V", 0);
    }

    public final void b(J.i$c$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        S2.i item = (S2.i) object;
        S2.i.f(item, p0);
    }

    public Object invoke(Object object) {
        J.i$c$b item = (J.i$c$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
