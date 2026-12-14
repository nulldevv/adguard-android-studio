package Q2;

/** PlusStateProviderImpl.kt */
public final class a {
    public final K0.a a;
    public final m3.L b;
    public final g5.l c;

    public a(K0.a plusManager, m3.N threading) {
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = plusManager;
        m3.L item = threading.b("plus-state-provider-impl");
        this.b = item;
        g5.l item2 = new g5.l();
        this.c = item2;
    }

    public static final K0.a a(Q2.a item) {
        return item.a;
    }

    public g5.l b() {
        return this.c;
    }

    public void c() {
        m3.L item = this.b;
        Q2.a$a item2 = new Q2.a$a(this);
        ((m3.P) item).d((t7.a) item2);
    }
}
