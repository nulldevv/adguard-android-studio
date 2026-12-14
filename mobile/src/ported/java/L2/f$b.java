package L2;

/** DnsServersViewModel.kt */
public final class f$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public f$b(Object object) {
        super(1, object, L2.f.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public final void b(T0.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        L2.f item = (L2.f) object;
        L2.f.m(item, p0);
    }

    public Object invoke(Object object) {
        T0.i item = (T0.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
