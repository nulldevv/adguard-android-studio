package p5;

/** StartImage.kt */
public final class l$a {
    private l$a() {}

    public static void a(p5.l item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStartIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.b(value, flag);
            return;
        }
        item.b(value, false);
    }

    public static void b(p5.l item, android.graphics.drawable.Drawable drawable, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStartIcon");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.g(drawable, flag);
            return;
        }
        item.g(drawable, false);
    }
}
