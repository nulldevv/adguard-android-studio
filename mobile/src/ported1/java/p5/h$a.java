package p5;

/** FourthBottomImage.kt */
public final class h$a {
    private h$a() {}

    public static void a(p5.h item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFourthBottomIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.m(value, flag);
            return;
        }
        item.m(value, false);
    }
}
