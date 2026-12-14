package I2;

/** AllowListViewModel.kt */
public final class g$e extends kotlin.jvm.internal.r implements t7.a {
    public final I2.g e;

    public g$e(I2.g item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        I2.g item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.g.e(item);
        String text = item2.x3();
        I2.g item3 = this.e;
        com.adguard.android.management.filtering.a item4 = I2.g.e(item3);
        String text2 = item4.D8();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            I2.g item5 = this.e;
            com.adguard.android.management.filtering.a item6 = I2.g.e(item5);
            I2.g item7 = this.e;
            com.adguard.android.management.filtering.a item8 = I2.g.e(item7);
            String text3 = item8.D8();
            item6.R1(text3);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
