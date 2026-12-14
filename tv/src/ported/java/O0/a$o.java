package O0;

/** FilteringConfigProvider.kt */
public final class a$o extends kotlin.jvm.internal.r implements B6.a {
    public final A.f$a e;

    public a$o(A.f$a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        A.f$a item = this.e;
        if (item == null) {
            String text = String.valueOf(false);
            String[] array = new String[] {"Extensions enabled", text};
            return n6.q.p((Object[]) array);
        }
        String text2 = String.valueOf(true);
        String[] array2 = new String[] {"Extensions enabled", text2};
        return n6.q.p((Object[]) array2);
    }
}
