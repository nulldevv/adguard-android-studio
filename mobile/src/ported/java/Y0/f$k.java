package Y0;

/** ProtectionSettingsManagerImpl.kt */
public final class f$k extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public f$k(Object object) {
        super(1, object, C3.n.class, "info", "info(Ljava/lang/String;)V", 0);
    }

    public final void b(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        C3.n item = (C3.n) object;
        item.info(p0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.b(text);
        e7.E item = e7.E.a;
        return item;
    }
}
