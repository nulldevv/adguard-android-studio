package I2;

/** AllowListViewModel.kt */
public final class g$d extends kotlin.jvm.internal.r implements t7.a {
    public final I2.g e;

    public g$d(I2.g item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        I2.g item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.g.e(item);
        String text = item2.D8();
        int value = ((CharSequence) text).length();
        if (value != 0) {
            I2.g item3 = this.e;
            com.adguard.android.management.filtering.a item4 = I2.g.e(item3);
            item4.R1("");
            I2.g item5 = this.e;
            com.adguard.android.management.filtering.a item6 = I2.g.e(item5);
            item6.v9("");
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
