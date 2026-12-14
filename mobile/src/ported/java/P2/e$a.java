package P2;

/** LowLevelPreferencesViewModel.kt */
public final class e$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public e$a(Object object) {
        super(1, object, P2.e.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
    }

    public final void b(w3.e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        P2.e item = (P2.e) object;
        P2.e.q(item, p0);
    }

    public Object invoke(Object object) {
        w3.e item = (w3.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
