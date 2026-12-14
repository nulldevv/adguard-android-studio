package H3;

/** DnsServersManager.kt */
public final class d$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;

    public d$j$a(java.util.List list) {
        super(1);
        this.e = list;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        it.clear();
        java.util.List list = this.e;
        it.addAll((java.util.Collection) list);
    }
}
