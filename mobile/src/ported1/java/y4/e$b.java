package y4;

/** DialogLaunchGuard.kt */
public final class e$b extends kotlin.jvm.internal.r implements t7.a {
    public final y4.e e;
    public final Integer i;

    public e$b(y4.e item, Integer integer) {
        super(0);
        this.e = item;
        this.i = integer;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        y4.e item = this.e;
        java.util.Set set = y4.e.a(item);
        Integer integer = this.i;
        set.remove((Object) integer);
    }
}
