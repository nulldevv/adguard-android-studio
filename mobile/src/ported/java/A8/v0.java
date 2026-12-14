package A8;

/** TypeWithEnhancement.kt */
public final class v0 {
    private v0() {}

    public static final A8.G a(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        boolean flag = item instanceof A8.u0;
        if (!flag) {
            return null;
        }
        A8.u0 item2 = (A8.u0) item;
        A8.G item3 = item2.G();
        return item3;
    }

    public static final A8.w0 b(A8.w0 item, A8.G origin) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) origin, "origin");
        A8.G item2 = A8.v0.a(origin);
        return A8.v0.d(item, item2);
    }

    public static final A8.w0 c(A8.w0 item, A8.G origin, kotlin.jvm.functions.Function1 transform) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) origin, "origin");
        kotlin.jvm.internal.p.g((Object) transform, "transform");
        A8.G item2 = A8.v0.a(origin);
        if (item2 == null) {
            return A8.v0.d(item, (A8.G) null);
        }
        Object object = transform.invoke((Object) item2);
        A8.G item3 = (A8.G) object;
        return A8.v0.d(item, item3);
    }

    public static final A8.w0 d(A8.w0 item, A8.G item2) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        boolean flag = item instanceof A8.u0;
        if (!flag) {
            if (item2 == null) {
                return item;
            }
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item);
            if (!flag2) {
                boolean flag3 = item instanceof A8.O;
                if (!flag3) {
                    boolean flag4 = item instanceof A8.A;
                    if (!flag4) {
                        e7.l item3 = new e7.l();
                        throw item3;
                    }
                    A8.A item4 = (A8.A) item;
                    A8.C item5 = new A8.C(item4, item2);
                    return item5;
                }
                A8.O item6 = (A8.O) item;
                A8.S item7 = new A8.S(item6, item2);
                return item7;
            }
            return item;
        }
        A8.u0 item8 = (A8.u0) item;
        A8.w0 item9 = item8.getOrigin();
        return A8.v0.d(item9, item2);
    }
}
