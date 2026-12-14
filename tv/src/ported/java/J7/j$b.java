package J7;

/** NewCapturedType.kt */
public final class j$b extends kotlin.jvm.internal.r implements B6.a {
    public final J7.j e;

    public j$b(J7.j item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        J7.j item = this.e;
        B6.a item2 = J7.j.c(item);
        if (item2 == null) {
            return null;
        }
        Object object = item2.invoke();
        java.util.List list = (java.util.List) object;
        return list;
    }
}
