package z3;

/** DialogLaunchGuard.kt */
public final class d$b extends kotlin.jvm.internal.r implements B6.a {
    public final z3.d e;
    public final Integer i;

    public d$b(z3.d item, Integer integer) {
        super(0);
        this.e = item;
        this.i = integer;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        z3.d item = this.e;
        java.util.Set set = z3.d.a(item);
        Integer integer = this.i;
        set.remove((Object) integer);
    }
}
