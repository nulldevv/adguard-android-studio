package y4;

/** DialogLaunchGuard.kt */
public final class e$c extends kotlin.jvm.internal.r implements t7.a {
    public final y4.e e;
    public final Integer i;

    public e$c(y4.e item, Integer integer) {
        super(0);
        this.e = item;
        this.i = integer;
    }

    public final Boolean invokeTyped() {
        y4.e item = this.e;
        java.util.Set set = y4.e.a(item);
        Integer integer = this.i;
        boolean flag = set.add((Object) integer);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
