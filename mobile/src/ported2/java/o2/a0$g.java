package o2;
import o2.a0;
import X4.b;
import X4.a;
import J.l;
import J.i;

/** LowLevelSettingsCatalog.kt */
public final class a0$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a0 e;

    public a0$g(a0 item) {
        super(1);
        this.e = item;
    }

    public final a a(boolean flag) {
        a0 item = this.e;
        i item2 = a0.k(item);
        l item3 = item2.B4();
        boolean flag2 = item3.f();
        return b.j(flag2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        a item2 = this.a(flag);
        return item2;
    }
}
