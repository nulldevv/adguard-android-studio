package I2;

/** AppDetailsViewModel.kt */
public final class i$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public i$a(Object object) {
        super(1, object, I2.i.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/FunctionalityAvailableStateChanged;)V", 0);
    }

    public final void b(N0.d p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.i item = (I2.i) object;
        I2.i.i(item, p0);
    }

    public Object invoke(Object object) {
        N0.d item = (N0.d) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
