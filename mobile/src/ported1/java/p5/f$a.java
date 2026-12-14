package p5;

/** FifthBottomImage.kt */
public final class f$a {
    private f$a() {}

    public static void a(p5.f item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFifthBottomIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.a(value, flag);
            return;
        }
        item.a(value, false);
    }
}
