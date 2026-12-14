package V0;

/** DnsProxyCreator.kt */
public final class a$b$b extends kotlin.jvm.internal.r implements t7.a {
    public final java.util.List e;

    public a$b$b(java.util.List list) {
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
        String[] array = new String[] {"Fallback upstreams", text};
        return f7.q.p((Object[]) array);
    }
}
