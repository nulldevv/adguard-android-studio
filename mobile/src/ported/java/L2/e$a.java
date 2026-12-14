package L2;

/** DnsProviderDetailsViewModel.kt */
public final class e$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public e$a(Object object) {
        super(1, object, L2.e.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
    }

    public final void b(w3.e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        L2.e item = (L2.e) object;
        L2.e.d(item, p0);
    }

    public Object invoke(Object object) {
        w3.e item = (w3.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
