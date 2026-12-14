package V0;

/** DnsProxyCreator.kt */
public final class a$b$d extends kotlin.jvm.internal.r implements t7.a {
    public final java.util.List e;

    public a$b$d(java.util.List list) {
        super(0);
        this.e = list;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        java.util.List list = this.e;
        String text = String.valueOf((Object) list);
        String[] array = new String[] {"DNS64 upstreams", text};
        return f7.q.p((Object[]) array);
    }
}
