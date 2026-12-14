package m3;

/** Bus.kt */
public final class e$a {
    private e$a() {}

    public static p3.a a(m3.e item, Object object, boolean flag, boolean flag2, boolean flag3, kotlin.jvm.functions.Function1 function1, int value, Object object2) {
        if (object2 != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribe");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                int value4 = (value & 8);
                if (value4 == 0) {
                    return item.b(object, flag, flag2, flag3, function1);
                }
                return item.b(object, flag, flag2, true, function1);
            }
            int value5 = (value & 8);
            if (value5 == 0) {
                return item.b(object, flag, false, flag3, function1);
            }
            return item.b(object, flag, false, true, function1);
        }
        int value6 = (value & 4);
        if (value6 == 0) {
            int value7 = (value & 8);
            if (value7 == 0) {
                return item.b(object, false, flag2, flag3, function1);
            }
            return item.b(object, false, flag2, true, function1);
        }
        int value8 = (value & 8);
        if (value8 == 0) {
            return item.b(object, false, false, flag3, function1);
        }
        return item.b(object, false, false, true, function1);
    }

    public static void b(m3.e item, p3.a item2, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribe");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.e(item2, flag);
            return;
        }
        item.e(item2, true);
    }

    public static void c(m3.e item, java.util.List list, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribeAndClear");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            item.c(list, flag);
            return;
        }
        item.c(list, true);
    }
}
