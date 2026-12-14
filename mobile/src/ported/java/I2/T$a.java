package I2;

/** PromoViewModel.kt */
public final class T$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public T$a(Object object) {
        super(1, object, I2.T.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
    }

    public final void b(N0.l p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.T item = (I2.T) object;
        I2.T.h(item, p0);
    }

    public Object invoke(Object object) {
        N0.l item = (N0.l) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
