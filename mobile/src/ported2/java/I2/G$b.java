package I2;

/** HomeViewModel.kt */
public final class G$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public G$b(Object object) {
        super(1, object, I2.G.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public final void b(T0.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.G item = (I2.G) object;
        I2.G.B(item, p0);
    }

    public Object invoke(Object object) {
        T0.i item = (T0.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
