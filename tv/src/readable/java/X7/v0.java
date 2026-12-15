package X7;

/** JobSupport.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000\u00a2\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000\u00a2\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004\u00a2\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0001\u0010\u0012\u00a8\u0006\u0015"},
    d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lc8/F;", "a", "Lc8/F;", "COMPLETING_ALREADY", "b", "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", "d", "TOO_LATE_TO_CANCEL", "e", "SEALED", "LX7/W;", "f", "LX7/W;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"},
    k = 2,
    mv = {1, 8, 0}
)
public final class v0 {
    private v0() {}

    public static final c8.F a = new c8.F("COMPLETING_ALREADY");
    public static final c8.F b = new c8.F("COMPLETING_WAITING_CHILDREN");
    public static final c8.F c = new c8.F("COMPLETING_RETRY");
    public static final c8.F d = new c8.F("TOO_LATE_TO_CANCEL");
    public static final c8.F e = new c8.F("SEALED");
    public static final W f = new W(false);
    public static final W g = new W(true);

    public static final c8.F a() {
        return a;
    }

    public static final c8.F b() {
        return c;
    }

    public static final W c() {
        return g;
    }

    public static final W d() {
        return f;
    }

    public static final c8.F e() {
        return e;
    }

    public static final c8.F f() {
        return d;
    }

    public static final Object g(Object value) {
        Object value2 = value;
        if (value instanceof i0) {
            value2 = new j0((i0)value);
        }

        return value2;
    }

    public static final Object h(Object value) {
        j0 value2;
        if (value instanceof j0) {
            value2 = (j0)value;
        } else {
            value2 = null;
        }

        Object value3 = value;
        if (value2 != null) {
            value3 = value2.a;
            if (value3 == null) {
                value3 = value;
            }
        }

        return value3;
    }
}
