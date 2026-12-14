package t1;
import t1.n;
import A.a;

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
            item.a(item2, value);
            return;
        }
        item.a(item2, -1);
    }
}
