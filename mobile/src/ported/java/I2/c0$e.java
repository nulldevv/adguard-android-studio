package I2;

/** UpdateChannelViewModel.kt */
public final class c0$e extends kotlin.jvm.internal.r implements t7.a {
    public final I2.c0 e;
    public final com.adguard.android.storage.UpdateChannel i;

    public c0$e(I2.c0 item, com.adguard.android.storage.UpdateChannel updateChannel) {
        super(0);
        this.e = item;
        this.i = updateChannel;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.c0 item = this.e;
        a1.a item2 = I2.c0.a(item);
        com.adguard.android.storage.UpdateChannel updateChannel = item2.k2();
        com.adguard.android.storage.UpdateChannel updateChannel2 = this.i;
        if (updateChannel2 != updateChannel) {
            I2.c0 item3 = this.e;
            a1.a item4 = I2.c0.a(item3);
            com.adguard.android.storage.UpdateChannel updateChannel3 = this.i;
            item4.q3(updateChannel3);
            I2.c0 item5 = this.e;
            com.adguard.android.storage.UpdateChannel updateChannel4 = this.i;
            int value = I2.c0.b(item5, updateChannel4);
            I2.c0 item6 = this.e;
            int value2 = I2.c0.b(item6, updateChannel);
            if (value >= value2) {
                I2.c0.d(item5, false);
                I2.c0 item7 = this.e;
                I2.c0.c(item7);
                return;
            }
            I2.c0.d(item5, true);
            I2.c0 item8 = this.e;
            I2.c0.c(item8);
            return;
        }
    }
}
