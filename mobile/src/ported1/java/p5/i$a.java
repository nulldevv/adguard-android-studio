package p5;

/** MiddleImage.kt */
public final class i$a {
    private i$a() {}

    public static void a(p5.i item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMiddleIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.f(value, flag);
            return;
        }
        item.f(value, false);
    }
}
