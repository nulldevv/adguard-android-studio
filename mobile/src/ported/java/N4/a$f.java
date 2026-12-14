package N4;

/** AbstractRecyclerPackager.kt */
public final class a$f extends kotlin.jvm.internal.r implements t7.a {
    public final N4.a e;

    public a$f(N4.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        N4.a item = this.e;
        N4.i item2 = N4.a.e(item);
        if (item2 == null) {
            return "";
        }
        String text = item2.l();
        if (text != null) {
            return text;
        }
        return "";
    }
}
