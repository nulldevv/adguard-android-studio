package U0;

/** OutboundProxyConfigProvider.kt */
public final class b$b extends kotlin.jvm.internal.r implements t7.a {
    public final I0.d$b$a e;
    public final U0.b i;

    public b$b(I0.d$b$a item, U0.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        I0.d$b$a item = this.e;
        I0.c item2 = item.a();
        U0.b item3 = this.i;
        X3.c item4 = U0.b.a(item3);
        String text = item4.c((X3.b) item2);
        String text2 = String.valueOf((Object) text);
        String[] array = new String[] {"Selected Outbound Proxy", text2};
        return f7.q.p((Object[]) array);
    }
}
