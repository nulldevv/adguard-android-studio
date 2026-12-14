package A2;

/** HttpResponseExtensions.kt */
public final class l$b$b extends kotlin.jvm.internal.r implements B6.a {
    public final T2.l e;

    public l$b$b(T2.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        T2.l item = this.e;
        boolean flag = item.e();
        if (!flag) {
            String[] array = new String[] {"Success", "false"};
            return n6.q.p((Object[]) array);
        }
        String[] array2 = new String[] {"Success", "true"};
        return n6.q.p((Object[]) array2);
    }
}
