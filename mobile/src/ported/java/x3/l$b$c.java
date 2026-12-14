package x3;

/** HttpResponseExtensions.kt */
public final class l$b$c extends kotlin.jvm.internal.r implements t7.a {
    public final Q3.l e;

    public l$b$c(Q3.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        Q3.l item = this.e;
        int value = item.c();
        String text = String.valueOf(value);
        String[] array = new String[] {"Status code", text};
        return f7.q.p((Object[]) array);
    }
}
