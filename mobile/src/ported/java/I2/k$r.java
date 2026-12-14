package I2;

/** AppsManagementViewModel.kt */
public final class k$r extends kotlin.jvm.internal.r implements t7.a {
    public final I2.k e;
    public final java.util.List i;
    public final boolean j;

    public k$r(I2.k item, java.util.List list, boolean flag) {
        super(0);
        this.e = item;
        this.i = list;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.k item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.k.f(item);
        java.util.List list = this.i;
        boolean flag = this.j;
        m3.s item3 = item2.w7(list, flag);
        item3.c();
        I2.k item4 = this.e;
        I2.k.o(item4);
    }
}
