package M;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h$f$b extends kotlin.jvm.internal.r implements t7.a {
    public final k0.b e;

    public h$f$b(k0.b item) {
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
            String[] array = new String[] {"Timeline point ID", "unknown"};
            return f7.q.p((Object[]) array);
        }
        n4.n item2 = item.b();
        if (item2 == null) {
            String[] array2 = new String[] {"Timeline point ID", "unknown"};
            return f7.q.p((Object[]) array2);
        }
        int value = item2.b();
        Integer integer = Integer.valueOf(value);
        String text = integer.toString();
        if (text != null) {
            String[] array3 = new String[] {"Timeline point ID", text};
            return f7.q.p((Object[]) array3);
        }
        String[] array4 = new String[] {"Timeline point ID", "unknown"};
        return f7.q.p((Object[]) array4);
    }
}
