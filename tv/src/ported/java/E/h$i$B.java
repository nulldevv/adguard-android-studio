package E;

/** FilteringLogEvents.kt */
public final class h$i$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.net.InetSocketAddress e;

    public h$i$B(java.net.InetSocketAddress inetSocketAddress) {
        super(1);
        this.e = inetSocketAddress;
    }

    public final void a(f3.b addressView) {
        kotlin.jvm.internal.p.f((Object) addressView, "addressView");
        java.net.InetSocketAddress inetSocketAddress = this.e;
        String text = inetSocketAddress.getHostString();
        addressView.b("host", text);
        java.net.InetSocketAddress inetSocketAddress2 = this.e;
        java.net.InetAddress inetAddress = inetSocketAddress2.getAddress();
        if (inetAddress == null) {
            java.net.InetSocketAddress inetSocketAddress3 = this.e;
            int value = inetSocketAddress3.getPort();
            Integer integer = Integer.valueOf(value);
            addressView.g("port", integer);
            return;
        }
        String text2 = inetAddress.getHostAddress();
        if (text2 == null) {
            java.net.InetSocketAddress inetSocketAddress4 = this.e;
            int value2 = inetSocketAddress4.getPort();
            Integer integer2 = Integer.valueOf(value2);
            addressView.g("port", integer2);
            return;
        }
        addressView.b("address", text2);
        java.net.InetSocketAddress inetSocketAddress5 = this.e;
        int value3 = inetSocketAddress5.getPort();
        Integer integer3 = Integer.valueOf(value3);
        addressView.g("port", integer3);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
