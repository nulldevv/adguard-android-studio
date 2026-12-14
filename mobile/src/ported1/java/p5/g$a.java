package p5;

/** FirstBottomImage.kt */
public final class g$a {
    private g$a() {}

    public static void a(p5.g item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFirstBottomIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.e(value, flag);
            return;
        }
        item.e(value, false);
    }
}
