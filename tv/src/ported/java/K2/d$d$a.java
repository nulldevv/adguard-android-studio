package K2;

/** DnsServersManager.kt */
public final class d$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L2.b e;

    public d$d$a(L2.b item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        L2.b item = this.e;
        it.add((Object) item);
    }
}
