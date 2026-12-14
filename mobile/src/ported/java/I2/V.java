package I2;

/** ProxyServerViewModel.kt */
public final class V extends androidx.lifecycle.ViewModel {
    public final I0.d a;
    public final g5.l b;
    public final C5.b c;
    public final m3.L d;

    public V(I0.d outboundProxyManager, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) outboundProxyManager, "outboundProxyManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = outboundProxyManager;
        g5.l item = new g5.l();
        this.b = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.c = item2;
        m3.L item3 = threading.b("proxy-server-view-model");
        this.d = item3;
    }

    public static final I0.d a(I2.V item) {
        return item.a;
    }

    public static final void b(I2.V item) {
        item.e();
    }

    private final void e() {
        I0.d item = this.a;
        boolean flag = item.f0();
        C5.b item2 = this.c;
        I0.d item3 = this.a;
        java.util.List list = item3.p2();
        I0.d item4 = this.a;
        I0.c item5 = item4.h5();
        X4.a item6 = X4.b.j(flag);
        I2.V$a item7 = new I2.V$a(flag, list, item5, item6);
        item2.e((Object) item7);
        g5.l item8 = this.b;
        C5.b item9 = this.c;
        ((androidx.lifecycle.MutableLiveData) item8).postValue((Object) item9);
    }

    public final g5.l c() {
        return this.b;
    }

    public final void d() {
        m3.L item = this.d;
        I2.V$b item2 = new I2.V$b(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final int f(I0.c outboundProxy) {
        kotlin.jvm.internal.p.g((Object) outboundProxy, "outboundProxy");
        m3.L item = this.d;
        I2.V$c item2 = new I2.V$c(outboundProxy, this);
        m3.s item3 = m3.Q.a((m3.P) item, (t7.a) item2);
        Object object = item3.c();
        Number number = (Number) object;
        return number.intValue();
    }

    public final void g(I0.c outboundProxy, int value) {
        kotlin.jvm.internal.p.g((Object) outboundProxy, "outboundProxy");
        m3.L item = this.d;
        I2.V$d item2 = new I2.V$d(this, outboundProxy, value);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void h(I0.c outboundProxy) {
        kotlin.jvm.internal.p.g((Object) outboundProxy, "outboundProxy");
        m3.L item = this.d;
        I2.V$e item2 = new I2.V$e(this, outboundProxy);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void i(I0.c outboundProxy) {
        kotlin.jvm.internal.p.g((Object) outboundProxy, "outboundProxy");
        m3.L item = this.d;
        I2.V$f item2 = new I2.V$f(this, outboundProxy);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void j(boolean flag) {
        m3.L item = this.d;
        I2.V$g item2 = new I2.V$g(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }
}
