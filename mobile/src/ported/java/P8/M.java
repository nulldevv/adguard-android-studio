package P8;

/** DefaultExecutor.kt */
public final class M {
    public static final boolean a;
    public static final P8.N b;

    private M() {}

    static {
        boolean flag = U8.G.f("kotlinx.coroutines.main.delay", false);
        a = flag;
        P8.N item = P8.M.b();
        b = item;
    }

    public static final P8.N a() {
        return P8.M.b;
    }

    public static final P8.N b() {
        boolean flag = P8.M.a;
        if (flag) {
            P8.x0 item = P8.T.c();
            boolean flag2 = U8.v.c(item);
            if (flag2) {
                P8.L item2 = P8.L.n;
                return item2;
            }
            boolean flag3 = item instanceof P8.N;
            if (flag3) {
                P8.N item3 = (P8.N) item;
                return item3;
            }
            P8.L item4 = P8.L.n;
            return item4;
        }
        P8.L item5 = P8.L.n;
        return item5;
    }
}
