package N0;

/** ProtectionManager.kt */
public final class g$J0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final y4.c i;

    public g$J0(N0.g item, y4.c item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.a item2 = N0.g.o(item);
        if (item2 == null) {
            N0.g item3 = this.e;
            N0.i$b item4 = N0.i$b.ConfigurationIsNull;
            N0.g.e(item3, item4);
            return Boolean.FALSE;
        }
        N0.g item5 = this.e;
        N0.g.P(item5, item2);
        S0.a$b item6 = item2.q();
        com.adguard.android.storage.RoutingMode routingMode = item6.e();
        E4.e item7 = E4.e.a;
        E4.b item8 = item7.e();
        E4.b$a item9 = E4.b$a.a;
        boolean flag = kotlin.jvm.internal.p.a((Object) item8, (Object) item9);
        boolean flag2 = (flag ^ true);
        com.adguard.android.storage.RoutingMode routingMode2 = com.adguard.android.storage.RoutingMode.AutoProxy;
        if (routingMode != routingMode2) {
            com.adguard.android.storage.RoutingMode routingMode3 = com.adguard.android.storage.RoutingMode.ManualProxy;
            if (routingMode != routingMode3) {
                if (0 == 0) {
                    int[] array = N0.g$J0$a.a;
                    int value = ((Enum) routingMode).ordinal();
                    int value2 = array[value];
                    if (value2 == 1) {
                        N0.g item10 = this.e;
                        y4.c item11 = this.i;
                        N0.i$b item12 = N0.g.O(item10, item2, item11);
                        boolean flag3 = N0.g.f(item10, item12);
                        return Boolean.valueOf(flag3);
                    }
                    if (value2 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value2 != 3) {
                        m6.l item13 = new m6.l();
                        throw item13;
                    }
                    N0.g item14 = this.e;
                    N0.i$b item15 = N0.g.R(item14, item2);
                    boolean flag4 = N0.g.f(item14, item15);
                    return Boolean.valueOf(flag4);
                }
                N0.g item16 = this.e;
                N0.i$b item17 = N0.i$b.InappropriateRoutingMode;
                N0.g.e(item16, item17);
                return Boolean.FALSE;
            }
            if (flag2) {
                if (0 == 0) {
                    int[] array2 = N0.g$J0$a.a;
                    int value3 = ((Enum) routingMode).ordinal();
                    int value4 = array2[value3];
                    if (value4 == 1) {
                        N0.g item18 = this.e;
                        y4.c item19 = this.i;
                        N0.i$b item20 = N0.g.O(item18, item2, item19);
                        boolean flag5 = N0.g.f(item18, item20);
                        return Boolean.valueOf(flag5);
                    }
                    if (value4 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value4 != 3) {
                        m6.l item21 = new m6.l();
                        throw item21;
                    }
                    N0.g item22 = this.e;
                    N0.i$b item23 = N0.g.R(item22, item2);
                    boolean flag6 = N0.g.f(item22, item23);
                    return Boolean.valueOf(flag6);
                }
                N0.g item24 = this.e;
                N0.i$b item25 = N0.i$b.InappropriateRoutingMode;
                N0.g.e(item24, item25);
                return Boolean.FALSE;
            }
            n2.a item26 = n2.a.a;
            boolean flag7 = item26.e();
            if (!flag7) {
                if (0 == 0) {
                    int[] array3 = N0.g$J0$a.a;
                    int value5 = ((Enum) routingMode).ordinal();
                    int value6 = array3[value5];
                    if (value6 == 1) {
                        N0.g item27 = this.e;
                        y4.c item28 = this.i;
                        N0.i$b item29 = N0.g.O(item27, item2, item28);
                        boolean flag8 = N0.g.f(item27, item29);
                        return Boolean.valueOf(flag8);
                    }
                    if (value6 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value6 != 3) {
                        m6.l item30 = new m6.l();
                        throw item30;
                    }
                    N0.g item31 = this.e;
                    N0.i$b item32 = N0.g.R(item31, item2);
                    boolean flag9 = N0.g.f(item31, item32);
                    return Boolean.valueOf(flag9);
                }
                N0.g item33 = this.e;
                N0.i$b item34 = N0.i$b.InappropriateRoutingMode;
                N0.g.e(item33, item34);
                return Boolean.FALSE;
            }
            N0.g item35 = this.e;
            N0.i$b item36 = N0.i$b.InappropriateRoutingMode;
            N0.g.e(item35, item36);
            return Boolean.FALSE;
        }
        if (flag2) {
            com.adguard.android.storage.RoutingMode routingMode4 = com.adguard.android.storage.RoutingMode.ManualProxy;
            if (routingMode != routingMode4) {
                if (0 == 0) {
                    int[] array4 = N0.g$J0$a.a;
                    int value7 = ((Enum) routingMode).ordinal();
                    int value8 = array4[value7];
                    if (value8 == 1) {
                        N0.g item37 = this.e;
                        y4.c item38 = this.i;
                        N0.i$b item39 = N0.g.O(item37, item2, item38);
                        boolean flag10 = N0.g.f(item37, item39);
                        return Boolean.valueOf(flag10);
                    }
                    if (value8 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value8 != 3) {
                        m6.l item40 = new m6.l();
                        throw item40;
                    }
                    N0.g item41 = this.e;
                    N0.i$b item42 = N0.g.R(item41, item2);
                    boolean flag11 = N0.g.f(item41, item42);
                    return Boolean.valueOf(flag11);
                }
                N0.g item43 = this.e;
                N0.i$b item44 = N0.i$b.InappropriateRoutingMode;
                N0.g.e(item43, item44);
                return Boolean.FALSE;
            }
            if (flag2) {
                if (0 == 0) {
                    int[] array5 = N0.g$J0$a.a;
                    int value9 = ((Enum) routingMode).ordinal();
                    int value10 = array5[value9];
                    if (value10 == 1) {
                        N0.g item45 = this.e;
                        y4.c item46 = this.i;
                        N0.i$b item47 = N0.g.O(item45, item2, item46);
                        boolean flag12 = N0.g.f(item45, item47);
                        return Boolean.valueOf(flag12);
                    }
                    if (value10 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value10 != 3) {
                        m6.l item48 = new m6.l();
                        throw item48;
                    }
                    N0.g item49 = this.e;
                    N0.i$b item50 = N0.g.R(item49, item2);
                    boolean flag13 = N0.g.f(item49, item50);
                    return Boolean.valueOf(flag13);
                }
                N0.g item51 = this.e;
                N0.i$b item52 = N0.i$b.InappropriateRoutingMode;
                N0.g.e(item51, item52);
                return Boolean.FALSE;
            }
            n2.a item53 = n2.a.a;
            boolean flag14 = item53.e();
            if (!flag14) {
                if (0 == 0) {
                    int[] array6 = N0.g$J0$a.a;
                    int value11 = ((Enum) routingMode).ordinal();
                    int value12 = array6[value11];
                    if (value12 == 1) {
                        N0.g item54 = this.e;
                        y4.c item55 = this.i;
                        N0.i$b item56 = N0.g.O(item54, item2, item55);
                        boolean flag15 = N0.g.f(item54, item56);
                        return Boolean.valueOf(flag15);
                    }
                    if (value12 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value12 != 3) {
                        m6.l item57 = new m6.l();
                        throw item57;
                    }
                    N0.g item58 = this.e;
                    N0.i$b item59 = N0.g.R(item58, item2);
                    boolean flag16 = N0.g.f(item58, item59);
                    return Boolean.valueOf(flag16);
                }
                N0.g item60 = this.e;
                N0.i$b item61 = N0.i$b.InappropriateRoutingMode;
                N0.g.e(item60, item61);
                return Boolean.FALSE;
            }
            N0.g item62 = this.e;
            N0.i$b item63 = N0.i$b.InappropriateRoutingMode;
            N0.g.e(item62, item63);
            return Boolean.FALSE;
        }
        com.adguard.android.storage.RoutingMode routingMode5 = com.adguard.android.storage.RoutingMode.ManualProxy;
        if (routingMode != routingMode5) {
            if (1 == 0) {
                int[] array7 = N0.g$J0$a.a;
                int value13 = ((Enum) routingMode).ordinal();
                int value14 = array7[value13];
                if (value14 == 1) {
                    N0.g item64 = this.e;
                    y4.c item65 = this.i;
                    N0.i$b item66 = N0.g.O(item64, item2, item65);
                    boolean flag17 = N0.g.f(item64, item66);
                    return Boolean.valueOf(flag17);
                }
                if (value14 == 2) {
                    return Boolean.valueOf(true);
                }
                if (value14 != 3) {
                    m6.l item67 = new m6.l();
                    throw item67;
                }
                N0.g item68 = this.e;
                N0.i$b item69 = N0.g.R(item68, item2);
                boolean flag18 = N0.g.f(item68, item69);
                return Boolean.valueOf(flag18);
            }
            N0.g item70 = this.e;
            N0.i$b item71 = N0.i$b.InappropriateRoutingMode;
            N0.g.e(item70, item71);
            return Boolean.FALSE;
        }
        if (flag2) {
            if (1 == 0) {
                int[] array8 = N0.g$J0$a.a;
                int value15 = ((Enum) routingMode).ordinal();
                int value16 = array8[value15];
                if (value16 == 1) {
                    N0.g item72 = this.e;
                    y4.c item73 = this.i;
                    N0.i$b item74 = N0.g.O(item72, item2, item73);
                    boolean flag19 = N0.g.f(item72, item74);
                    return Boolean.valueOf(flag19);
                }
                if (value16 == 2) {
                    return Boolean.valueOf(true);
                }
                if (value16 != 3) {
                    m6.l item75 = new m6.l();
                    throw item75;
                }
                N0.g item76 = this.e;
                N0.i$b item77 = N0.g.R(item76, item2);
                boolean flag20 = N0.g.f(item76, item77);
                return Boolean.valueOf(flag20);
            }
            N0.g item78 = this.e;
            N0.i$b item79 = N0.i$b.InappropriateRoutingMode;
            N0.g.e(item78, item79);
            return Boolean.FALSE;
        }
        n2.a item80 = n2.a.a;
        boolean flag21 = item80.e();
        if (!flag21) {
            if (1 == 0) {
                int[] array9 = N0.g$J0$a.a;
                int value17 = ((Enum) routingMode).ordinal();
                int value18 = array9[value17];
                if (value18 == 1) {
                    N0.g item81 = this.e;
                    y4.c item82 = this.i;
                    N0.i$b item83 = N0.g.O(item81, item2, item82);
                    boolean flag22 = N0.g.f(item81, item83);
                    return Boolean.valueOf(flag22);
                }
                if (value18 == 2) {
                    return Boolean.valueOf(true);
                }
                if (value18 != 3) {
                    m6.l item84 = new m6.l();
                    throw item84;
                }
                N0.g item85 = this.e;
                N0.i$b item86 = N0.g.R(item85, item2);
                boolean flag23 = N0.g.f(item85, item86);
                return Boolean.valueOf(flag23);
            }
            N0.g item87 = this.e;
            N0.i$b item88 = N0.i$b.InappropriateRoutingMode;
            N0.g.e(item87, item88);
            return Boolean.FALSE;
        }
        N0.g item89 = this.e;
        N0.i$b item90 = N0.i$b.InappropriateRoutingMode;
        N0.g.e(item89, item90);
        return Boolean.FALSE;
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
