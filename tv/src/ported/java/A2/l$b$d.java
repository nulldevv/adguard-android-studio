package A2;

/** HttpResponseExtensions.kt */
public final class l$b$d extends kotlin.jvm.internal.r implements B6.a {
    public final T2.l e;

    public l$b$d(T2.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        t4.s item = t4.s.a;
        T2.l item2 = this.e;
        String text = item2.a();
        if (text != null) {
            String text2 = item.m(text);
            String[] array = new String[] {"Response", text2};
            return n6.q.p((Object[]) array);
        }
        String text3 = item.m("");
        String[] array2 = new String[] {"Response", text3};
        return n6.q.p((Object[]) array2);
    }
}
