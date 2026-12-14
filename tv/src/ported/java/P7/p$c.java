package P7;

/** modifierChecks.kt */
public final class p$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P7.p$c e;

    static {
        P7.p$c item = new P7.p$c();
        e = item;
    }

    public p$c() {
        super(1);
    }

    public final String a(R6.y item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$$receiver");
        R6.Y item2 = ((R6.a) item).b0();
        if (item2 != null) {
            P7.p item3 = P7.p.a;
            if (item2 == null) {
                if (0 != 0) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
            I7.G item4 = ((R6.a) item).getReturnType();
            if (item4 == null) {
                boolean flag = P7.p.c(item3, item, item2);
                if (!flag) {
                    if (0 != 0) {
                        return null;
                    }
                    return "receiver must be a supertype of the return type";
                }
                if (1 != 0) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
            I7.G item5 = ((R6.j0) item2).getType();
            kotlin.jvm.internal.p.e((Object) item5, "getType(...)");
            boolean flag2 = N7.a.r(item4, item5);
            if (flag2) {
                if (1 != 0) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
            boolean flag3 = P7.p.c(item3, item, item2);
            if (!flag3) {
                if (0 != 0) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
            if (1 != 0) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
        R6.Y item6 = ((R6.a) item).h0();
        P7.p item7 = P7.p.a;
        if (item6 == null) {
            if (0 != 0) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
        I7.G item8 = ((R6.a) item).getReturnType();
        if (item8 == null) {
            boolean flag4 = P7.p.c(item7, item, item6);
            if (!flag4) {
                if (0 != 0) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
            if (1 != 0) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
        I7.G item9 = ((R6.j0) item6).getType();
        kotlin.jvm.internal.p.e((Object) item9, "getType(...)");
        boolean flag5 = N7.a.r(item8, item9);
        if (flag5) {
            if (1 != 0) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
        boolean flag6 = P7.p.c(item7, item, item6);
        if (!flag6) {
            if (0 != 0) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
        if (1 != 0) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }

    public Object invoke(Object object) {
        R6.y item = (R6.y) object;
        String text = this.a(item);
        return text;
    }
}
