package j4;

/** EndImage.kt */
public final class b$a {
    private b$a() {}

    public static void a(j4.b item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEndIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.e(value, flag);
            return;
        }
        item.e(value, false);
    }

    public static void b(j4.b item, android.graphics.drawable.Drawable drawable, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEndIcon");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.d(drawable, flag);
            return;
        }
        item.d(drawable, false);
    }
}
