package H8;

/** modifierChecks.kt */
public final class p$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H8.p$c e;

    static {
        H8.p$c item = new H8.p$c();
        e = item;
    }

    public p$c() {
        super(1);
    }

    public final String a(J7.y item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$$receiver");
        J7.Y item2 = ((J7.a) item).Z();
        if (item2 != null) {
            H8.p item3 = H8.p.a;
            if (item2 == null) {
                if (0 != 0) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
            A8.G item4 = ((J7.a) item).getReturnType();
            if (item4 == null) {
                boolean flag = H8.p.c(item3, item, item2);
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
            A8.G item5 = ((J7.j0) item2).getType();
            kotlin.jvm.internal.p.f((Object) item5, "getType(...)");
            boolean flag2 = F8.a.r(item4, item5);
            if (flag2) {
                if (1 != 0) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            }
            boolean flag3 = H8.p.c(item3, item, item2);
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
        J7.Y item6 = ((J7.a) item).e0();
        H8.p item7 = H8.p.a;
        if (item6 == null) {
            if (0 != 0) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
        A8.G item8 = ((J7.a) item).getReturnType();
        if (item8 == null) {
            boolean flag4 = H8.p.c(item7, item, item6);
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
        A8.G item9 = ((J7.j0) item6).getType();
        kotlin.jvm.internal.p.f((Object) item9, "getType(...)");
        boolean flag5 = F8.a.r(item8, item9);
        if (flag5) {
            if (1 != 0) {
                return null;
            }
            return "receiver must be a supertype of the return type";
        }
        boolean flag6 = H8.p.c(item7, item, item6);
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
        J7.y item = (J7.y) object;
        String text = this.a(item);
        return text;
    }
}
