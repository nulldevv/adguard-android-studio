package j4;

/** StartImage.kt */
public final class d$a {
    private d$a() {}

    public static void a(j4.d item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStartIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.a(value, flag);
            return;
        }
        item.a(value, false);
    }

    public static void b(j4.d item, android.graphics.drawable.Drawable drawable, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStartIcon");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.b(drawable, flag);
            return;
        }
        item.b(drawable, false);
    }
}
