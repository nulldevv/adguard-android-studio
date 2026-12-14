package M;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h$f$e extends kotlin.jvm.internal.r implements t7.a {
    public final N.a e;

    public h$f$e(N.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        N.a item = this.e;
        String text = item.e();
        if (text != null) {
            String[] array = new String[] {"Platform", text};
            return f7.q.p((Object[]) array);
        }
        String[] array2 = new String[] {"Platform", "unknown"};
        return f7.q.p((Object[]) array2);
    }
}
