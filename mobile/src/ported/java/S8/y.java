package S8;

/** StateFlow.kt */
public final class y {
    public static final U8.F a;
    public static final U8.F b;

    private y() {}

    static {
        U8.F item = new U8.F("NONE");
        a = item;
        U8.F item2 = new U8.F("PENDING");
        b = item2;
    }

    public static final S8.o a(Object object) {
        if (object != null) {
            S8.x item = new S8.x(object);
            return item;
        }
        U8.F item2 = T8.o.a;
        S8.x item3 = new S8.x((Object) item2);
        return item3;
    }

    public static final U8.F b() {
        return S8.y.a;
    }

    public static final U8.F c() {
        return S8.y.b;
    }

    public static final S8.e d(S8.w item, j7.g item2, int value, R8.a item3) {
        if (value < 0) {
            if (value != -2) {
                return S8.u.e((S8.s) item, item2, value, item3);
            }
            R8.a item4 = R8.a.DROP_OLDEST;
            if (item3 != item4) {
                return S8.u.e((S8.s) item, item2, value, item3);
            }
            return item;
        }
        if (value >= 2) {
            if (value != -2) {
                return S8.u.e((S8.s) item, item2, value, item3);
            }
            R8.a item5 = R8.a.DROP_OLDEST;
            if (item3 != item5) {
                return S8.u.e((S8.s) item, item2, value, item3);
            }
            return item;
        }
        R8.a item6 = R8.a.DROP_OLDEST;
        if (item3 != item6) {
            return S8.u.e((S8.s) item, item2, value, item3);
        }
        return item;
    }
}
