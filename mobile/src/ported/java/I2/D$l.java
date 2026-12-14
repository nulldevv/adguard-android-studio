package I2;
import H.z;

/** FirewallNotificationsSettingsViewModel.kt */
public final class D$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final int e;

    public D$l(int value) {
        super(2);
        this.e = value;
    }

    public final Boolean a(int value, z item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        int value2 = this.e;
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
