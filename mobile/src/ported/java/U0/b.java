package U0;

/** OutboundProxyConfigProvider.kt */
public final class b {
    public final X3.c a;

    public b(X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = jsonSerializer;
    }

    public static final X3.c a(U0.b item) {
        return item.a;
    }

    public final void b(U3.e tablePrinterPackager, I0.d$b$a item) {
        kotlin.jvm.internal.p.g((Object) tablePrinterPackager, "tablePrinterPackager");
        U0.b$a item2 = new U0.b$a(item);
        tablePrinterPackager.i((t7.a) item2);
        if (item == null) {
            return;
        }
        U0.b$b item3 = new U0.b$b(item, this);
        tablePrinterPackager.i((t7.a) item3);
    }

    public final I0.c c(int value, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) text, "username");
        kotlin.jvm.internal.p.g((Object) text2, "password");
        Integer integer = Integer.valueOf(51022);
        com.adguard.corelibs.network.OutboundProxyMode outboundProxyMode = com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
        I0.c$a item = new I0.c$a("127.0.0.1", value, outboundProxyMode, text, text2, true, false, true, false, 320, (kotlin.jvm.internal.h) null);
        return new I0.c(integer, "AdGuard VPN Proxy", item, false);
    }
}
