package I0;

/** OutboundProxyManagerImpl.kt */
public final class f$f {
    public final String a;
    public final I0.f b;

    public f$f(I0.f item) {
        this.b = item;
        this.a = "server";
    }

    public static final String a(I0.f$f item) {
        return item.a;
    }

    public final void b() {
        this.e();
        this.c();
        this.d();
    }

    public final void c() {
        I0.f item = this.b;
        m.b item2 = I0.f.K1(item);
        I0.f item3 = this.b;
        I0.f$f$a item4 = new I0.f$f$a(this, item3);
        item2.K9("proxy_default", (m.a) item4);
    }

    public final void d() {
        I0.f item = this.b;
        m.b item2 = I0.f.K1(item);
        I0.f item3 = this.b;
        I0.f$f$b item4 = new I0.f$f$b(this, item3);
        item2.K9("proxy_remove", (m.a) item4);
    }

    public final void e() {
        I0.f item = this.b;
        m.b item2 = I0.f.K1(item);
        I0.f item3 = this.b;
        I0.f$f$c item4 = new I0.f$f$c(item3);
        item2.K9("proxy_state", (m.a) item4);
    }
}
