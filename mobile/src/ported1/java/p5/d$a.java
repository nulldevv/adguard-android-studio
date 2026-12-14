package p5;

/** EndImage.kt */
public final class d$a {
    private d$a() {}

    public static void a(p5.d item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEndIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.j(value, flag);
            return;
        }
        item.j(value, false);
    }

    public static void b(p5.d item, android.graphics.drawable.Drawable drawable, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEndIcon");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.h(drawable, flag);
            return;
        }
        item.h(drawable, false);
    }
}
