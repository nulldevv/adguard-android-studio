package z3;

/** DialogLaunchGuard.kt */
public final class d$c extends kotlin.jvm.internal.r implements B6.a {
    public final z3.d e;
    public final Integer i;

    public d$c(z3.d item, Integer integer) {
        super(0);
        this.e = item;
        this.i = integer;
    }

    public final Boolean invokeTyped() {
        z3.d item = this.e;
        java.util.Set set = z3.d.a(item);
        Integer integer = this.i;
        boolean flag = set.add((Object) integer);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
