package I7;

/** TypeWithEnhancement.kt */
public final class v0 {
    private v0() {}

    public static final I7.G a(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        boolean flag = item instanceof I7.u0;
        if (!flag) {
            return null;
        }
        I7.u0 item2 = (I7.u0) item;
        I7.G item3 = item2.E();
        return item3;
    }

    public static final I7.w0 b(I7.w0 item, I7.G origin) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) origin, "origin");
        I7.G item2 = I7.v0.a(origin);
        return I7.v0.d(item, item2);
    }

    public static final I7.w0 c(I7.w0 item, I7.G origin, kotlin.jvm.functions.Function1 transform) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) origin, "origin");
        kotlin.jvm.internal.p.f((Object) transform, "transform");
        I7.G item2 = I7.v0.a(origin);
        if (item2 == null) {
            return I7.v0.d(item, (I7.G) null);
        }
        Object object = transform.invoke((Object) item2);
        I7.G item3 = (I7.G) object;
        return I7.v0.d(item, item3);
    }

    public static final I7.w0 d(I7.w0 item, I7.G item2) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        boolean flag = item instanceof I7.u0;
        if (!flag) {
            if (item2 == null) {
                return item;
            }
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item);
            if (!flag2) {
                boolean flag3 = item instanceof I7.O;
                if (!flag3) {
                    boolean flag4 = item instanceof I7.A;
                    if (!flag4) {
                        m6.l item3 = new m6.l();
                        throw item3;
                    }
                    I7.A item4 = (I7.A) item;
                    I7.C item5 = new I7.C(item4, item2);
                    return item5;
                }
                I7.O item6 = (I7.O) item;
                I7.S item7 = new I7.S(item6, item2);
                return item7;
            }
            return item;
        }
        I7.u0 item8 = (I7.u0) item;
        I7.w0 item9 = item8.getOrigin();
        return I7.v0.d(item9, item2);
    }
}
