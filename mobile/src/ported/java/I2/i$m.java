package I2;

/** AppDetailsViewModel.kt */
public final class i$m extends kotlin.jvm.internal.r implements t7.a {
    public final I2.i e;
    public final boolean i;

    public i$m(I2.i item, boolean flag) {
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
        I2.i item = this.e;
        Integer integer = I2.i.h(item);
        if (integer == null) {
            return;
        }
        I2.i item2 = this.e;
        boolean flag = this.i;
        int value = ((Number) integer).intValue();
        com.adguard.android.management.filtering.a item3 = I2.i.d(item2);
        m3.s item4 = item3.t6(value, flag);
        item4.c();
    }
}
