package H3;

/** DnsServersManager.kt */
public final class d$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.b e;

    public d$d$a(I3.b item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I3.b item = this.e;
        it.add((Object) item);
    }
}
