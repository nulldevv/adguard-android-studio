package O0;

/** OutboundProxyConfigProvider.kt */
public final class b {
    public final a3.c a;

    public b(a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = jsonSerializer;
    }

    public static final a3.c a(O0.b item) {
        return item.a;
    }

    public final void b(X2.e tablePrinterPackager, C0.d$b$a item) {
        kotlin.jvm.internal.p.f((Object) tablePrinterPackager, "tablePrinterPackager");
        O0.b$a item2 = new O0.b$a(item);
        tablePrinterPackager.i((B6.a) item2);
        if (item == null) {
            return;
        }
        O0.b$b item3 = new O0.b$b(item, this);
        tablePrinterPackager.i((B6.a) item3);
    }

    public final C0.c c(int value, String text, String text2) {
        kotlin.jvm.internal.p.f((Object) text, "username");
        kotlin.jvm.internal.p.f((Object) text2, "password");
        Integer integer = Integer.valueOf(51022);
        com.adguard.corelibs.network.OutboundProxyMode outboundProxyMode = com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
        C0.c$a item = new C0.c$a("127.0.0.1", value, outboundProxyMode, text, text2, true, false, true, false, 320, (kotlin.jvm.internal.h) null);
        return new C0.c(integer, "AdGuard VPN Proxy", item, false);
    }
}
