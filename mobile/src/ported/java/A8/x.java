package A8;

/** ErasureProjectionComputer.kt */
public class x {
    public x() {}

    public static A8.l0 b(A8.x item, J7.g0 item2, A8.y item3, A8.k0 item4, A8.G item5, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
            throw unsupportedOperationException;
        }
        int value2 = (value & 8);
        if (value2 == 0) {
            return item.a(item2, item3, item4, item5);
        }
        A8.G item6 = item4.c(item2, item3);
        return item.a(item2, item3, item4, item6);
    }

    public A8.l0 a(J7.g0 parameter, A8.y typeAttr, A8.k0 typeParameterUpperBoundEraser, A8.G erasedUpperBound) {
        kotlin.jvm.internal.p.g((Object) parameter, "parameter");
        kotlin.jvm.internal.p.g((Object) typeAttr, "typeAttr");
        kotlin.jvm.internal.p.g((Object) typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        kotlin.jvm.internal.p.g((Object) erasedUpperBound, "erasedUpperBound");
        A8.x0 item = A8.x0.OUT_VARIANCE;
        A8.n0 item2 = new A8.n0(item, erasedUpperBound);
        return item2;
    }
}
