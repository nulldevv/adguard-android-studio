package X7;

/** RawProjectionComputer.kt */
public final class f extends A8.x {
    public f() {
        super();
    }

    public A8.l0 a(J7.g0 parameter, A8.y typeAttr, A8.k0 typeParameterUpperBoundEraser, A8.G erasedUpperBound) {
        kotlin.jvm.internal.p.g((Object) parameter, "parameter");
        kotlin.jvm.internal.p.g((Object) typeAttr, "typeAttr");
        kotlin.jvm.internal.p.g((Object) typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        kotlin.jvm.internal.p.g((Object) erasedUpperBound, "erasedUpperBound");
        boolean flag = typeAttr instanceof X7.a;
        if (flag) {
            X7.a item = (X7.a) typeAttr;
            boolean flag2 = item.i();
            if (!flag2) {
                X7.c item2 = X7.c.INFLEXIBLE;
                X7.a item3 = item.l(item2);
                X7.c item4 = item3.g();
                int[] array = X7.f$a.a;
                int value = ((Enum) item4).ordinal();
                int value2 = array[value];
                if (value2 == 1) {
                    A8.x0 item5 = A8.x0.INVARIANT;
                    A8.n0 item6 = new A8.n0(item5, erasedUpperBound);
                    return item6;
                }
                if (value2 == 2) {
                    A8.x0 item7 = parameter.n();
                    boolean flag3 = item7.getAllowsOutPosition();
                    if (flag3) {
                        A8.h0 item8 = erasedUpperBound.J0();
                        java.util.List list = item8.getParameters();
                        kotlin.jvm.internal.p.f((Object) list, "getParameters(...)");
                        boolean flag4 = ((java.util.Collection) list).isEmpty();
                        boolean flag5 = (flag4 ^ true);
                        if (!flag5) {
                            A8.l0 item9 = A8.t0.t(parameter, (A8.y) item3);
                            kotlin.jvm.internal.p.d((Object) item9);
                            return item9;
                        }
                        A8.x0 item10 = A8.x0.OUT_VARIANCE;
                        A8.n0 item11 = new A8.n0(item10, erasedUpperBound);
                        kotlin.jvm.internal.p.d((Object) item11);
                        return item11;
                    }
                    A8.x0 item12 = A8.x0.INVARIANT;
                    G7.h item13 = q8.c.j((J7.m) parameter);
                    A8.O item14 = item13.H();
                    A8.n0 item15 = new A8.n0(item12, (A8.G) item14);
                    kotlin.jvm.internal.p.d((Object) item15);
                    return item15;
                }
                if (value2 != 3) {
                    e7.l item16 = new e7.l();
                    throw item16;
                }
                A8.x0 item17 = parameter.n();
                boolean flag6 = item17.getAllowsOutPosition();
                if (flag6) {
                    A8.h0 item18 = erasedUpperBound.J0();
                    java.util.List list2 = item18.getParameters();
                    kotlin.jvm.internal.p.f((Object) list2, "getParameters(...)");
                    boolean flag7 = ((java.util.Collection) list2).isEmpty();
                    boolean flag8 = (flag7 ^ true);
                    if (!flag8) {
                        A8.l0 item19 = A8.t0.t(parameter, (A8.y) item3);
                        kotlin.jvm.internal.p.d((Object) item19);
                        return item19;
                    }
                    A8.x0 item20 = A8.x0.OUT_VARIANCE;
                    A8.n0 item21 = new A8.n0(item20, erasedUpperBound);
                    kotlin.jvm.internal.p.d((Object) item21);
                    return item21;
                }
                A8.x0 item22 = A8.x0.INVARIANT;
                G7.h item23 = q8.c.j((J7.m) parameter);
                A8.O item24 = item23.H();
                A8.n0 item25 = new A8.n0(item22, (A8.G) item24);
                kotlin.jvm.internal.p.d((Object) item25);
                return item25;
            }
            X7.c item26 = item.g();
            int[] array2 = X7.f$a.a;
            int value3 = ((Enum) item26).ordinal();
            int value4 = array2[value3];
            if (value4 == 1) {
                A8.x0 item27 = A8.x0.INVARIANT;
                A8.n0 item28 = new A8.n0(item27, erasedUpperBound);
                return item28;
            }
            if (value4 == 2) {
                A8.x0 item29 = parameter.n();
                boolean flag9 = item29.getAllowsOutPosition();
                if (flag9) {
                    A8.h0 item30 = erasedUpperBound.J0();
                    java.util.List list3 = item30.getParameters();
                    kotlin.jvm.internal.p.f((Object) list3, "getParameters(...)");
                    boolean flag10 = ((java.util.Collection) list3).isEmpty();
                    boolean flag11 = (flag10 ^ true);
                    if (!flag11) {
                        A8.l0 item31 = A8.t0.t(parameter, (A8.y) item);
                        kotlin.jvm.internal.p.d((Object) item31);
                        return item31;
                    }
                    A8.x0 item32 = A8.x0.OUT_VARIANCE;
                    A8.n0 item33 = new A8.n0(item32, erasedUpperBound);
                    kotlin.jvm.internal.p.d((Object) item33);
                    return item33;
                }
                A8.x0 item34 = A8.x0.INVARIANT;
                G7.h item35 = q8.c.j((J7.m) parameter);
                A8.O item36 = item35.H();
                A8.n0 item37 = new A8.n0(item34, (A8.G) item36);
                kotlin.jvm.internal.p.d((Object) item37);
                return item37;
            }
            if (value4 != 3) {
                e7.l item38 = new e7.l();
                throw item38;
            }
            A8.x0 item39 = parameter.n();
            boolean flag12 = item39.getAllowsOutPosition();
            if (flag12) {
                A8.h0 item40 = erasedUpperBound.J0();
                java.util.List list4 = item40.getParameters();
                kotlin.jvm.internal.p.f((Object) list4, "getParameters(...)");
                boolean flag13 = ((java.util.Collection) list4).isEmpty();
                boolean flag14 = (flag13 ^ true);
                if (!flag14) {
                    A8.l0 item41 = A8.t0.t(parameter, (A8.y) item);
                    kotlin.jvm.internal.p.d((Object) item41);
                    return item41;
                }
                A8.x0 item42 = A8.x0.OUT_VARIANCE;
                A8.n0 item43 = new A8.n0(item42, erasedUpperBound);
                kotlin.jvm.internal.p.d((Object) item43);
                return item43;
            }
            A8.x0 item44 = A8.x0.INVARIANT;
            G7.h item45 = q8.c.j((J7.m) parameter);
            A8.O item46 = item45.H();
            A8.n0 item47 = new A8.n0(item44, (A8.G) item46);
            kotlin.jvm.internal.p.d((Object) item47);
            return item47;
        }
        return super.a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
    }
}
