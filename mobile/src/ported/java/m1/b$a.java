package m1;

/** WidgetManager.kt */
public final class b$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, m1.b.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public final void b(T0.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        m1.b item = (m1.b) object;
        m1.b.b(item, p0);
    }

    public Object invoke(Object object) {
        T0.i item = (T0.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
