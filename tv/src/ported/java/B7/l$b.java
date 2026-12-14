package B7;

/** StaticScopeForKotlinEnum.kt */
public final class l$b extends kotlin.jvm.internal.r implements B6.a {
    public final B7.l e;

    public l$b(B7.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        B7.l item = this.e;
        boolean flag = B7.l.i(item);
        if (!flag) {
            return n6.q.m();
        }
        B7.l item2 = this.e;
        R6.e item3 = B7.l.h(item2);
        R6.V item4 = u7.e.f(item3);
        java.util.List list = n6.q.q((Object) item4);
        return list;
    }
}
