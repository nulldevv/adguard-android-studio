package R1;

/** LocaleSwitchAssistant.kt */
public final class b$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object, R1.b.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        l1.f$b item = (l1.f$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(l1.f$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        R1.b item = (R1.b) object;
        R1.b.d(item, p0);
    }
}
