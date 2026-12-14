package w;

/** DnsFilteringManager.kt */
public final class b$a {
    private b$a() {}

    public static java.util.List a(w.b item, boolean flag, boolean flag2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSystemUpstreams");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.E1(flag, flag2);
        }
        return item.E1(flag, true);
    }
}
