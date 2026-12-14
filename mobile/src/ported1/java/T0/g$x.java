package T0;

/** ProtectionManager.kt */
public final class g$x extends kotlin.jvm.internal.r implements t7.a {
    public final y.c$e e;

    public g$x(y.c$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        y.c$e item = this.e;
        if (item == null) {
            String text = String.valueOf(false);
            String[] array = new String[] {"DNS module enabled", text};
            return f7.q.p((Object[]) array);
        }
        String text2 = String.valueOf(true);
        String[] array2 = new String[] {"DNS module enabled", text2};
        return f7.q.p((Object[]) array2);
    }
}
