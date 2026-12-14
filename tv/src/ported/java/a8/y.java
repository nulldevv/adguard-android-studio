package a8;

/** StateFlow.kt */
public final class y {
    public static final c8.F a;
    public static final c8.F b;

    private y() {}

    static {
        c8.F item = new c8.F("NONE");
        a = item;
        c8.F item2 = new c8.F("PENDING");
        b = item2;
    }

    public static final a8.o a(Object object) {
        if (object != null) {
            a8.x item = new a8.x(object);
            return item;
        }
        c8.F item2 = b8.o.a;
        a8.x item3 = new a8.x((Object) item2);
        return item3;
    }

    public static final c8.F b() {
        return a8.y.a;
    }

    public static final c8.F c() {
        return a8.y.b;
    }

    public static final a8.e d(a8.w item, r6.g item2, int value, Z7.a item3) {
        if (value < 0) {
            if (value != -2) {
                return a8.u.e((a8.s) item, item2, value, item3);
            }
            Z7.a item4 = Z7.a.DROP_OLDEST;
            if (item3 != item4) {
                return a8.u.e((a8.s) item, item2, value, item3);
            }
            return item;
        }
        if (value >= 2) {
            if (value != -2) {
                return a8.u.e((a8.s) item, item2, value, item3);
            }
            Z7.a item5 = Z7.a.DROP_OLDEST;
            if (item3 != item5) {
                return a8.u.e((a8.s) item, item2, value, item3);
            }
            return item;
        }
        Z7.a item6 = Z7.a.DROP_OLDEST;
        if (item3 != item6) {
            return a8.u.e((a8.s) item, item2, value, item3);
        }
        return item;
    }
}
