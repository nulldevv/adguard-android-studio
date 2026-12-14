package K0;

/** PlusManager.kt */
public final class a$b {
    private a$b() {}

    public static N0.k a(K0.a item, K0.a$a item2, K0.a$e item3, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrFetchState");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.l7(item2, item3);
            }
            K0.a$e$b item4 = K0.a$e$b.b;
            return item.l7(item2, (K0.a$e) item4);
        }
        K0.a$a$a item5 = K0.a$a$a.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.l7((K0.a$a) item5, item3);
        }
        K0.a$e$b item6 = K0.a$e$b.b;
        return item.l7((K0.a$a) item5, (K0.a$e) item6);
    }
}
