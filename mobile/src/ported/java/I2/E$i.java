package I2;

/** FirewallRuleDetailsViewModel.kt */
public final class E$i extends kotlin.jvm.internal.r implements t7.a {
    public final I2.E e;
    public final int i;
    public final android.content.Context j;

    public E$i(I2.E item, int value, android.content.Context context) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = context;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.E item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.E.c(item);
        int value = this.i;
        m3.s item3 = item2.O5(value, true);
        item3.c();
        I2.E item4 = this.e;
        android.content.Context context = this.j;
        int value2 = this.i;
        I2.E.l(item4, context, value2, false, 4, (Object) null);
    }
}
