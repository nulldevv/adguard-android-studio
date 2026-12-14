package f7;

/** RawProjectionComputer.kt */
public final class f extends I7.x {
    public f() {
        super();
    }

    public I7.l0 a(R6.g0 parameter, I7.y typeAttr, I7.k0 typeParameterUpperBoundEraser, I7.G erasedUpperBound) {
        kotlin.jvm.internal.p.f((Object) parameter, "parameter");
        kotlin.jvm.internal.p.f((Object) typeAttr, "typeAttr");
        kotlin.jvm.internal.p.f((Object) typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        kotlin.jvm.internal.p.f((Object) erasedUpperBound, "erasedUpperBound");
        boolean flag = typeAttr instanceof f7.a;
        if (flag) {
            f7.a item = (f7.a) typeAttr;
            boolean flag2 = item.i();
            if (!flag2) {
                f7.c item2 = f7.c.INFLEXIBLE;
                f7.a item3 = item.l(item2);
                f7.c item4 = item3.g();
                int[] array = f7.f$a.a;
                int value = ((Enum) item4).ordinal();
                int value2 = array[value];
                if (value2 == 1) {
                    I7.x0 item5 = I7.x0.INVARIANT;
                    I7.n0 item6 = new I7.n0(item5, erasedUpperBound);
                    return item6;
                }
                if (value2 == 2) {
                    I7.x0 item7 = parameter.m();
                    boolean flag3 = item7.getAllowsOutPosition();
                    if (flag3) {
                        I7.h0 item8 = erasedUpperBound.J0();
                        java.util.List list = item8.getParameters();
                        kotlin.jvm.internal.p.e((Object) list, "getParameters(...)");
                        boolean flag4 = ((java.util.Collection) list).isEmpty();
                        boolean flag5 = (flag4 ^ true);
                        if (!flag5) {
                            I7.l0 item9 = I7.t0.t(parameter, (I7.y) item3);
                            kotlin.jvm.internal.p.c((Object) item9);
                            return item9;
                        }
                        I7.x0 item10 = I7.x0.OUT_VARIANCE;
                        I7.n0 item11 = new I7.n0(item10, erasedUpperBound);
                        kotlin.jvm.internal.p.c((Object) item11);
                        return item11;
                    }
                    I7.x0 item12 = I7.x0.INVARIANT;
                    O6.h item13 = y7.c.j((R6.m) parameter);
                    I7.O item14 = item13.H();
                    I7.n0 item15 = new I7.n0(item12, (I7.G) item14);
                    kotlin.jvm.internal.p.c((Object) item15);
                    return item15;
                }
                if (value2 != 3) {
                    m6.l item16 = new m6.l();
                    throw item16;
                }
                I7.x0 item17 = parameter.m();
                boolean flag6 = item17.getAllowsOutPosition();
                if (flag6) {
                    I7.h0 item18 = erasedUpperBound.J0();
                    java.util.List list2 = item18.getParameters();
                    kotlin.jvm.internal.p.e((Object) list2, "getParameters(...)");
                    boolean flag7 = ((java.util.Collection) list2).isEmpty();
                    boolean flag8 = (flag7 ^ true);
                    if (!flag8) {
                        I7.l0 item19 = I7.t0.t(parameter, (I7.y) item3);
                        kotlin.jvm.internal.p.c((Object) item19);
                        return item19;
                    }
                    I7.x0 item20 = I7.x0.OUT_VARIANCE;
                    I7.n0 item21 = new I7.n0(item20, erasedUpperBound);
                    kotlin.jvm.internal.p.c((Object) item21);
                    return item21;
                }
                I7.x0 item22 = I7.x0.INVARIANT;
                O6.h item23 = y7.c.j((R6.m) parameter);
                I7.O item24 = item23.H();
                I7.n0 item25 = new I7.n0(item22, (I7.G) item24);
                kotlin.jvm.internal.p.c((Object) item25);
                return item25;
            }
            f7.c item26 = item.g();
            int[] array2 = f7.f$a.a;
            int value3 = ((Enum) item26).ordinal();
            int value4 = array2[value3];
            if (value4 == 1) {
                I7.x0 item27 = I7.x0.INVARIANT;
                I7.n0 item28 = new I7.n0(item27, erasedUpperBound);
                return item28;
            }
            if (value4 == 2) {
                I7.x0 item29 = parameter.m();
                boolean flag9 = item29.getAllowsOutPosition();
                if (flag9) {
                    I7.h0 item30 = erasedUpperBound.J0();
                    java.util.List list3 = item30.getParameters();
                    kotlin.jvm.internal.p.e((Object) list3, "getParameters(...)");
                    boolean flag10 = ((java.util.Collection) list3).isEmpty();
                    boolean flag11 = (flag10 ^ true);
                    if (!flag11) {
                        I7.l0 item31 = I7.t0.t(parameter, (I7.y) item);
                        kotlin.jvm.internal.p.c((Object) item31);
                        return item31;
                    }
                    I7.x0 item32 = I7.x0.OUT_VARIANCE;
                    I7.n0 item33 = new I7.n0(item32, erasedUpperBound);
                    kotlin.jvm.internal.p.c((Object) item33);
                    return item33;
                }
                I7.x0 item34 = I7.x0.INVARIANT;
                O6.h item35 = y7.c.j((R6.m) parameter);
                I7.O item36 = item35.H();
                I7.n0 item37 = new I7.n0(item34, (I7.G) item36);
                kotlin.jvm.internal.p.c((Object) item37);
                return item37;
            }
            if (value4 != 3) {
                m6.l item38 = new m6.l();
                throw item38;
            }
            I7.x0 item39 = parameter.m();
            boolean flag12 = item39.getAllowsOutPosition();
            if (flag12) {
                I7.h0 item40 = erasedUpperBound.J0();
                java.util.List list4 = item40.getParameters();
                kotlin.jvm.internal.p.e((Object) list4, "getParameters(...)");
                boolean flag13 = ((java.util.Collection) list4).isEmpty();
                boolean flag14 = (flag13 ^ true);
                if (!flag14) {
                    I7.l0 item41 = I7.t0.t(parameter, (I7.y) item);
                    kotlin.jvm.internal.p.c((Object) item41);
                    return item41;
                }
                I7.x0 item42 = I7.x0.OUT_VARIANCE;
                I7.n0 item43 = new I7.n0(item42, erasedUpperBound);
                kotlin.jvm.internal.p.c((Object) item43);
                return item43;
            }
            I7.x0 item44 = I7.x0.INVARIANT;
            O6.h item45 = y7.c.j((R6.m) parameter);
            I7.O item46 = item45.H();
            I7.n0 item47 = new I7.n0(item44, (I7.G) item46);
            kotlin.jvm.internal.p.c((Object) item47);
            return item47;
        }
        return super.a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
    }
}
