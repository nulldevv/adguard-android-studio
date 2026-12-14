package L2;

/** AutomaticDnsViewModel.kt */
public final class a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$b(Object object) {
        super(1, object, L2.a.class, "onPrivateDnsConflictEvent", "onPrivateDnsConflictEvent(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
    }

    public final void b(w3.e p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        L2.a item = (L2.a) object;
        L2.a.h(item, p0);
    }

    public Object invoke(Object object) {
        w3.e item = (w3.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
