package U0;

/** FilteringConfigProvider.kt */
public final class a$o extends kotlin.jvm.internal.r implements t7.a {
    public final C.d$d e;

    public a$o(C.d$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        C.d$d item = this.e;
        if (item == null) {
            String text = String.valueOf(false);
            String[] array = new String[] {"Extensions enabled", text};
            return f7.q.p((Object[]) array);
        }
        String text2 = String.valueOf(true);
        String[] array2 = new String[] {"Extensions enabled", text2};
        return f7.q.p((Object[]) array2);
    }
}
