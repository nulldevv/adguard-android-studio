package X2;

/** UserRulesViewModel.kt */
public final class c$s extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;

    public c$s(X2.c item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        X2.c item = this.e;
        y.c item2 = X2.c.f(item);
        boolean flag = item2.m();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
