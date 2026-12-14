package X2;

/** UserRulesViewModel.kt */
public final class c$o extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;

    public c$o(X2.c item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        X2.c item = this.e;
        com.adguard.android.management.filtering.a item2 = X2.c.g(item);
        boolean flag = item2.C0();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
