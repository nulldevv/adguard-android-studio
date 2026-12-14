package A2;

/** HttpResponseExtensions.kt */
public final class l$b$c extends kotlin.jvm.internal.r implements B6.a {
    public final T2.l e;

    public l$b$c(T2.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        T2.l item = this.e;
        int value = item.c();
        String text = String.valueOf(value);
        String[] array = new String[] {"Status code", text};
        return n6.q.p((Object[]) array);
    }
}
