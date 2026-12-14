package I2;

/** AdBlockingViewModel.kt */
public final class d$e extends kotlin.jvm.internal.r implements t7.a {
    public final I2.d e;
    public final boolean i;

    public d$e(I2.d item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.d item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.d.c(item);
        boolean flag = this.i;
        item2.e9(flag);
    }
}
