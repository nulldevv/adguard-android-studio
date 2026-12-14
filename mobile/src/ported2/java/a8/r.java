package a8;

/** typeEnhancement.kt */
public final class r {
    public static final K7.g a;
    public static final a8.c b;

    private r() {}

    static {
        i8.c item = S7.B.v;
        kotlin.jvm.internal.p.f((Object) item, "ENHANCED_NULLABILITY_ANNOTATION");
        a8.c item2 = new a8.c(item);
        a = item2;
        i8.c item3 = S7.B.w;
        kotlin.jvm.internal.p.f((Object) item3, "ENHANCED_MUTABILITY_ANNOTATION");
        a8.c item4 = new a8.c(item3);
        b = item4;
    }

    public static final K7.g a(java.util.List list) {
        return a8.r.e(list);
    }

    public static final J7.h b(J7.h item, a8.e item2, a8.o item3) {
        return a8.r.f(item, item2, item3);
    }

    public static final a8.c c() {
        return a8.r.b;
    }

    public static final Boolean d(a8.e item, a8.o item2) {
        return a8.r.h(item, item2);
    }

    public static final K7.g e(java.util.List list) {
        int value = list.size();
        if (value == 0) {
            String text = "At least one Annotations object expected".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        if (value == 1) {
            Object object = f7.q.M0(list);
            return (K7.g) object;
        }
        java.util.List list2 = f7.q.Z0((Iterable) list);
        K7.k item = new K7.k(list2);
        return item;
    }

    public static final J7.h f(J7.h item, a8.e item2, a8.o item3) {
        I7.d item4 = I7.d.a;
        boolean flag = a8.p.a(item3);
        if (flag) {
            boolean flag2 = item instanceof J7.e;
            if (flag2) {
                a8.f item5 = item2.c();
                a8.f item6 = a8.f.READ_ONLY;
                if (item5 != item6) {
                    a8.f item7 = item2.c();
                    a8.f item8 = a8.f.MUTABLE;
                    if (item7 != item8) {
                        return null;
                    }
                    a8.o item9 = a8.o.FLEXIBLE_UPPER;
                    if (item3 != item9) {
                        return null;
                    }
                    J7.e item10 = (J7.e) item;
                    boolean flag3 = item4.d(item10);
                    if (!flag3) {
                        return null;
                    }
                    J7.e item11 = item4.b(item10);
                    return item11;
                }
                a8.o item12 = a8.o.FLEXIBLE_LOWER;
                if (item3 != item12) {
                    a8.f item13 = item2.c();
                    a8.f item14 = a8.f.MUTABLE;
                    if (item13 != item14) {
                        return null;
                    }
                    a8.o item15 = a8.o.FLEXIBLE_UPPER;
                    if (item3 != item15) {
                        return null;
                    }
                    J7.e item16 = (J7.e) item;
                    boolean flag4 = item4.d(item16);
                    if (!flag4) {
                        return null;
                    }
                    J7.e item17 = item4.b(item16);
                    return item17;
                }
                J7.e item18 = (J7.e) item;
                boolean flag5 = item4.c(item18);
                if (!flag5) {
                    a8.f item19 = item2.c();
                    a8.f item20 = a8.f.MUTABLE;
                    if (item19 != item20) {
                        return null;
                    }
                    a8.o item21 = a8.o.FLEXIBLE_UPPER;
                    if (item3 != item21) {
                        return null;
                    }
                    J7.e item22 = (J7.e) item;
                    boolean flag6 = item4.d(item22);
                    if (!flag6) {
                        return null;
                    }
                    J7.e item23 = item4.b(item22);
                    return item23;
                }
                J7.e item24 = item4.a(item18);
                return item24;
            }
            return null;
        }
        return null;
    }

    public static final K7.g g() {
        return a8.r.a;
    }

    public static final Boolean h(a8.e item, a8.o item2) {
        boolean flag = a8.p.a(item2);
        if (flag) {
            a8.h item3 = item.d();
            if (item3 != null) {
                int[] array = a8.r$a.a;
                int value = ((Enum) item3).ordinal();
                int value2 = array[value];
                if (value2 == 1) {
                    return Boolean.TRUE;
                }
                if (value2 == 2) {
                    Boolean item4 = Boolean.FALSE;
                    return item4;
                }
                return null;
            }
            if (-1 == 1) {
                return Boolean.TRUE;
            }
            if (-1 == 2) {
                Boolean item5 = Boolean.FALSE;
                return item5;
            }
            return null;
        }
        return null;
    }

    public static final boolean i(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        B8.q item2 = B8.q.a;
        return a8.s.c((A8.r0) item2, (E8.i) item);
    }
}
