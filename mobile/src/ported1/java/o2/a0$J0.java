package o2;
import o2.a0;
import o2.O$e;
import e.l;
import Y0.c;

/** LowLevelSettingsCatalog.kt */
public final class a0$J0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a0 e;

    public a0$J0(a0 item) {
        super(1);
        this.e = item;
    }

    public final O$e a(java.util.List value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        a0 item = this.e;
        c item2 = a0.n(item);
        boolean flag = item2.na(value);
        if (!flag) {
            int value2 = l.Ho;
            O$e item3 = new O$e(value2, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
            return item3;
        }
        return null;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        O$e item = this.a(list);
        return item;
    }
}
