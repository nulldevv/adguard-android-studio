package I7;

/** flexibleTypes.kt */
public final class D {
    private D() {}

    public static final I7.A a(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.w0 item2 = item.M0();
        kotlin.jvm.internal.p.d((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (I7.A) item2;
    }

    public static final boolean b(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.w0 item2 = item.M0();
        return item2 instanceof I7.A;
    }

    public static final I7.O c(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.w0 item2 = item.M0();
        boolean flag = item2 instanceof I7.A;
        if (!flag) {
            boolean flag2 = item2 instanceof I7.O;
            if (!flag2) {
                m6.l item3 = new m6.l();
                throw item3;
            }
            return (I7.O) item2;
        }
        I7.A item4 = (I7.A) item2;
        I7.O item5 = item4.R0();
        return item5;
    }

    public static final I7.O d(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.w0 item2 = item.M0();
        boolean flag = item2 instanceof I7.A;
        if (!flag) {
            boolean flag2 = item2 instanceof I7.O;
            if (!flag2) {
                m6.l item3 = new m6.l();
                throw item3;
            }
            return (I7.O) item2;
        }
        I7.A item4 = (I7.A) item2;
        I7.O item5 = item4.S0();
        return item5;
    }
}
