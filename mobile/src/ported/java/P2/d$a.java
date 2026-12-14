package P2;

/** LowLevelPreferencesFilterSecureDnsViewModel.kt */
public final class d$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$a(Object object) {
        super(1, object, P2.d.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
    }

    public final void b(w3.e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        P2.d item = (P2.d) object;
        P2.d.b(item, p0);
    }

    public Object invoke(Object object) {
        w3.e item = (w3.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
