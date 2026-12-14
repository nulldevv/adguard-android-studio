package U0;

/** OutboundProxyConfigProvider.kt */
public final class b$a extends kotlin.jvm.internal.r implements t7.a {
    public final I0.d$b$a e;

    public b$a(I0.d$b$a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        I0.d$b$a item = this.e;
        if (item == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("$");
            stringBuilder.append(false);
            String text = stringBuilder.toString();
            String[] array = new String[] {"Outbound Proxy enabled", text};
            return f7.q.p((Object[]) array);
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("$");
        stringBuilder2.append(true);
        String text2 = stringBuilder2.toString();
        String[] array2 = new String[] {"Outbound Proxy enabled", text2};
        return f7.q.p((Object[]) array2);
    }
}
