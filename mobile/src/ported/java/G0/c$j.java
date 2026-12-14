package G0;

/** NotificationManager.kt */
public final class c$j extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$j(Object object) {
        super(1, object, G0.c.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
    }

    public final void b(u1.f$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        G0.c item = (G0.c) object;
        G0.c.F(item, p0);
    }

    public Object invoke(Object object) {
        u1.f$b item = (u1.f$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
