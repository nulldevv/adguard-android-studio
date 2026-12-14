package y;

/** DnsFilteringManager.kt */
public final class c$a {
    private c$a() {}

    public static java.util.List a(y.c item, boolean flag, boolean flag2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSystemUpstreams");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.ca(flag, flag2);
        }
        return item.ca(flag, true);
    }
}
