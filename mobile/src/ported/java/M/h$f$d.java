package M;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h$f$d extends kotlin.jvm.internal.r implements t7.a {
    public final N.a e;

    public h$f$d(N.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        N.a item = this.e;
        java.util.Date date = item.c();
        if (date == null) {
            String[] array = new String[] {"Date when settings exported", "unknown"};
            return f7.q.p((Object[]) array);
        }
        String text = date.toString();
        if (text != null) {
            String[] array2 = new String[] {"Date when settings exported", text};
            return f7.q.p((Object[]) array2);
        }
        String[] array3 = new String[] {"Date when settings exported", "unknown"};
        return f7.q.p((Object[]) array3);
    }
}
