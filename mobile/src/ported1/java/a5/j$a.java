package a5;

/** SnackMessageBuilder.kt */
public final class j$a {
    private j$a() {}

    public static a5.j a(a5.j item, boolean flag, t7.a item2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCloseIcon");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.b(flag, item2);
        }
        return item.b(flag, (t7.a) null);
    }

    public static a5.j b(a5.j item, int value, boolean flag, int value2, Object object) {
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
