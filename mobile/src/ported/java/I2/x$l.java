package I2;

/** FilterDetailsViewModel.kt */
public final class x$l extends kotlin.jvm.internal.r implements t7.a {
    public final I2.x e;
    public final int i;
    public final boolean j;

    public x$l(I2.x item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.x item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.x.a(item);
        int value = this.i;
        p1.d item3 = item2.L3(value);
        if (item3 == null) {
            return;
        }
        I2.x item4 = this.e;
        boolean flag = this.j;
        com.adguard.android.management.filtering.a item5 = I2.x.a(item4);
        item5.A6(item3, flag);
    }
}
