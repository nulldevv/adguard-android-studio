package S2;

/** HttpsFilteredAppsViewModel.kt */
public final class b$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$c(Object object) {
        super(1, object, S2.b.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
    }

    public final void b(u1.f$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        S2.b item = (S2.b) object;
        S2.b.k(item, p0);
    }

    public Object invoke(Object object) {
        u1.f$b item = (u1.f$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
