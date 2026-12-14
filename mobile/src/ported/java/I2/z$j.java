package I2;

/** FiltersGroupViewModel.kt */
public final class z$j extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final I2.z i;

    public z$j(String text, I2.z item) {
        super(0);
        this.e = text;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        x5.y item = x5.y.a;
        String text = this.e;
        boolean flag = item.h(text);
        if (!flag) {
            I2.z item2 = this.i;
            com.adguard.android.management.filtering.a item3 = I2.z.d(item2);
            String text2 = this.e;
            item3.o3(text2);
            return;
        }
        I2.z item4 = this.i;
        String text3 = this.e;
        String text4 = I2.z.c(item4, text3);
        I2.z item5 = this.i;
        com.adguard.android.management.filtering.a item6 = I2.z.d(item5);
        item6.o3(text4);
    }
}
