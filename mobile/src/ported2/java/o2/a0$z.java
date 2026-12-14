package o2;
import y.c;
import o2.a0;

/** LowLevelSettingsCatalog.kt */
public final class a0$z extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a0 e;

    public a0$z(a0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(Long item) {
        a0 item2 = this.e;
        c item3 = a0.i(item2);
        boolean flag = item3.H9(item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Long item = (Long) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
