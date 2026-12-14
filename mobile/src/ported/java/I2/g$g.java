package I2;

/** AllowListViewModel.kt */
public final class g$g extends kotlin.jvm.internal.r implements t7.a {
    public final I2.g e;

    public g$g(I2.g item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        I2.g item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.g.e(item);
        String text = item2.x3();
        int value = ((CharSequence) text).length();
        if (value != 0) {
            I2.g item3 = this.e;
            com.adguard.android.management.filtering.a item4 = I2.g.e(item3);
            item4.R1("");
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
