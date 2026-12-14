package X3;

/** SnackMessageBuilder.kt */
public final class h$a {
    private h$a() {}

    public static X3.h a(X3.h item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: icon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            return item.a(value, flag);
        }
        return item.a(value, false);
    }
}
