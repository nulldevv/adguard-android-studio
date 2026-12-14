package A8;

/** TypeSubstitution.kt */
public final class p0 {
    private p0() {}

    public static final A8.O a(A8.G item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.w0 item2 = item.M0();
        boolean flag = item2 instanceof A8.O;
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
        A8.O item3 = (A8.O) item2;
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

    public static final A8.G b(A8.G item, java.util.List newArguments, K7.g newAnnotations) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) newArguments, "newArguments");
        kotlin.jvm.internal.p.g((Object) newAnnotations, "newAnnotations");
        return A8.p0.e(item, newArguments, newAnnotations, (java.util.List) null, 4, (Object) null);
    }

    public static final A8.G c(A8.G item, java.util.List newArguments, K7.g newAnnotations, java.util.List newArgumentsForUpperBound) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) newArguments, "newArguments");
        kotlin.jvm.internal.p.g((Object) newAnnotations, "newAnnotations");
        kotlin.jvm.internal.p.g((Object) newArgumentsForUpperBound, "newArgumentsForUpperBound");
        boolean flag = newArguments.isEmpty();
        if (flag) {
            K7.g item2 = item.getAnnotations();
            if (newAnnotations != item2) {
                A8.d0 item3 = item.I0();
                boolean flag2 = newAnnotations instanceof K7.l;
                if (!flag2) {
                    A8.d0 item4 = A8.e0.a(item3, newAnnotations);
                    A8.w0 item5 = item.M0();
                    boolean flag3 = item5 instanceof A8.A;
                    if (!flag3) {
                        boolean flag4 = item5 instanceof A8.O;
                        if (!flag4) {
                            e7.l item6 = new e7.l();
                            throw item6;
                        }
                        A8.O item7 = (A8.O) item5;
                        A8.O item8 = A8.p0.d(item7, newArguments, item4);
                        return item8;
                    }
                    A8.A item9 = (A8.A) item5;
                    A8.O item10 = item9.R0();
                    A8.O item11 = A8.p0.d(item10, newArguments, item4);
                    A8.O item12 = item9.S0();
                    A8.O item13 = A8.p0.d(item12, newArgumentsForUpperBound, item4);
                    A8.w0 item14 = A8.H.d(item11, item13);
                    return item14;
                }
                boolean flag5 = newAnnotations.isEmpty();
                if (!flag5) {
                    A8.d0 item15 = A8.e0.a(item3, newAnnotations);
                    A8.w0 item16 = item.M0();
                    boolean flag6 = item16 instanceof A8.A;
                    if (!flag6) {
                        boolean flag7 = item16 instanceof A8.O;
                        if (!flag7) {
                            e7.l item17 = new e7.l();
                            throw item17;
                        }
                        A8.O item18 = (A8.O) item16;
                        A8.O item19 = A8.p0.d(item18, newArguments, item15);
                        return item19;
                    }
                    A8.A item20 = (A8.A) item16;
                    A8.O item21 = item20.R0();
                    A8.O item22 = A8.p0.d(item21, newArguments, item15);
                    A8.O item23 = item20.S0();
                    A8.O item24 = A8.p0.d(item23, newArgumentsForUpperBound, item15);
                    A8.w0 item25 = A8.H.d(item22, item24);
                    return item25;
                }
                K7.g$a item26 = K7.g.a;
                K7.g item27 = item26.b();
                A8.d0 item28 = A8.e0.a(item3, item27);
                A8.w0 item29 = item.M0();
                boolean flag8 = item29 instanceof A8.A;
                if (!flag8) {
                    boolean flag9 = item29 instanceof A8.O;
                    if (!flag9) {
                        e7.l item30 = new e7.l();
                        throw item30;
                    }
                    A8.O item31 = (A8.O) item29;
                    A8.O item32 = A8.p0.d(item31, newArguments, item28);
                    return item32;
                }
                A8.A item33 = (A8.A) item29;
                A8.O item34 = item33.R0();
                A8.O item35 = A8.p0.d(item34, newArguments, item28);
                A8.O item36 = item33.S0();
                A8.O item37 = A8.p0.d(item36, newArgumentsForUpperBound, item28);
                A8.w0 item38 = A8.H.d(item35, item37);
                return item38;
            }
            return item;
        }
        java.util.List list = item.H0();
        if (newArguments != list) {
            A8.d0 item39 = item.I0();
            boolean flag10 = newAnnotations instanceof K7.l;
            if (!flag10) {
                A8.d0 item40 = A8.e0.a(item39, newAnnotations);
                A8.w0 item41 = item.M0();
                boolean flag11 = item41 instanceof A8.A;
                if (!flag11) {
                    boolean flag12 = item41 instanceof A8.O;
                    if (!flag12) {
                        e7.l item42 = new e7.l();
                        throw item42;
                    }
                    A8.O item43 = (A8.O) item41;
                    A8.O item44 = A8.p0.d(item43, newArguments, item40);
                    return item44;
                }
                A8.A item45 = (A8.A) item41;
                A8.O item46 = item45.R0();
                A8.O item47 = A8.p0.d(item46, newArguments, item40);
                A8.O item48 = item45.S0();
                A8.O item49 = A8.p0.d(item48, newArgumentsForUpperBound, item40);
                A8.w0 item50 = A8.H.d(item47, item49);
                return item50;
            }
            boolean flag13 = newAnnotations.isEmpty();
            if (!flag13) {
                A8.d0 item51 = A8.e0.a(item39, newAnnotations);
                A8.w0 item52 = item.M0();
                boolean flag14 = item52 instanceof A8.A;
                if (!flag14) {
                    boolean flag15 = item52 instanceof A8.O;
                    if (!flag15) {
                        e7.l item53 = new e7.l();
                        throw item53;
                    }
                    A8.O item54 = (A8.O) item52;
                    A8.O item55 = A8.p0.d(item54, newArguments, item51);
                    return item55;
                }
                A8.A item56 = (A8.A) item52;
                A8.O item57 = item56.R0();
                A8.O item58 = A8.p0.d(item57, newArguments, item51);
                A8.O item59 = item56.S0();
                A8.O item60 = A8.p0.d(item59, newArgumentsForUpperBound, item51);
                A8.w0 item61 = A8.H.d(item58, item60);
                return item61;
            }
            K7.g$a item62 = K7.g.a;
            K7.g item63 = item62.b();
            A8.d0 item64 = A8.e0.a(item39, item63);
            A8.w0 item65 = item.M0();
            boolean flag16 = item65 instanceof A8.A;
            if (!flag16) {
                boolean flag17 = item65 instanceof A8.O;
                if (!flag17) {
                    e7.l item66 = new e7.l();
                    throw item66;
                }
                A8.O item67 = (A8.O) item65;
                A8.O item68 = A8.p0.d(item67, newArguments, item64);
                return item68;
            }
            A8.A item69 = (A8.A) item65;
            A8.O item70 = item69.R0();
            A8.O item71 = A8.p0.d(item70, newArguments, item64);
            A8.O item72 = item69.S0();
            A8.O item73 = A8.p0.d(item72, newArgumentsForUpperBound, item64);
            A8.w0 item74 = A8.H.d(item71, item73);
            return item74;
        }
        K7.g item75 = item.getAnnotations();
        if (newAnnotations != item75) {
            A8.d0 item76 = item.I0();
            boolean flag18 = newAnnotations instanceof K7.l;
            if (!flag18) {
                A8.d0 item77 = A8.e0.a(item76, newAnnotations);
                A8.w0 item78 = item.M0();
                boolean flag19 = item78 instanceof A8.A;
                if (!flag19) {
                    boolean flag20 = item78 instanceof A8.O;
                    if (!flag20) {
                        e7.l item79 = new e7.l();
                        throw item79;
                    }
                    A8.O item80 = (A8.O) item78;
                    A8.O item81 = A8.p0.d(item80, newArguments, item77);
                    return item81;
                }
                A8.A item82 = (A8.A) item78;
                A8.O item83 = item82.R0();
                A8.O item84 = A8.p0.d(item83, newArguments, item77);
                A8.O item85 = item82.S0();
                A8.O item86 = A8.p0.d(item85, newArgumentsForUpperBound, item77);
                A8.w0 item87 = A8.H.d(item84, item86);
                return item87;
            }
            boolean flag21 = newAnnotations.isEmpty();
            if (!flag21) {
                A8.d0 item88 = A8.e0.a(item76, newAnnotations);
                A8.w0 item89 = item.M0();
                boolean flag22 = item89 instanceof A8.A;
                if (!flag22) {
                    boolean flag23 = item89 instanceof A8.O;
                    if (!flag23) {
                        e7.l item90 = new e7.l();
                        throw item90;
                    }
                    A8.O item91 = (A8.O) item89;
                    A8.O item92 = A8.p0.d(item91, newArguments, item88);
                    return item92;
                }
                A8.A item93 = (A8.A) item89;
                A8.O item94 = item93.R0();
                A8.O item95 = A8.p0.d(item94, newArguments, item88);
                A8.O item96 = item93.S0();
                A8.O item97 = A8.p0.d(item96, newArgumentsForUpperBound, item88);
                A8.w0 item98 = A8.H.d(item95, item97);
                return item98;
            }
            K7.g$a item99 = K7.g.a;
            K7.g item100 = item99.b();
            A8.d0 item101 = A8.e0.a(item76, item100);
            A8.w0 item102 = item.M0();
            boolean flag24 = item102 instanceof A8.A;
            if (!flag24) {
                boolean flag25 = item102 instanceof A8.O;
                if (!flag25) {
                    e7.l item103 = new e7.l();
                    throw item103;
                }
                A8.O item104 = (A8.O) item102;
                A8.O item105 = A8.p0.d(item104, newArguments, item101);
                return item105;
            }
            A8.A item106 = (A8.A) item102;
            A8.O item107 = item106.R0();
            A8.O item108 = A8.p0.d(item107, newArguments, item101);
            A8.O item109 = item106.S0();
            A8.O item110 = A8.p0.d(item109, newArgumentsForUpperBound, item101);
            A8.w0 item111 = A8.H.d(item108, item110);
            return item111;
        }
        return item;
    }

    public static final A8.O d(A8.O item, java.util.List newArguments, A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) newArguments, "newArguments");
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        boolean flag = newArguments.isEmpty();
        if (!flag) {
            boolean flag2 = newArguments.isEmpty();
            if (!flag2) {
                boolean flag3 = item instanceof C8.h;
                if (!flag3) {
                    A8.h0 item2 = ((A8.G) item).J0();
                    boolean flag4 = ((A8.G) item).K0();
                    return A8.H.j(newAttributes, item2, newArguments, flag4, (B8.g) null, 16, (Object) null);
                }
                C8.h item3 = (C8.h) item;
                C8.h item4 = item3.V0(newArguments);
                return item4;
            }
            return item.R0(newAttributes);
        }
        A8.d0 item5 = ((A8.G) item).I0();
        if (newAttributes != item5) {
            boolean flag5 = newArguments.isEmpty();
            if (!flag5) {
                boolean flag6 = item instanceof C8.h;
                if (!flag6) {
                    A8.h0 item6 = ((A8.G) item).J0();
                    boolean flag7 = ((A8.G) item).K0();
                    return A8.H.j(newAttributes, item6, newArguments, flag7, (B8.g) null, 16, (Object) null);
                }
                C8.h item7 = (C8.h) item;
                C8.h item8 = item7.V0(newArguments);
                return item8;
            }
            return item.R0(newAttributes);
        }
        return item;
    }

    public static A8.G e(A8.G item, java.util.List list, K7.g item2, java.util.List list2, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                int value4 = (value & 4);
                if (value4 == 0) {
                    return A8.p0.c(item, list, item2, list2);
                }
                return A8.p0.c(item, list, item2, list);
            }
            K7.g item3 = item.getAnnotations();
            int value5 = (value & 4);
            if (value5 == 0) {
                return A8.p0.c(item, list, item3, list2);
            }
            return A8.p0.c(item, list, item3, list);
        }
        java.util.List list3 = item.H0();
        int value6 = (value & 2);
        if (value6 == 0) {
            int value7 = (value & 4);
            if (value7 == 0) {
                return A8.p0.c(item, list3, item2, list2);
            }
            return A8.p0.c(item, list3, item2, list3);
        }
        K7.g item4 = item.getAnnotations();
        int value8 = (value & 4);
        if (value8 == 0) {
            return A8.p0.c(item, list3, item4, list2);
        }
        return A8.p0.c(item, list3, item4, list3);
    }

    public static A8.O f(A8.O item, java.util.List list, A8.d0 item2, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return A8.p0.d(item, list, item2);
            }
            A8.d0 item3 = ((A8.G) item).I0();
            return A8.p0.d(item, list, item3);
        }
        java.util.List list2 = ((A8.G) item).H0();
        int value4 = (value & 2);
        if (value4 == 0) {
            return A8.p0.d(item, list2, item2);
        }
        A8.d0 item4 = ((A8.G) item).I0();
        return A8.p0.d(item, list2, item4);
    }
}
