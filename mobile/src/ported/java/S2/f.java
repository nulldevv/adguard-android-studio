package S2;

/** ProxyServerEditViewModel.kt */
public final class f extends androidx.lifecycle.ViewModel {
    public final I0.d a;
    public final g5.l b;
    public final g5.l c;
    public final C5.b d;
    public final m3.L e;

    public f(I0.d outboundProxyManager, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) outboundProxyManager, "outboundProxyManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = outboundProxyManager;
        g5.l item = new g5.l();
        this.b = item;
        g5.l item2 = new g5.l();
        this.c = item2;
        C5.b item3 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.d = item3;
        m3.L item4 = threading.b("proxy-server-vm");
        this.e = item4;
    }

    public static final I0.d a(S2.f item) {
        return item.a;
    }

    public static final void b(S2.f item) {
        item.i();
    }

    private final void i() {
        I0.d item = this.a;
        boolean flag = item.f0();
        C5.b item2 = this.d;
        X4.a item3 = X4.b.j(flag);
        S2.f$a item4 = new S2.f$a(flag, item3);
        item2.e((Object) item4);
        g5.l item5 = this.c;
        C5.b item6 = this.d;
        ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item6);
    }

    public final void c(I0.c outboundProxy) {
        kotlin.jvm.internal.p.g((Object) outboundProxy, "outboundProxy");
        m3.L item = this.e;
        S2.f$c item2 = new S2.f$c(this, outboundProxy);
        ((m3.P) item).d((t7.a) item2);
    }

    public final boolean d() {
        m3.L item = this.e;
        S2.f$d item2 = new S2.f$d(this);
        m3.s item3 = m3.Q.a((m3.P) item, (t7.a) item2);
        Object object = item3.c();
        Boolean item4 = (Boolean) object;
        return item4.booleanValue();
    }

    public final g5.l e() {
        return this.b;
    }

    public final g5.l f() {
        return this.c;
    }

    public final I0.c g(int value) {
        m3.L item = this.e;
        S2.f$e item2 = new S2.f$e(this, value);
        Object object = item.b((t7.a) item2);
        C5.b item3 = (C5.b) object;
        Object object2 = item3.a();
        return (I0.c) object2;
    }

    public final void h() {
        m3.L item = this.e;
        S2.f$f item2 = new S2.f$f(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void j(int value) {
        m3.L item = this.e;
        S2.f$g item2 = new S2.f$g(this, value);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void k(I0.c outboundProxy, boolean flag) {
        kotlin.jvm.internal.p.g((Object) outboundProxy, "outboundProxy");
        m3.L item = this.e;
        S2.f$h item2 = new S2.f$h(this, outboundProxy, flag);
        m3.s item3 = m3.Q.a((m3.P) item, (t7.a) item2);
        item3.c();
    }

    public final void l(boolean flag) {
        m3.L item = this.e;
        S2.f$i item2 = new S2.f$i(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }
}
