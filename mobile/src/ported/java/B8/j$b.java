package B8;

/** NewCapturedType.kt */
public final class j$b extends kotlin.jvm.internal.r implements t7.a {
    public final B8.j e;

    public j$b(B8.j item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        B8.j item = this.e;
        t7.a item2 = B8.j.c(item);
        if (item2 == null) {
            return null;
        }
        Object object = item2.invoke();
        java.util.List list = (java.util.List) object;
        return list;
    }
}
