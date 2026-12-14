package I2;

/** AppsOperatingThroughOutboundProxyViewModel.kt */
public final class l$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public l$b(Object object) {
        super(1, object, I2.l.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
    }

    public final void b(u1.f$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.l item = (I2.l) object;
        I2.l.d(item, p0);
    }

    public Object invoke(Object object) {
        u1.f$b item = (u1.f$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
