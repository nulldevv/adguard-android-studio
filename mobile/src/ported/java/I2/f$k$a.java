package I2;

/** AddFilterRuleViewModel.kt */
public final class f$k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.f e;
    public final String i;

    public f$k$a(I2.f item, String text) {
        super(1);
        this.e = item;
        this.i = text;
    }

    public final I2.f$a a(I2.f$a config) {
        kotlin.jvm.internal.p.g((Object) config, "config");
        I2.f item = this.e;
        String text = this.i;
        I2.f$b item2 = I2.f.n(item, text);
        I2.f item3 = this.e;
        String text2 = this.i;
        I2.f.u(item3, text2);
        return I2.f$a.b(config, (T2.k) null, (C5.a) null, (T2.j) null, (java.util.Set) null, (java.util.List) null, (java.util.List) null, item2, 63, (Object) null);
    }

    public Object invoke(Object object) {
        I2.f$a item = (I2.f$a) object;
        I2.f$a item2 = this.a(item);
        return item2;
    }
}
