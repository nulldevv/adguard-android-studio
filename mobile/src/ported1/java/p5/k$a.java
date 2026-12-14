package p5;

/** SecondBottomImage.kt */
public final class k$a {
    private k$a() {}

    public static void a(p5.k item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSecondBottomIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.i(value, flag);
            return;
        }
        item.i(value, false);
    }
}
