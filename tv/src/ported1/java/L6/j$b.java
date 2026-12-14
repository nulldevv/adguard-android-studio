package L6;

/** KCallableImpl.kt */
public final class j$b extends kotlin.jvm.internal.r implements B6.a {
    public final L6.j e;

    public j$b(L6.j item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        L6.j item = this.e;
        R6.b item2 = item.F();
        return L6.N.e((S6.a) item2);
    }
}
