package H7;

/** FunctionClassKind.kt */
public final class c$a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final H7.c a(H7.f functionTypeKind) {
        kotlin.jvm.internal.p.g((Object) functionTypeKind, "functionTypeKind");
        H7.f$a item = H7.f$a.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) functionTypeKind, (Object) item);
        if (!flag) {
            H7.f$d item2 = H7.f$d.e;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) functionTypeKind, (Object) item2);
            if (!flag2) {
                H7.f$b item3 = H7.f$b.e;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) functionTypeKind, (Object) item3);
                if (!flag3) {
                    H7.f$c item4 = H7.f$c.e;
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) functionTypeKind, (Object) item4);
                    if (!flag4) {
                        return H7.c.UNKNOWN;
                    }
                    H7.c item5 = H7.c.KSuspendFunction;
                    return item5;
                }
                H7.c item6 = H7.c.KFunction;
                return item6;
            }
            H7.c item7 = H7.c.SuspendFunction;
            return item7;
        }
        H7.c item8 = H7.c.Function;
        return item8;
    }
}
