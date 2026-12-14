package E0;

/** PlusManager.kt */
public final class a$b {
    private a$b() {}

    public static H0.i a(E0.a item, E0.a$a item2, E0.a$e item3, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrFetchState");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.Y0(item2, item3);
            }
            E0.a$e$b item4 = E0.a$e$b.b;
            return item.Y0(item2, (E0.a$e) item4);
        }
        E0.a$a$a item5 = E0.a$a$a.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.Y0((E0.a$a) item5, item3);
        }
        E0.a$e$b item6 = E0.a$e$b.b;
        return item.Y0((E0.a$a) item5, (E0.a$e) item6);
    }
}
