package M;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h$f$c extends kotlin.jvm.internal.r implements t7.a {
    public final N.a e;

    public h$f$c(N.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        N.a item = this.e;
        String text = item.f();
        if (text != null) {
            String[] array = new String[] {"App version", text};
            return f7.q.p((Object[]) array);
        }
        String[] array2 = new String[] {"App version", "unknown"};
        return f7.q.p((Object[]) array2);
    }
}
