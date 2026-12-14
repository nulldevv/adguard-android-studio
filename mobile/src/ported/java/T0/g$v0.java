package T0;

/** ProtectionManager.kt */
public final class g$v0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$v0(T0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.a item2 = T0.g.o(item);
        if (item2 == null) {
            T0.g item3 = this.e;
            T0.i$b item4 = T0.i$b.ConfigurationIsNull;
            T0.g.e(item3, item4);
            return Boolean.FALSE;
        }
        T0.g item5 = this.e;
        T0.g.P(item5, item2);
        Y0.c$b item6 = item2.q();
        com.adguard.android.storage.RoutingMode routingMode = item6.e();
        I5.c item7 = I5.c.a;
        I5.b item8 = item7.f();
        I5.b$a item9 = I5.b$a.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item8, (Object) item9);
        boolean flag2 = (flag ^ true);
        com.adguard.android.storage.RoutingMode routingMode2 = com.adguard.android.storage.RoutingMode.AutoProxy;
        if (routingMode != routingMode2) {
            com.adguard.android.storage.RoutingMode routingMode3 = com.adguard.android.storage.RoutingMode.ManualProxy;
            if (routingMode != routingMode3) {
                if (0 == 0) {
                    Y0.c$b item10 = item2.q();
                    com.adguard.android.storage.RoutingMode routingMode4 = item10.e();
                    int[] array = T0.g$v0$a.a;
                    int value = ((Enum) routingMode4).ordinal();
                    int value2 = array[value];
                    if (value2 == 1) {
                        T0.g item11 = this.e;
                        T0.i$b item12 = T0.g.M0(item11, item2, (C5.c) null, 2, (Object) null);
                        boolean flag3 = T0.g.f(item11, item12);
                        return Boolean.valueOf(flag3);
                    }
                    if (value2 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value2 != 3) {
                        e7.l item13 = new e7.l();
                        throw item13;
                    }
                    T0.g item14 = this.e;
                    T0.i$b item15 = T0.g.R(item14, item2);
                    boolean flag4 = T0.g.f(item14, item15);
                    return Boolean.valueOf(flag4);
                }
                T0.g item16 = this.e;
                T0.i$b item17 = T0.i$b.InappropriateRoutingMode;
                T0.g.e(item16, item17);
                return Boolean.FALSE;
            }
            if (flag2) {
                if (0 == 0) {
                    Y0.c$b item18 = item2.q();
                    com.adguard.android.storage.RoutingMode routingMode5 = item18.e();
                    int[] array2 = T0.g$v0$a.a;
                    int value3 = ((Enum) routingMode5).ordinal();
                    int value4 = array2[value3];
                    if (value4 == 1) {
                        T0.g item19 = this.e;
                        T0.i$b item20 = T0.g.M0(item19, item2, (C5.c) null, 2, (Object) null);
                        boolean flag5 = T0.g.f(item19, item20);
                        return Boolean.valueOf(flag5);
                    }
                    if (value4 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value4 != 3) {
                        e7.l item21 = new e7.l();
                        throw item21;
                    }
                    T0.g item22 = this.e;
                    T0.i$b item23 = T0.g.R(item22, item2);
                    boolean flag6 = T0.g.f(item22, item23);
                    return Boolean.valueOf(flag6);
                }
                T0.g item24 = this.e;
                T0.i$b item25 = T0.i$b.InappropriateRoutingMode;
                T0.g.e(item24, item25);
                return Boolean.FALSE;
            }
            k3.a item26 = k3.a.a;
            boolean flag7 = item26.e();
            if (!flag7) {
                if (0 == 0) {
                    Y0.c$b item27 = item2.q();
                    com.adguard.android.storage.RoutingMode routingMode6 = item27.e();
                    int[] array3 = T0.g$v0$a.a;
                    int value5 = ((Enum) routingMode6).ordinal();
                    int value6 = array3[value5];
                    if (value6 == 1) {
                        T0.g item28 = this.e;
                        T0.i$b item29 = T0.g.M0(item28, item2, (C5.c) null, 2, (Object) null);
                        boolean flag8 = T0.g.f(item28, item29);
                        return Boolean.valueOf(flag8);
                    }
                    if (value6 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value6 != 3) {
                        e7.l item30 = new e7.l();
                        throw item30;
                    }
                    T0.g item31 = this.e;
                    T0.i$b item32 = T0.g.R(item31, item2);
                    boolean flag9 = T0.g.f(item31, item32);
                    return Boolean.valueOf(flag9);
                }
                T0.g item33 = this.e;
                T0.i$b item34 = T0.i$b.InappropriateRoutingMode;
                T0.g.e(item33, item34);
                return Boolean.FALSE;
            }
            T0.g item35 = this.e;
            T0.i$b item36 = T0.i$b.InappropriateRoutingMode;
            T0.g.e(item35, item36);
            return Boolean.FALSE;
        }
        if (flag2) {
            com.adguard.android.storage.RoutingMode routingMode7 = com.adguard.android.storage.RoutingMode.ManualProxy;
            if (routingMode != routingMode7) {
                if (0 == 0) {
                    Y0.c$b item37 = item2.q();
                    com.adguard.android.storage.RoutingMode routingMode8 = item37.e();
                    int[] array4 = T0.g$v0$a.a;
                    int value7 = ((Enum) routingMode8).ordinal();
                    int value8 = array4[value7];
                    if (value8 == 1) {
                        T0.g item38 = this.e;
                        T0.i$b item39 = T0.g.M0(item38, item2, (C5.c) null, 2, (Object) null);
                        boolean flag10 = T0.g.f(item38, item39);
                        return Boolean.valueOf(flag10);
                    }
                    if (value8 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value8 != 3) {
                        e7.l item40 = new e7.l();
                        throw item40;
                    }
                    T0.g item41 = this.e;
                    T0.i$b item42 = T0.g.R(item41, item2);
                    boolean flag11 = T0.g.f(item41, item42);
                    return Boolean.valueOf(flag11);
                }
                T0.g item43 = this.e;
                T0.i$b item44 = T0.i$b.InappropriateRoutingMode;
                T0.g.e(item43, item44);
                return Boolean.FALSE;
            }
            if (flag2) {
                if (0 == 0) {
                    Y0.c$b item45 = item2.q();
                    com.adguard.android.storage.RoutingMode routingMode9 = item45.e();
                    int[] array5 = T0.g$v0$a.a;
                    int value9 = ((Enum) routingMode9).ordinal();
                    int value10 = array5[value9];
                    if (value10 == 1) {
                        T0.g item46 = this.e;
                        T0.i$b item47 = T0.g.M0(item46, item2, (C5.c) null, 2, (Object) null);
                        boolean flag12 = T0.g.f(item46, item47);
                        return Boolean.valueOf(flag12);
                    }
                    if (value10 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value10 != 3) {
                        e7.l item48 = new e7.l();
                        throw item48;
                    }
                    T0.g item49 = this.e;
                    T0.i$b item50 = T0.g.R(item49, item2);
                    boolean flag13 = T0.g.f(item49, item50);
                    return Boolean.valueOf(flag13);
                }
                T0.g item51 = this.e;
                T0.i$b item52 = T0.i$b.InappropriateRoutingMode;
                T0.g.e(item51, item52);
                return Boolean.FALSE;
            }
            k3.a item53 = k3.a.a;
            boolean flag14 = item53.e();
            if (!flag14) {
                if (0 == 0) {
                    Y0.c$b item54 = item2.q();
                    com.adguard.android.storage.RoutingMode routingMode10 = item54.e();
                    int[] array6 = T0.g$v0$a.a;
                    int value11 = ((Enum) routingMode10).ordinal();
                    int value12 = array6[value11];
                    if (value12 == 1) {
                        T0.g item55 = this.e;
                        T0.i$b item56 = T0.g.M0(item55, item2, (C5.c) null, 2, (Object) null);
                        boolean flag15 = T0.g.f(item55, item56);
                        return Boolean.valueOf(flag15);
                    }
                    if (value12 == 2) {
                        return Boolean.valueOf(true);
                    }
                    if (value12 != 3) {
                        e7.l item57 = new e7.l();
                        throw item57;
                    }
                    T0.g item58 = this.e;
                    T0.i$b item59 = T0.g.R(item58, item2);
                    boolean flag16 = T0.g.f(item58, item59);
                    return Boolean.valueOf(flag16);
                }
                T0.g item60 = this.e;
                T0.i$b item61 = T0.i$b.InappropriateRoutingMode;
                T0.g.e(item60, item61);
                return Boolean.FALSE;
            }
            T0.g item62 = this.e;
            T0.i$b item63 = T0.i$b.InappropriateRoutingMode;
            T0.g.e(item62, item63);
            return Boolean.FALSE;
        }
        com.adguard.android.storage.RoutingMode routingMode11 = com.adguard.android.storage.RoutingMode.ManualProxy;
        if (routingMode != routingMode11) {
            if (1 == 0) {
                Y0.c$b item64 = item2.q();
                com.adguard.android.storage.RoutingMode routingMode12 = item64.e();
                int[] array7 = T0.g$v0$a.a;
                int value13 = ((Enum) routingMode12).ordinal();
                int value14 = array7[value13];
                if (value14 == 1) {
                    T0.g item65 = this.e;
                    T0.i$b item66 = T0.g.M0(item65, item2, (C5.c) null, 2, (Object) null);
                    boolean flag17 = T0.g.f(item65, item66);
                    return Boolean.valueOf(flag17);
                }
                if (value14 == 2) {
                    return Boolean.valueOf(true);
                }
                if (value14 != 3) {
                    e7.l item67 = new e7.l();
                    throw item67;
                }
                T0.g item68 = this.e;
                T0.i$b item69 = T0.g.R(item68, item2);
                boolean flag18 = T0.g.f(item68, item69);
                return Boolean.valueOf(flag18);
            }
            T0.g item70 = this.e;
            T0.i$b item71 = T0.i$b.InappropriateRoutingMode;
            T0.g.e(item70, item71);
            return Boolean.FALSE;
        }
        if (flag2) {
            if (1 == 0) {
                Y0.c$b item72 = item2.q();
                com.adguard.android.storage.RoutingMode routingMode13 = item72.e();
                int[] array8 = T0.g$v0$a.a;
                int value15 = ((Enum) routingMode13).ordinal();
                int value16 = array8[value15];
                if (value16 == 1) {
                    T0.g item73 = this.e;
                    T0.i$b item74 = T0.g.M0(item73, item2, (C5.c) null, 2, (Object) null);
                    boolean flag19 = T0.g.f(item73, item74);
                    return Boolean.valueOf(flag19);
                }
                if (value16 == 2) {
                    return Boolean.valueOf(true);
                }
                if (value16 != 3) {
                    e7.l item75 = new e7.l();
                    throw item75;
                }
                T0.g item76 = this.e;
                T0.i$b item77 = T0.g.R(item76, item2);
                boolean flag20 = T0.g.f(item76, item77);
                return Boolean.valueOf(flag20);
            }
            T0.g item78 = this.e;
            T0.i$b item79 = T0.i$b.InappropriateRoutingMode;
            T0.g.e(item78, item79);
            return Boolean.FALSE;
        }
        k3.a item80 = k3.a.a;
        boolean flag21 = item80.e();
        if (!flag21) {
            if (1 == 0) {
                Y0.c$b item81 = item2.q();
                com.adguard.android.storage.RoutingMode routingMode14 = item81.e();
                int[] array9 = T0.g$v0$a.a;
                int value17 = ((Enum) routingMode14).ordinal();
                int value18 = array9[value17];
                if (value18 == 1) {
                    T0.g item82 = this.e;
                    T0.i$b item83 = T0.g.M0(item82, item2, (C5.c) null, 2, (Object) null);
                    boolean flag22 = T0.g.f(item82, item83);
                    return Boolean.valueOf(flag22);
                }
                if (value18 == 2) {
                    return Boolean.valueOf(true);
                }
                if (value18 != 3) {
                    e7.l item84 = new e7.l();
                    throw item84;
                }
                T0.g item85 = this.e;
                T0.i$b item86 = T0.g.R(item85, item2);
                boolean flag23 = T0.g.f(item85, item86);
                return Boolean.valueOf(flag23);
            }
            T0.g item87 = this.e;
            T0.i$b item88 = T0.i$b.InappropriateRoutingMode;
            T0.g.e(item87, item88);
            return Boolean.FALSE;
        }
        T0.g item89 = this.e;
        T0.i$b item90 = T0.i$b.InappropriateRoutingMode;
        T0.g.e(item89, item90);
        return Boolean.FALSE;
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
