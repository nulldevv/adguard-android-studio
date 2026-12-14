package h;
import h.l;

/** ManagedAppsProvider.kt */
public final class l$a {
    private l$a() {}

    public static java.util.List a(l item, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideManagedAppsSync");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            return item.a(flag);
        }
        return item.a(true);
    }
}
