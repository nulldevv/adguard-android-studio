package J7;

/** ClassicTypeCheckerState.kt */
public final class a {
    private a() {}

    public static final I7.g0 a(boolean flag, boolean flag2, J7.b typeSystemContext, J7.f kotlinTypePreparator, J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.p.f((Object) kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        I7.g0 item = new I7.g0(flag, flag2, true, (M7.o) typeSystemContext, (I7.h) kotlinTypePreparator, (I7.i) kotlinTypeRefiner);
        return item;
    }

    public static I7.g0 b(boolean flag, boolean flag2, J7.b item, J7.f item2, J7.g item3, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                int value4 = (value & 8);
                if (value4 == 0) {
                    int value5 = (value & 16);
                    if (value5 == 0) {
                        return J7.a.a(flag, flag2, item, item2, item3);
                    }
                    J7.g$a item4 = J7.g$a.a;
                    return J7.a.a(flag, flag2, item, item2, (J7.g) item4);
                }
                J7.f$a item5 = J7.f$a.a;
                int value6 = (value & 16);
                if (value6 == 0) {
                    return J7.a.a(flag, flag2, item, (J7.f) item5, item3);
                }
                J7.g$a item6 = J7.g$a.a;
                return J7.a.a(flag, flag2, item, (J7.f) item5, (J7.g) item6);
            }
            J7.q item7 = J7.q.a;
            int value7 = (value & 8);
            if (value7 == 0) {
                int value8 = (value & 16);
                if (value8 == 0) {
                    return J7.a.a(flag, flag2, (J7.b) item7, item2, item3);
                }
                J7.g$a item8 = J7.g$a.a;
                return J7.a.a(flag, flag2, (J7.b) item7, item2, (J7.g) item8);
            }
            J7.f$a item9 = J7.f$a.a;
            int value9 = (value & 16);
            if (value9 == 0) {
                return J7.a.a(flag, flag2, (J7.b) item7, (J7.f) item9, item3);
            }
            J7.g$a item10 = J7.g$a.a;
            return J7.a.a(flag, flag2, (J7.b) item7, (J7.f) item9, (J7.g) item10);
        }
        int value10 = (value & 4);
        if (value10 == 0) {
            int value11 = (value & 8);
            if (value11 == 0) {
                int value12 = (value & 16);
                if (value12 == 0) {
                    return J7.a.a(flag, true, item, item2, item3);
                }
                J7.g$a item11 = J7.g$a.a;
                return J7.a.a(flag, true, item, item2, (J7.g) item11);
            }
            J7.f$a item12 = J7.f$a.a;
            int value13 = (value & 16);
            if (value13 == 0) {
                return J7.a.a(flag, true, item, (J7.f) item12, item3);
            }
            J7.g$a item13 = J7.g$a.a;
            return J7.a.a(flag, true, item, (J7.f) item12, (J7.g) item13);
        }
        J7.q item14 = J7.q.a;
        int value14 = (value & 8);
        if (value14 == 0) {
            int value15 = (value & 16);
            if (value15 == 0) {
                return J7.a.a(flag, true, (J7.b) item14, item2, item3);
            }
            J7.g$a item15 = J7.g$a.a;
            return J7.a.a(flag, true, (J7.b) item14, item2, (J7.g) item15);
        }
        J7.f$a item16 = J7.f$a.a;
        int value16 = (value & 16);
        if (value16 == 0) {
            return J7.a.a(flag, true, (J7.b) item14, (J7.f) item16, item3);
        }
        J7.g$a item17 = J7.g$a.a;
        return J7.a.a(flag, true, (J7.b) item14, (J7.f) item16, (J7.g) item17);
    }
}
