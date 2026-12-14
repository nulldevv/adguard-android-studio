package o2;
import o2.i0;
import X4.a;
import I0.d;

/** ProxySettingsCatalog.kt */
public final class i0$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i0 e;

    public i0$e(i0 item) {
        super(1);
        this.e = item;
    }

    public final a a(boolean flag) {
        i0 item = this.e;
        d item2 = i0.d(item);
        boolean flag2 = item2.f0();
        return i0.f(item, flag2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        a item2 = this.a(flag);
        return item2;
    }
}
