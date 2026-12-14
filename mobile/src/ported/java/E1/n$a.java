package E1;
import E1.n;
import C.a;

/** ExtensionsSettingsStorage.kt */
public final class n$a {
    private n$a() {}

    public static void a(n item, a item2, int value, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExtension");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.c(item2, value);
            return;
        }
        item.c(item2, -1);
    }
}
