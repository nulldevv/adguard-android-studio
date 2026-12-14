package p5;

/** ThirdBottomImage.kt */
public final class n$a {
    private n$a() {}

    public static void a(p5.n item, int value, boolean flag, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setThirdBottomIcon");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            item.c(value, flag);
            return;
        }
        item.c(value, false);
    }
}
