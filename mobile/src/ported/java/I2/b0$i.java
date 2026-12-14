package I2;

/** TrackingProtectionViewModel.kt */
public final class b0$i extends kotlin.jvm.internal.r implements t7.a {
    public final I2.b0 e;
    public final String i;

    public b0$i(I2.b0 item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.b0 item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.b0.c(item);
        String text = item2.t3();
        String text2 = this.i;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            I2.b0 item3 = this.e;
            com.adguard.android.management.filtering.a item4 = I2.b0.c(item3);
            String text3 = this.i;
            item4.b4(text3);
            return;
        }
    }
}
