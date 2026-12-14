package D7;

/** KCallableImpl.kt */
public final class j$b extends kotlin.jvm.internal.r implements t7.a {
    public final D7.j e;

    public j$b(D7.j item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        D7.j item = this.e;
        J7.b item2 = item.F();
        return D7.N.e((K7.a) item2);
    }
}
