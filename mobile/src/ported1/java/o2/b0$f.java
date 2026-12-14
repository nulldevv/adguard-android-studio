package o2;
import o2.b0;
import e7.E;
import I0.d;

/** NetworkSettingsCatalog.kt */
public final class b0$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b0 e;

    public b0$f(b0 item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        b0 item = this.e;
        d item2 = b0.e(item);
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
