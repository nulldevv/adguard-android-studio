package X7;

/** DefaultExecutor.kt */
public final class M {
    public static final boolean a;
    public static final X7.N b;

    private M() {}

    static {
        boolean flag = c8.G.f("kotlinx.coroutines.main.delay", false);
        a = flag;
        X7.N item = X7.M.b();
        b = item;
    }

    public static final X7.N a() {
        return X7.M.b;
    }

    public static final X7.N b() {
        boolean flag = X7.M.a;
        if (flag) {
            X7.x0 item = X7.T.c();
            boolean flag2 = c8.v.c(item);
            if (flag2) {
                X7.L item2 = X7.L.n;
                return item2;
            }
            boolean flag3 = item instanceof X7.N;
            if (flag3) {
                X7.N item3 = (X7.N) item;
                return item3;
            }
            X7.L item4 = X7.L.n;
            return item4;
        }
        X7.L item5 = X7.L.n;
        return item5;
    }
}
