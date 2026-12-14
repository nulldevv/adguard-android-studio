package J;

/** HttpsFilteringManager.kt */
public final class i$b {
    private i$b() {}

    public static void a(J.i item, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, String text, int value, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRule");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 4);
        if (value3 == 0) {
            item.J7(httpsFilteringMode, text, value);
            return;
        }
        item.J7(httpsFilteringMode, text, -1);
    }
}
