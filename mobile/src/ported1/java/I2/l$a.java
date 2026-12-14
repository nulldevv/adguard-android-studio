package I2;

/** AppsOperatingThroughOutboundProxyViewModel.kt */
public final class l$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public l$a(Object object) {
        super(1, object, I2.l.class, "onAppsListChangeHandledEvent", "onAppsListChangeHandledEvent(Lcom/adguard/android/management/outboundproxy/OutboundProxyManager$AppsListChangeHandledEvent;)V", 0);
    }

    public final void b(I0.d$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.l item = (I2.l) object;
        I2.l.c(item, p0);
    }

    public Object invoke(Object object) {
        I0.d$a item = (I0.d$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
