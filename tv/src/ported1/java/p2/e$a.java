package p2;

/** Bus.kt */
public final class e$a {
    private e$a() {}

    public static void a(p2.e item, s2.a item2, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribe");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.a(item2, flag);
            return;
        }
        item.a(item2, true);
    }

    public static void b(p2.e item, java.util.List list, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribeAndClear");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.d(list, flag);
            return;
        }
        item.d(list, true);
    }
}
