package x3;

/** HttpResponseExtensions.kt */
public final class l$b$d extends kotlin.jvm.internal.r implements t7.a {
    public final Q3.l e;

    public l$b$d(Q3.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        x5.s item = x5.s.a;
        Q3.l item2 = this.e;
        String text = item2.a();
        if (text != null) {
            String text2 = item.m(text);
            String[] array = new String[] {"Response", text2};
            return f7.q.p((Object[]) array);
        }
        String text3 = item.m("");
        String[] array2 = new String[] {"Response", text3};
        return f7.q.p((Object[]) array2);
    }
}
