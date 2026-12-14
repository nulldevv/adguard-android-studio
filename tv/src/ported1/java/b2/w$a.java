package b2;

/** TvHomeViewModel.kt */
public final class w$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public w$a(Object object) {
        super(1, object, b2.w.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public Object invoke(Object object) {
        N0.i item = (N0.i) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(N0.i p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        b2.w item = (b2.w) object;
        b2.w.i(item, p0);
    }
}
