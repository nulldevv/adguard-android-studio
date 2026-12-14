package I2;

/** FirewallAppRulesViewModel.kt */
public final class B$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public B$b(Object object) {
        super(1, object, I2.B.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
    }

    public final void b(u1.f$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.B item = (I2.B) object;
        I2.B.f(item, p0);
    }

    public Object invoke(Object object) {
        u1.f$b item = (u1.f$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
