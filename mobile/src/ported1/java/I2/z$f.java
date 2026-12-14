package I2;

/** FiltersGroupViewModel.kt */
public final class z$f extends kotlin.jvm.internal.r implements t7.a {
    public final I2.z e;
    public final com.adguard.android.model.filter.FilterGroup i;

    public z$f(I2.z item, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(0);
        this.e = item;
        this.i = filterGroup;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.z item = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup = this.i;
        I2.z.e(item, filterGroup, false);
    }
}
