package S0;

/** ProtectionSettingsManagerImpl.kt */
public final class d$a extends kotlin.jvm.internal.r implements B6.a {
    public final S0.d e;
    public final p2.e i;

    public d$a(S0.d item, p2.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        S0.d item = this.e;
        S0.d.S1(item);
        p2.e item2 = this.i;
        S0.d item3 = this.e;
        S0.d$a$a item4 = new S0.d$a$a((Object) item3);
        Class type = h3.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item2.c((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item4);
        F2.n item5 = S0.d.O0();
        item5.info("Protection settings manager is initialized");
    }
}
