package P6;

/** FunctionClassKind.kt */
public final class c$a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final P6.c a(P6.f functionTypeKind) {
        kotlin.jvm.internal.p.f((Object) functionTypeKind, "functionTypeKind");
        P6.f$a item = P6.f$a.e;
        boolean flag = kotlin.jvm.internal.p.a((Object) functionTypeKind, (Object) item);
        if (!flag) {
            P6.f$d item2 = P6.f$d.e;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) functionTypeKind, (Object) item2);
            if (!flag2) {
                P6.f$b item3 = P6.f$b.e;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) functionTypeKind, (Object) item3);
                if (!flag3) {
                    P6.f$c item4 = P6.f$c.e;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) functionTypeKind, (Object) item4);
                    if (!flag4) {
                        return P6.c.UNKNOWN;
                    }
                    P6.c item5 = P6.c.KSuspendFunction;
                    return item5;
                }
                P6.c item6 = P6.c.KFunction;
                return item6;
            }
            P6.c item7 = P6.c.SuspendFunction;
            return item7;
        }
        P6.c item8 = P6.c.Function;
        return item8;
    }
}
