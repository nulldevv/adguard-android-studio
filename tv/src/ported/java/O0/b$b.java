package O0;

/** OutboundProxyConfigProvider.kt */
public final class b$b extends kotlin.jvm.internal.r implements B6.a {
    public final C0.d$b$a e;
    public final O0.b i;

    public b$b(C0.d$b$a item, O0.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        C0.d$b$a item = this.e;
        C0.c item2 = item.a();
        O0.b item3 = this.i;
        a3.c item4 = O0.b.a(item3);
        String text = item4.c((a3.b) item2);
        String text2 = String.valueOf((Object) text);
        String[] array = new String[] {"Selected Outbound Proxy", text2};
        return n6.q.p((Object[]) array);
    }
}
