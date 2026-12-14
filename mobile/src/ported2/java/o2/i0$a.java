package o2;

/** ProxySettingsCatalog.kt */
public final class i0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.i0 e;

    public i0$a(o2.i0 item) {
        super(1);
        this.e = item;
    }

    public final X4.a a(boolean flag) {
        o2.i0 item = this.e;
        return o2.i0.f(item, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        X4.a item2 = this.a(flag);
        return item2;
    }
}
