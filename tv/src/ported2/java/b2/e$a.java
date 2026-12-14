package b2;

/** TvAppsManagementViewModel.kt */
public final class e$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public e$a(Object object) {
        super(1, object, b2.e.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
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
        b2.e item = (b2.e) object;
        b2.e.c(item, p0);
    }
}
