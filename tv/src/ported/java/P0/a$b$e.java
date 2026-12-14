package P0;

/** DnsProxyCreator.kt */
public final class a$b$e extends kotlin.jvm.internal.r implements B6.a {
    public final boolean e;

    public a$b$e(boolean flag) {
        super(0);
        this.e = flag;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        boolean flag = this.e;
        String text = String.valueOf(flag);
        String[] array = new String[] {"Need set up DNS64", text};
        return n6.q.p((Object[]) array);
    }
}
