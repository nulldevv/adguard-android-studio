package z2;

/** PrivateDnsConflictManager.kt */
public final class f$a {
    private f$a() {}

    public static z2.c a(z2.f item, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: currentConflict");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            return item.a(flag);
        }
        return item.a(true);
    }
}
