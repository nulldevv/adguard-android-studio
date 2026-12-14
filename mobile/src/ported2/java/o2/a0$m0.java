package o2;
import y.c;
import o2.a0;
import o2.O$e;

/** LowLevelSettingsCatalog.kt */
public final class a0$m0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a0 e;

    public a0$m0(a0 item) {
        super(1);
        this.e = item;
    }

    public final O$e a(java.util.List value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        a0 item = this.e;
        c item2 = a0.i(item);
        item2.W0(value);
        return null;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        O$e item = this.a(list);
        return item;
    }
}
