package I2;

/** FiltersGroupViewModel.kt */
public final class z$e extends kotlin.jvm.internal.r implements t7.a {
    public final I2.z e;
    public final p1.d i;
    public final int j;
    public final String k;

    public z$e(I2.z item, p1.d item2, int value, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.z item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.z.d(item);
        p1.d item3 = this.i;
        int value = this.j;
        String text = this.k;
        p1.d item4 = item2.c4(item3, value, text);
        if (item4 == null) {
            return;
        }
        I2.z item5 = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup = com.adguard.android.model.filter.FilterGroup.Custom;
        I2.z.e(item5, filterGroup, false);
    }
}
