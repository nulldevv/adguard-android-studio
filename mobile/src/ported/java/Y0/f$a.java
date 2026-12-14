package Y0;

/** ProtectionSettingsManagerImpl.kt */
public final class f$a extends kotlin.jvm.internal.r implements t7.a {
    public final Y0.f e;
    public final m3.e i;

    public f$a(Y0.f item, m3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        Y0.f item = this.e;
        Y0.f.R0(item);
        m3.e item2 = this.i;
        Y0.f item3 = this.e;
        Y0.f$a$a item4 = new Y0.f$a$a((Object) item3);
        Class type = e4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item2.b((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item4);
        C3.n item5 = Y0.f.z();
        item5.info("Protection settings manager is initialized");
    }
}
