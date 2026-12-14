package Z7;

/** Channel.kt */
public final class u$a {
    private u$a() {}

    public static boolean a(Z7.u item, Throwable throwable, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            return item.e(throwable);
        }
        return item.e((Throwable) null);
    }
}
