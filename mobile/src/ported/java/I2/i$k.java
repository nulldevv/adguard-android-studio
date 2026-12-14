package I2;

/** AppDetailsViewModel.kt */
public final class i$k extends kotlin.jvm.internal.r implements t7.a {
    public final I2.i e;

    public i$k(I2.i item) {
        super(0);
        this.e = item;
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
        int value = ((Number) integer).intValue();
        I2.i.j(item2, value);
    }
}
