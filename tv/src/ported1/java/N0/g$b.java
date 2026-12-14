package N0;

/** ProtectionManager.kt */
public final class g$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public g$b(Object object) {
        super(1, object, N0.g.class, "onHttpsFilteringStateChanged", "onHttpsFilteringStateChanged(Lcom/adguard/android/management/https/HttpsFilteringStateChangedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        H.j item = (H.j) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(H.j p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        N0.g item = (N0.g) object;
        N0.g.J(item, p0);
    }
}
