package i7;

/** typeEnhancement.kt */
public final class r {
    public static final S6.g a;
    public static final i7.c b;

    private r() {}

    static {
        q7.c item = a7.B.v;
        kotlin.jvm.internal.p.e((Object) item, "ENHANCED_NULLABILITY_ANNOTATION");
        i7.c item2 = new i7.c(item);
        a = item2;
        q7.c item3 = a7.B.w;
        kotlin.jvm.internal.p.e((Object) item3, "ENHANCED_MUTABILITY_ANNOTATION");
        i7.c item4 = new i7.c(item3);
        b = item4;
    }

    public static final S6.g a(java.util.List list) {
        return i7.r.e(list);
    }

    public static final R6.h b(R6.h item, i7.e item2, i7.o item3) {
        return i7.r.f(item, item2, item3);
    }

    public static final i7.c c() {
        return i7.r.b;
    }

    public static final Boolean d(i7.e item, i7.o item2) {
        return i7.r.h(item, item2);
    }

    public static final S6.g e(java.util.List list) {
        int value = list.size();
        if (value == 0) {
            String text = "At least one Annotations object expected".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        if (value == 1) {
            Object object = n6.q.M0(list);
            return (S6.g) object;
        }
        java.util.List list2 = n6.q.Z0((Iterable) list);
        S6.k item = new S6.k(list2);
        return item;
    }

    public static final R6.h f(R6.h item, i7.e item2, i7.o item3) {
        Q6.d item4 = Q6.d.a;
        boolean flag = i7.p.a(item3);
        if (flag) {
            boolean flag2 = item instanceof R6.e;
            if (flag2) {
                i7.f item5 = item2.c();
                i7.f item6 = i7.f.READ_ONLY;
                if (item5 != item6) {
                    i7.f item7 = item2.c();
                    i7.f item8 = i7.f.MUTABLE;
                    if (item7 != item8) {
                        return null;
                    }
                    i7.o item9 = i7.o.FLEXIBLE_UPPER;
                    if (item3 != item9) {
                        return null;
                    }
                    R6.e item10 = (R6.e) item;
                    boolean flag3 = item4.d(item10);
                    if (!flag3) {
                        return null;
                    }
                    R6.e item11 = item4.b(item10);
                    return item11;
                }
                i7.o item12 = i7.o.FLEXIBLE_LOWER;
                if (item3 != item12) {
                    i7.f item13 = item2.c();
                    i7.f item14 = i7.f.MUTABLE;
                    if (item13 != item14) {
                        return null;
                    }
                    i7.o item15 = i7.o.FLEXIBLE_UPPER;
                    if (item3 != item15) {
                        return null;
                    }
                    R6.e item16 = (R6.e) item;
                    boolean flag4 = item4.d(item16);
                    if (!flag4) {
                        return null;
                    }
                    R6.e item17 = item4.b(item16);
                    return item17;
                }
                R6.e item18 = (R6.e) item;
                boolean flag5 = item4.c(item18);
                if (!flag5) {
                    i7.f item19 = item2.c();
                    i7.f item20 = i7.f.MUTABLE;
                    if (item19 != item20) {
                        return null;
                    }
                    i7.o item21 = i7.o.FLEXIBLE_UPPER;
                    if (item3 != item21) {
                        return null;
                    }
                    R6.e item22 = (R6.e) item;
                    boolean flag6 = item4.d(item22);
                    if (!flag6) {
                        return null;
                    }
                    R6.e item23 = item4.b(item22);
                    return item23;
                }
                R6.e item24 = item4.a(item18);
                return item24;
            }
            return null;
        }
        return null;
    }

    public static final S6.g g() {
        return i7.r.a;
    }

    public static final Boolean h(i7.e item, i7.o item2) {
        boolean flag = i7.p.a(item2);
        if (flag) {
            i7.h item3 = item.d();
            if (item3 != null) {
                int[] array = i7.r$a.a;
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

    public static final boolean i(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        J7.q item2 = J7.q.a;
        return i7.s.c((I7.r0) item2, (M7.i) item);
    }
}
