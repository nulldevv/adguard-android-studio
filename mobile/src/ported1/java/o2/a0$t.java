package o2;
import x.a;
import o2.a0;
import e7.E;

/** LowLevelSettingsCatalog.kt */
public final class a0$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a0 e;

    public a0$t(a0 item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        a0 item = this.e;
        a item2 = a0.h(item);
        item2.g(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
