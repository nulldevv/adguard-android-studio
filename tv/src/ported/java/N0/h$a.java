package N0;

/** ProtectionStarter.kt */
public final class h$a {
    private h$a() {}

    public static void a(N0.h item, y4.c item2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            item.b(item2);
            return;
        }
        item.b((y4.c) null);
    }
}
