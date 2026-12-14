package x3;

/** HttpResponseExtensions.kt */
public final class l$b$b extends kotlin.jvm.internal.r implements t7.a {
    public final Q3.l e;

    public l$b$b(Q3.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        Q3.l item = this.e;
        boolean flag = item.e();
        if (!flag) {
            String[] array = new String[] {"Success", "false"};
            return f7.q.p((Object[]) array);
        }
        String[] array2 = new String[] {"Success", "true"};
        return f7.q.p((Object[]) array2);
    }
}
