package P8;

/** CancellableContinuation.kt */
public final class o {
    private o() {}

    public static final void a(P8.l item, P8.U item2) {
        P8.V item3 = new P8.V(item2);
        item.d((kotlin.jvm.functions.Function1) item3);
    }

    public static final P8.m b(j7.d item) {
        boolean flag = item instanceof U8.j;
        if (flag) {
            U8.j item2 = (U8.j) item;
            P8.m item3 = item2.m();
            if (item3 == null) {
                return new P8.m(item, 2);
            }
            boolean flag2 = item3.J();
            if (!flag2) {
                if (0 != 0) {
                    return null;
                }
                return new P8.m(item, 2);
            }
            if (item3 != null) {
                return item3;
            }
            return new P8.m(item, 2);
        }
        return new P8.m(item, 1);
    }
}
