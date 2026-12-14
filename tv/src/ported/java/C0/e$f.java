package C0;

/** OutboundProxyManagerImpl.kt */
public final class e$f {
    public final String a;
    public final C0.e b;

    public e$f(C0.e item) {
        this.b = item;
        this.a = "server";
    }

    public static final String a(C0.e$f item) {
        return item.a;
    }

    public final void b() {
        this.e();
        this.c();
        this.d();
    }

    public final void c() {
        C0.e item = this.b;
        k.b item2 = C0.e.S1(item);
        C0.e item3 = this.b;
        C0.e$f$a item4 = new C0.e$f$a(this, item3);
        item2.T0("proxy_default", (k.a) item4);
    }

    public final void d() {
        C0.e item = this.b;
        k.b item2 = C0.e.S1(item);
        C0.e item3 = this.b;
        C0.e$f$b item4 = new C0.e$f$b(this, item3);
        item2.T0("proxy_remove", (k.a) item4);
    }

    public final void e() {
        C0.e item = this.b;
        k.b item2 = C0.e.S1(item);
        C0.e item3 = this.b;
        C0.e$f$c item4 = new C0.e$f$c(item3);
        item2.T0("proxy_state", (k.a) item4);
    }
}
