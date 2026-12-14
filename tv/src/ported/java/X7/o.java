package X7;

/** CancellableContinuation.kt */
public final class o {
    private o() {}

    public static final void a(X7.l item, X7.U item2) {
        X7.V item3 = new X7.V(item2);
        item.b((kotlin.jvm.functions.Function1) item3);
    }

    public static final X7.m b(r6.d item) {
        boolean flag = item instanceof c8.j;
        if (flag) {
            c8.j item2 = (c8.j) item;
            X7.m item3 = item2.m();
            if (item3 == null) {
                return new X7.m(item, 2);
            }
            boolean flag2 = item3.J();
            if (!flag2) {
                if (0 != 0) {
                    return null;
                }
                return new X7.m(item, 2);
            }
            if (item3 != null) {
                return item3;
            }
            return new X7.m(item, 2);
        }
        return new X7.m(item, 1);
    }
}
