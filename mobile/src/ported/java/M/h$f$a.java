package M;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h$f$a extends kotlin.jvm.internal.r implements t7.a {
    public final k0.b e;

    public h$f$a(k0.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        k0.b item = this.e;
        if (item == null) {
            String[] array = new String[] {"Terminal ID", "unknown"};
            return f7.q.p((Object[]) array);
        }
        int value = item.getId();
        Integer integer = Integer.valueOf(value);
        String text = integer.toString();
        if (text != null) {
            String[] array2 = new String[] {"Terminal ID", text};
            return f7.q.p((Object[]) array2);
        }
        String[] array3 = new String[] {"Terminal ID", "unknown"};
        return f7.q.p((Object[]) array3);
    }
}
