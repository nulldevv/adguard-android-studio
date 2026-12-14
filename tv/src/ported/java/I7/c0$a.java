package I7;

/** TypeAttributeTranslator.kt */
public final class c0$a {
    private c0$a() {}

    public static I7.d0 a(I7.c0 item, S6.g item2, I7.h0 item3, R6.m item4, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                return item.a(item2, item3, item4);
            }
            return item.a(item2, item3, (R6.m) null);
        }
        int value4 = (value & 4);
        if (value4 == 0) {
            return item.a(item2, (I7.h0) null, item4);
        }
        return item.a(item2, (I7.h0) null, (R6.m) null);
    }
}
