package S0;

/** ProtectionSettingsManagerImpl.kt */
public final class d$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$e(Object object) {
        super(1, object, F2.n.class, "info", "info(Ljava/lang/String;)V", 0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.t(text);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(String p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        F2.n item = (F2.n) object;
        item.info(p0);
    }
}
