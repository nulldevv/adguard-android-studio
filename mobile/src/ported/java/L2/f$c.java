package L2;

/** DnsServersViewModel.kt */
public final class f$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public f$c(Object object) {
        super(1, object, L2.f.class, "onNewCoreFunctionalityStateBundleReceived", "onNewCoreFunctionalityStateBundleReceived(Lcom/adguard/android/management/integration/IntegrationManager$NewCoreFunctionalityStateBundleReceivedEvent;)V", 0);
    }

    public final void b(n0.b$c p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        L2.f item = (L2.f) object;
        L2.f.k(item, p0);
    }

    public Object invoke(Object object) {
        n0.b$c item = (n0.b$c) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
