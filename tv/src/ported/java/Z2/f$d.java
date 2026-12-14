package Z2;

/** Respawner.kt */
public final class f$d extends kotlin.jvm.internal.r implements B6.a {
    public final Z2.e e;

    public f$d(Z2.e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.a item = Z2.f.a();
        item.info("Configuring Boot modules...");
        Z2.e item2 = this.e;
        item2.c();
        F2.a item3 = Z2.f.a();
        item3.info("Boot modules configured");
    }
}
