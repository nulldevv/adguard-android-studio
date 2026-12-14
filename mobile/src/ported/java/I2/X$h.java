package I2;

/** RegionalListsViewModel.kt */
public final class X$h extends kotlin.jvm.internal.r implements t7.a {
    public final I2.X e;
    public final boolean i;
    public final kotlin.jvm.functions.Function1 j;

    public X$h(I2.X item, boolean flag, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = flag;
        this.j = function1;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.X item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.X.c(item);
        boolean flag = this.i;
        item2.e9(flag);
        I2.X item3 = this.e;
        kotlin.jvm.functions.Function1 function1 = this.j;
        I2.X.e(item3, function1);
    }
}
