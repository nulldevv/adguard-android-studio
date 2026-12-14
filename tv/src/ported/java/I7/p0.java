package I7;

/** TypeSubstitution.kt */
public final class p0 {
    private p0() {}

    public static final I7.O a(I7.G item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.w0 item2 = item.M0();
        boolean flag = item2 instanceof I7.O;
        if (!flag) {
            if (0 == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("This is should be simple type: ");
                stringBuilder.append((Object) item);
                String text = stringBuilder.toString();
                String text2 = text.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text2);
                throw illegalStateException;
            }
            return null;
        }
        I7.O item3 = (I7.O) item2;
        if (item3 == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("This is should be simple type: ");
            stringBuilder2.append((Object) item);
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text4);
            throw illegalStateException2;
        }
        return item3;
    }

    public static final I7.G b(I7.G item, java.util.List newArguments, S6.g newAnnotations) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) newArguments, "newArguments");
        kotlin.jvm.internal.p.f((Object) newAnnotations, "newAnnotations");
        return I7.p0.e(item, newArguments, newAnnotations, (java.util.List) null, 4, (Object) null);
    }

    public static final I7.G c(I7.G item, java.util.List newArguments, S6.g newAnnotations, java.util.List newArgumentsForUpperBound) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) newArguments, "newArguments");
        kotlin.jvm.internal.p.f((Object) newAnnotations, "newAnnotations");
        kotlin.jvm.internal.p.f((Object) newArgumentsForUpperBound, "newArgumentsForUpperBound");
        boolean flag = newArguments.isEmpty();
        if (flag) {
            S6.g item2 = item.getAnnotations();
            if (newAnnotations != item2) {
                I7.d0 item3 = item.I0();
                boolean flag2 = newAnnotations instanceof S6.l;
                if (!flag2) {
                    I7.d0 item4 = I7.e0.a(item3, newAnnotations);
                    I7.w0 item5 = item.M0();
                    boolean flag3 = item5 instanceof I7.A;
                    if (!flag3) {
                        boolean flag4 = item5 instanceof I7.O;
                        if (!flag4) {
                            m6.l item6 = new m6.l();
                            throw item6;
                        }
                        I7.O item7 = (I7.O) item5;
                        I7.O item8 = I7.p0.d(item7, newArguments, item4);
                        return item8;
                    }
                    I7.A item9 = (I7.A) item5;
                    I7.O item10 = item9.R0();
                    I7.O item11 = I7.p0.d(item10, newArguments, item4);
                    I7.O item12 = item9.S0();
                    I7.O item13 = I7.p0.d(item12, newArgumentsForUpperBound, item4);
                    I7.w0 item14 = I7.H.d(item11, item13);
                    return item14;
                }
                boolean flag5 = newAnnotations.isEmpty();
                if (!flag5) {
                    I7.d0 item15 = I7.e0.a(item3, newAnnotations);
                    I7.w0 item16 = item.M0();
                    boolean flag6 = item16 instanceof I7.A;
                    if (!flag6) {
                        boolean flag7 = item16 instanceof I7.O;
                        if (!flag7) {
                            m6.l item17 = new m6.l();
                            throw item17;
                        }
                        I7.O item18 = (I7.O) item16;
                        I7.O item19 = I7.p0.d(item18, newArguments, item15);
                        return item19;
                    }
                    I7.A item20 = (I7.A) item16;
                    I7.O item21 = item20.R0();
                    I7.O item22 = I7.p0.d(item21, newArguments, item15);
                    I7.O item23 = item20.S0();
                    I7.O item24 = I7.p0.d(item23, newArgumentsForUpperBound, item15);
                    I7.w0 item25 = I7.H.d(item22, item24);
                    return item25;
                }
                S6.g$a item26 = S6.g.b;
                S6.g item27 = item26.b();
                I7.d0 item28 = I7.e0.a(item3, item27);
                I7.w0 item29 = item.M0();
                boolean flag8 = item29 instanceof I7.A;
                if (!flag8) {
                    boolean flag9 = item29 instanceof I7.O;
                    if (!flag9) {
                        m6.l item30 = new m6.l();
                        throw item30;
                    }
                    I7.O item31 = (I7.O) item29;
                    I7.O item32 = I7.p0.d(item31, newArguments, item28);
                    return item32;
                }
                I7.A item33 = (I7.A) item29;
                I7.O item34 = item33.R0();
                I7.O item35 = I7.p0.d(item34, newArguments, item28);
                I7.O item36 = item33.S0();
                I7.O item37 = I7.p0.d(item36, newArgumentsForUpperBound, item28);
                I7.w0 item38 = I7.H.d(item35, item37);
                return item38;
            }
            return item;
        }
        java.util.List list = item.H0();
        if (newArguments != list) {
            I7.d0 item39 = item.I0();
            boolean flag10 = newAnnotations instanceof S6.l;
            if (!flag10) {
                I7.d0 item40 = I7.e0.a(item39, newAnnotations);
                I7.w0 item41 = item.M0();
                boolean flag11 = item41 instanceof I7.A;
                if (!flag11) {
                    boolean flag12 = item41 instanceof I7.O;
                    if (!flag12) {
                        m6.l item42 = new m6.l();
                        throw item42;
                    }
                    I7.O item43 = (I7.O) item41;
                    I7.O item44 = I7.p0.d(item43, newArguments, item40);
                    return item44;
                }
                I7.A item45 = (I7.A) item41;
                I7.O item46 = item45.R0();
                I7.O item47 = I7.p0.d(item46, newArguments, item40);
                I7.O item48 = item45.S0();
                I7.O item49 = I7.p0.d(item48, newArgumentsForUpperBound, item40);
                I7.w0 item50 = I7.H.d(item47, item49);
                return item50;
            }
            boolean flag13 = newAnnotations.isEmpty();
            if (!flag13) {
                I7.d0 item51 = I7.e0.a(item39, newAnnotations);
                I7.w0 item52 = item.M0();
                boolean flag14 = item52 instanceof I7.A;
                if (!flag14) {
                    boolean flag15 = item52 instanceof I7.O;
                    if (!flag15) {
                        m6.l item53 = new m6.l();
                        throw item53;
                    }
                    I7.O item54 = (I7.O) item52;
                    I7.O item55 = I7.p0.d(item54, newArguments, item51);
                    return item55;
                }
                I7.A item56 = (I7.A) item52;
                I7.O item57 = item56.R0();
                I7.O item58 = I7.p0.d(item57, newArguments, item51);
                I7.O item59 = item56.S0();
                I7.O item60 = I7.p0.d(item59, newArgumentsForUpperBound, item51);
                I7.w0 item61 = I7.H.d(item58, item60);
                return item61;
            }
            S6.g$a item62 = S6.g.b;
            S6.g item63 = item62.b();
            I7.d0 item64 = I7.e0.a(item39, item63);
            I7.w0 item65 = item.M0();
            boolean flag16 = item65 instanceof I7.A;
            if (!flag16) {
                boolean flag17 = item65 instanceof I7.O;
                if (!flag17) {
                    m6.l item66 = new m6.l();
                    throw item66;
                }
                I7.O item67 = (I7.O) item65;
                I7.O item68 = I7.p0.d(item67, newArguments, item64);
                return item68;
            }
            I7.A item69 = (I7.A) item65;
            I7.O item70 = item69.R0();
            I7.O item71 = I7.p0.d(item70, newArguments, item64);
            I7.O item72 = item69.S0();
            I7.O item73 = I7.p0.d(item72, newArgumentsForUpperBound, item64);
            I7.w0 item74 = I7.H.d(item71, item73);
            return item74;
        }
        S6.g item75 = item.getAnnotations();
        if (newAnnotations != item75) {
            I7.d0 item76 = item.I0();
            boolean flag18 = newAnnotations instanceof S6.l;
            if (!flag18) {
                I7.d0 item77 = I7.e0.a(item76, newAnnotations);
                I7.w0 item78 = item.M0();
                boolean flag19 = item78 instanceof I7.A;
                if (!flag19) {
                    boolean flag20 = item78 instanceof I7.O;
                    if (!flag20) {
                        m6.l item79 = new m6.l();
                        throw item79;
                    }
                    I7.O item80 = (I7.O) item78;
                    I7.O item81 = I7.p0.d(item80, newArguments, item77);
                    return item81;
                }
                I7.A item82 = (I7.A) item78;
                I7.O item83 = item82.R0();
                I7.O item84 = I7.p0.d(item83, newArguments, item77);
                I7.O item85 = item82.S0();
                I7.O item86 = I7.p0.d(item85, newArgumentsForUpperBound, item77);
                I7.w0 item87 = I7.H.d(item84, item86);
                return item87;
            }
            boolean flag21 = newAnnotations.isEmpty();
            if (!flag21) {
                I7.d0 item88 = I7.e0.a(item76, newAnnotations);
                I7.w0 item89 = item.M0();
                boolean flag22 = item89 instanceof I7.A;
                if (!flag22) {
                    boolean flag23 = item89 instanceof I7.O;
                    if (!flag23) {
                        m6.l item90 = new m6.l();
                        throw item90;
                    }
                    I7.O item91 = (I7.O) item89;
                    I7.O item92 = I7.p0.d(item91, newArguments, item88);
                    return item92;
                }
                I7.A item93 = (I7.A) item89;
                I7.O item94 = item93.R0();
                I7.O item95 = I7.p0.d(item94, newArguments, item88);
                I7.O item96 = item93.S0();
                I7.O item97 = I7.p0.d(item96, newArgumentsForUpperBound, item88);
                I7.w0 item98 = I7.H.d(item95, item97);
                return item98;
            }
            S6.g$a item99 = S6.g.b;
            S6.g item100 = item99.b();
            I7.d0 item101 = I7.e0.a(item76, item100);
            I7.w0 item102 = item.M0();
            boolean flag24 = item102 instanceof I7.A;
            if (!flag24) {
                boolean flag25 = item102 instanceof I7.O;
                if (!flag25) {
                    m6.l item103 = new m6.l();
                    throw item103;
                }
                I7.O item104 = (I7.O) item102;
                I7.O item105 = I7.p0.d(item104, newArguments, item101);
                return item105;
            }
            I7.A item106 = (I7.A) item102;
            I7.O item107 = item106.R0();
            I7.O item108 = I7.p0.d(item107, newArguments, item101);
            I7.O item109 = item106.S0();
            I7.O item110 = I7.p0.d(item109, newArgumentsForUpperBound, item101);
            I7.w0 item111 = I7.H.d(item108, item110);
            return item111;
        }
        return item;
    }

    public static final I7.O d(I7.O item, java.util.List newArguments, I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) newArguments, "newArguments");
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        boolean flag = newArguments.isEmpty();
        if (!flag) {
            boolean flag2 = newArguments.isEmpty();
            if (!flag2) {
                boolean flag3 = item instanceof K7.h;
                if (!flag3) {
                    I7.h0 item2 = ((I7.G) item).J0();
                    boolean flag4 = ((I7.G) item).K0();
                    return I7.H.j(newAttributes, item2, newArguments, flag4, (J7.g) null, 16, (Object) null);
                }
                K7.h item3 = (K7.h) item;
                K7.h item4 = item3.V0(newArguments);
                return item4;
            }
            return item.R0(newAttributes);
        }
        I7.d0 item5 = ((I7.G) item).I0();
        if (newAttributes != item5) {
            boolean flag5 = newArguments.isEmpty();
            if (!flag5) {
                boolean flag6 = item instanceof K7.h;
                if (!flag6) {
                    I7.h0 item6 = ((I7.G) item).J0();
                    boolean flag7 = ((I7.G) item).K0();
                    return I7.H.j(newAttributes, item6, newArguments, flag7, (J7.g) null, 16, (Object) null);
                }
                K7.h item7 = (K7.h) item;
                K7.h item8 = item7.V0(newArguments);
                return item8;
            }
            return item.R0(newAttributes);
        }
        return item;
    }

    public static I7.G e(I7.G item, java.util.List list, S6.g item2, java.util.List list2, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                int value4 = (value & 4);
                if (value4 == 0) {
                    return I7.p0.c(item, list, item2, list2);
                }
                return I7.p0.c(item, list, item2, list);
            }
            S6.g item3 = item.getAnnotations();
            int value5 = (value & 4);
            if (value5 == 0) {
                return I7.p0.c(item, list, item3, list2);
            }
            return I7.p0.c(item, list, item3, list);
        }
        java.util.List list3 = item.H0();
        int value6 = (value & 2);
        if (value6 == 0) {
            int value7 = (value & 4);
            if (value7 == 0) {
                return I7.p0.c(item, list3, item2, list2);
            }
            return I7.p0.c(item, list3, item2, list3);
        }
        S6.g item4 = item.getAnnotations();
        int value8 = (value & 4);
        if (value8 == 0) {
            return I7.p0.c(item, list3, item4, list2);
        }
        return I7.p0.c(item, list3, item4, list3);
    }

    public static I7.O f(I7.O item, java.util.List list, I7.d0 item2, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return I7.p0.d(item, list, item2);
            }
            I7.d0 item3 = ((I7.G) item).I0();
            return I7.p0.d(item, list, item3);
        }
        java.util.List list2 = ((I7.G) item).H0();
        int value4 = (value & 2);
        if (value4 == 0) {
            return I7.p0.d(item, list2, item2);
        }
        I7.d0 item4 = ((I7.G) item).I0();
        return I7.p0.d(item, list2, item4);
    }
}
