package A8;

/** flexibleTypes.kt */
public final class D {
    private D() {}

    public static final A8.A a(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.w0 item2 = item.M0();
        kotlin.jvm.internal.p.e((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (A8.A) item2;
    }

    public static final boolean b(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.w0 item2 = item.M0();
        return item2 instanceof A8.A;
    }

    public static final A8.O c(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.w0 item2 = item.M0();
        boolean flag = item2 instanceof A8.A;
        if (!flag) {
            boolean flag2 = item2 instanceof A8.O;
            if (!flag2) {
                e7.l item3 = new e7.l();
                throw item3;
            }
            return (A8.O) item2;
        }
        A8.A item4 = (A8.A) item2;
        A8.O item5 = item4.R0();
        return item5;
    }

    public static final A8.O d(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.w0 item2 = item.M0();
        boolean flag = item2 instanceof A8.A;
        if (!flag) {
            boolean flag2 = item2 instanceof A8.O;
            if (!flag2) {
                e7.l item3 = new e7.l();
                throw item3;
            }
            return (A8.O) item2;
        }
        A8.A item4 = (A8.A) item2;
        A8.O item5 = item4.S0();
        return item5;
    }
}
