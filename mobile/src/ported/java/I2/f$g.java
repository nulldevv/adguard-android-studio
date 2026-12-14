package I2;

/** AddFilterRuleViewModel.kt */
public final class f$g extends kotlin.jvm.internal.r implements t7.a {
    public final I2.f e;
    public final T2.i i;
    public final boolean j;

    public f$g(I2.f item, T2.i item2, boolean flag) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.f item = this.e;
        T2.c item2 = I2.f.q(item);
        if (item2 != null) {
            I2.f item3 = this.e;
            f5.a item4 = I2.f.t(item3);
            I2.f item5 = this.e;
            T2.i item6 = this.i;
            boolean flag = this.j;
            I2.f$g$a item7 = new I2.f$g$a(item2, item5, item6, flag);
            item4.d((kotlin.jvm.functions.Function1) item7);
            return;
        }
    }
}
