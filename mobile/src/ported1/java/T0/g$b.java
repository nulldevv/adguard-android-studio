package T0;

/** ProtectionManager.kt */
public final class g$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public g$b(Object object) {
        super(1, object, T0.g.class, "onHttpsFilteringStateChanged", "onHttpsFilteringStateChanged(Lcom/adguard/android/management/https/HttpsFilteringStateChangedEvent;)V", 0);
    }

    public final void b(J.m p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        T0.g item = (T0.g) object;
        T0.g.J(item, p0);
    }

    public Object invoke(Object object) {
        J.m item = (J.m) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
