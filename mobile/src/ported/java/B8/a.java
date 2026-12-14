package B8;

/** ClassicTypeCheckerState.kt */
public final class a {
    private a() {}

    public static final A8.g0 a(boolean flag, boolean flag2, B8.b typeSystemContext, B8.f kotlinTypePreparator, B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.p.g((Object) kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.g0 item = new A8.g0(flag, flag2, true, (E8.o) typeSystemContext, (A8.h) kotlinTypePreparator, (A8.i) kotlinTypeRefiner);
        return item;
    }

    public static A8.g0 b(boolean flag, boolean flag2, B8.b item, B8.f item2, B8.g item3, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                int value4 = (value & 8);
                if (value4 == 0) {
                    int value5 = (value & 16);
                    if (value5 == 0) {
                        return B8.a.a(flag, flag2, item, item2, item3);
                    }
                    B8.g$a item4 = B8.g$a.a;
                    return B8.a.a(flag, flag2, item, item2, (B8.g) item4);
                }
                B8.f$a item5 = B8.f$a.a;
                int value6 = (value & 16);
                if (value6 == 0) {
                    return B8.a.a(flag, flag2, item, (B8.f) item5, item3);
                }
                B8.g$a item6 = B8.g$a.a;
                return B8.a.a(flag, flag2, item, (B8.f) item5, (B8.g) item6);
            }
            B8.q item7 = B8.q.a;
            int value7 = (value & 8);
            if (value7 == 0) {
                int value8 = (value & 16);
                if (value8 == 0) {
                    return B8.a.a(flag, flag2, (B8.b) item7, item2, item3);
                }
                B8.g$a item8 = B8.g$a.a;
                return B8.a.a(flag, flag2, (B8.b) item7, item2, (B8.g) item8);
            }
            B8.f$a item9 = B8.f$a.a;
            int value9 = (value & 16);
            if (value9 == 0) {
                return B8.a.a(flag, flag2, (B8.b) item7, (B8.f) item9, item3);
            }
            B8.g$a item10 = B8.g$a.a;
            return B8.a.a(flag, flag2, (B8.b) item7, (B8.f) item9, (B8.g) item10);
        }
        int value10 = (value & 4);
        if (value10 == 0) {
            int value11 = (value & 8);
            if (value11 == 0) {
                int value12 = (value & 16);
                if (value12 == 0) {
                    return B8.a.a(flag, true, item, item2, item3);
                }
                B8.g$a item11 = B8.g$a.a;
                return B8.a.a(flag, true, item, item2, (B8.g) item11);
            }
            B8.f$a item12 = B8.f$a.a;
            int value13 = (value & 16);
            if (value13 == 0) {
                return B8.a.a(flag, true, item, (B8.f) item12, item3);
            }
            B8.g$a item13 = B8.g$a.a;
            return B8.a.a(flag, true, item, (B8.f) item12, (B8.g) item13);
        }
        B8.q item14 = B8.q.a;
        int value14 = (value & 8);
        if (value14 == 0) {
            int value15 = (value & 16);
            if (value15 == 0) {
                return B8.a.a(flag, true, (B8.b) item14, item2, item3);
            }
            B8.g$a item15 = B8.g$a.a;
            return B8.a.a(flag, true, (B8.b) item14, item2, (B8.g) item15);
        }
        B8.f$a item16 = B8.f$a.a;
        int value16 = (value & 16);
        if (value16 == 0) {
            return B8.a.a(flag, true, (B8.b) item14, (B8.f) item16, item3);
        }
        B8.g$a item17 = B8.g$a.a;
        return B8.a.a(flag, true, (B8.b) item14, (B8.f) item16, (B8.g) item17);
    }
}
