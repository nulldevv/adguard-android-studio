package V2;

/** RecentActivityViewModel.kt */
public final class l$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public l$c(Object object) {
        super(1, object, V2.l.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
    }

    public final void b(u1.f$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        V2.l item = (V2.l) object;
        V2.l.F(item, p0);
    }

    public Object invoke(Object object) {
        u1.f$b item = (u1.f$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
