package T0;

/** ProtectionStarter.kt */
public final class h$a {
    private h$a() {}

    public static void a(T0.h item, C5.c item2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            item.a(item2);
            return;
        }
        item.a((C5.c) null);
    }
}
