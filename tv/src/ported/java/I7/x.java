package I7;

/** ErasureProjectionComputer.kt */
public class x {
    public x() {}

    public static I7.l0 b(I7.x item, R6.g0 item2, I7.y item3, I7.k0 item4, I7.G item5, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
            throw unsupportedOperationException;
        }
        int value2 = (value & 8);
        if (value2 == 0) {
            return item.a(item2, item3, item4, item5);
        }
        I7.G item6 = item4.c(item2, item3);
        return item.a(item2, item3, item4, item6);
    }

    public I7.l0 a(R6.g0 parameter, I7.y typeAttr, I7.k0 typeParameterUpperBoundEraser, I7.G erasedUpperBound) {
        kotlin.jvm.internal.p.f((Object) parameter, "parameter");
        kotlin.jvm.internal.p.f((Object) typeAttr, "typeAttr");
        kotlin.jvm.internal.p.f((Object) typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        kotlin.jvm.internal.p.f((Object) erasedUpperBound, "erasedUpperBound");
        I7.x0 item = I7.x0.OUT_VARIANCE;
        I7.n0 item2 = new I7.n0(item, erasedUpperBound);
        return item2;
    }
}
