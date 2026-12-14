package I2;
import H.z;
import H.C;

/** QuickActionsViewModel.kt */
public final class W$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final C e;

    public W$k(C item) {
        super(2);
        this.e = item;
    }

    public final Boolean a(int value, z item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        C item2 = this.e;
        int value2 = item2.b();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        z item = (z) object2;
        Boolean item2 = this.a(value, item);
        return item2;
    }
}
