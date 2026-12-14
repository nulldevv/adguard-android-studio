package c8;

/** ConcurrentLinkedList.kt */
public final class D {
    private D() {}

    public static Object a(Object object) {
        return object;
    }

    public static final c8.C b(Object object) {
        c8.F item = c8.d.a();
        if (object == item) {
            String text = "Does not contain segment".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (c8.C) object;
    }

    public static final boolean c(Object object) {
        c8.F item = c8.d.a();
        if (object != item) {
            return false;
        }
        return true;
    }
}
