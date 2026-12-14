package I2;

/** QuickActionsViewModel.kt */
public final class W$l extends kotlin.jvm.internal.r implements t7.a {
    public final I2.W e;
    public final I2.W$b i;

    public W$l(I2.W item, I2.W$b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.W item = this.e;
        I2.W$b item2 = this.i;
        I2.W.o(item, item2);
        I2.W item3 = this.e;
        java.util.HashMap hashMap = I2.W.i(item3);
        if (hashMap == null) {
            return;
        }
        I2.W item4 = this.e;
        I2.W.m(item4, (java.util.Map) hashMap, false);
    }
}
