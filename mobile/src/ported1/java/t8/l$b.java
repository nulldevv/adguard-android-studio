package t8;

/** StaticScopeForKotlinEnum.kt */
public final class l$b extends kotlin.jvm.internal.r implements t7.a {
    public final t8.l e;

    public l$b(t8.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        t8.l item = this.e;
        boolean flag = t8.l.i(item);
        if (!flag) {
            return f7.q.m();
        }
        t8.l item2 = this.e;
        J7.e item3 = t8.l.h(item2);
        J7.V item4 = m8.e.f(item3);
        java.util.List list = f7.q.q((Object) item4);
        return list;
    }
}
