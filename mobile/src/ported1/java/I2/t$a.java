package I2;

/** DnsFilterDetailsViewModel.kt */
public final class t$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public t$a(Object object) {
        super(1, object, I2.t.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
    }

    public final void b(w3.e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.t item = (I2.t) object;
        I2.t.d(item, p0);
    }

    public Object invoke(Object object) {
        w3.e item = (w3.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
