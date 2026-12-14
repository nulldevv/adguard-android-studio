package W3;

/** Respawner.kt */
public final class f$d extends kotlin.jvm.internal.r implements t7.a {
    public final W3.e e;

    public f$d(W3.e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.a item = W3.f.a();
        item.info("Configuring Boot modules...");
        W3.e item2 = this.e;
        item2.c();
        C3.a item3 = W3.f.a();
        item3.info("Boot modules configured");
    }
}
