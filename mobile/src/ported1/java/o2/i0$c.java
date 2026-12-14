package o2;
import o2.i0;
import e7.E;
import I0.d;

/** ProxySettingsCatalog.kt */
public final class i0$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i0 e;

    public i0$c(i0 item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        i0 item = this.e;
        d item2 = i0.d(item);
        item2.s8(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
