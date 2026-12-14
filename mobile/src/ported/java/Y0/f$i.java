package Y0;

/** ProtectionSettingsManagerImpl.kt */
public final class f$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Y0.f e;

    public f$i(Y0.f item) {
        super(1);
        this.e = item;
    }

    public final void a(int value) {
        Y0.f item = this.e;
        item.xb(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
