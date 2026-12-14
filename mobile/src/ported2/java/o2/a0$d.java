package o2;
import y.c;
import o2.a0;
import X4.b;
import X4.a;

/** LowLevelSettingsCatalog.kt */
public final class a0$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a0 e;

    public a0$d(a0 item) {
        super(1);
        this.e = item;
    }

    public final a a(boolean flag) {
        a0 item = this.e;
        c item2 = a0.i(item);
        boolean flag2 = item2.d2();
        return b.j(flag2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        a item2 = this.a(flag);
        return item2;
    }
}
