package L2;

/** DnsServersViewModel.kt */
public final class f$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public f$a(Object object) {
        super(1, object, L2.f.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
    }

    public final void b(w3.e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        L2.f item = (L2.f) object;
        L2.f.l(item, p0);
    }

    public Object invoke(Object object) {
        w3.e item = (w3.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
