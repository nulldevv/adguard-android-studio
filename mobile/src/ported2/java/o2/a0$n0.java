package o2;
import o2.a0;
import e7.E;
import I0.d;

/** LowLevelSettingsCatalog.kt */
public final class a0$n0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a0 e;

    public a0$n0(a0 item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        a0 item = this.e;
        d item2 = a0.l(item);
        item2.Ga(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
