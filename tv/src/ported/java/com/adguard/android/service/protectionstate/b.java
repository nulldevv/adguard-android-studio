package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b {
    public static final com.adguard.android.service.protectionstate.b$g j;
    public static final F2.n k;
    public final android.content.Context a;
    public final C0.d b;
    public final U0.a c;
    public final i0.c d;
    public final p2.K e;
    public final com.adguard.android.service.protectionstate.a f;
    public final p2.K g;
    public a1.a$a h;
    public com.adguard.android.service.protectionstate.c i;

    static {
        com.adguard.android.service.protectionstate.b$g item = new com.adguard.android.service.protectionstate.b$g((kotlin.jvm.internal.h) null);
        j = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.android.service.protectionstate.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        k = item3;
    }

    public b(android.content.Context context, C0.d item, U0.a item2, i0.c item3, p2.e item4, p2.M item5) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) item, "outboundProxyManager");
        kotlin.jvm.internal.p.f((Object) item2, "settingsManager");
        kotlin.jvm.internal.p.f((Object) item3, "integrationManager");
        kotlin.jvm.internal.p.f((Object) item4, "bus");
        kotlin.jvm.internal.p.f((Object) item5, "threading");
        this.a = context;
        this.b = item;
        this.c = item2;
        this.d = item3;
        p2.K item6 = item5.b("protection-state-foreground-service");
        this.e = item6;
        com.adguard.android.service.protectionstate.a item7 = new com.adguard.android.service.protectionstate.a();
        this.f = item7;
        p2.K item8 = item5.b("protection-state-service-supporter");
        this.g = item8;
        com.adguard.android.service.protectionstate.c$i item9 = com.adguard.android.service.protectionstate.c$i.e;
        this.i = item9;
        com.adguard.android.service.protectionstate.b$a item10 = new com.adguard.android.service.protectionstate.b$a((Object) this);
        Class type = N0.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item4.c((Object) kClass, false, false, true, (kotlin.jvm.functions.Function1) item10);
        com.adguard.android.service.protectionstate.b$b item11 = new com.adguard.android.service.protectionstate.b$b((Object) this);
        Class type2 = i0.c$b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        item4.c((Object) kClass2, false, false, true, (kotlin.jvm.functions.Function1) item11);
        com.adguard.android.service.protectionstate.b$c item12 = new com.adguard.android.service.protectionstate.b$c((Object) this);
        Class type3 = a1.a$a.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        item4.c((Object) kClass3, false, false, true, (kotlin.jvm.functions.Function1) item12);
        com.adguard.android.service.protectionstate.b$d item13 = new com.adguard.android.service.protectionstate.b$d((Object) this);
        Class type4 = i0.c$a.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
        item4.c((Object) kClass4, false, false, true, (kotlin.jvm.functions.Function1) item13);
        com.adguard.android.service.protectionstate.b$e item14 = new com.adguard.android.service.protectionstate.b$e((Object) this);
        Class type5 = h3.b.class;
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
        item4.c((Object) kClass5, false, false, true, (kotlin.jvm.functions.Function1) item14);
        com.adguard.android.service.protectionstate.b$f item15 = com.adguard.android.service.protectionstate.b$f.e;
        ((p2.O) item8).a((B6.a) item15);
    }

    public static final void a(com.adguard.android.service.protectionstate.b item) {
        item.k();
    }

    public static final F2.n b() {
        return com.adguard.android.service.protectionstate.b.k;
    }

    public static final void c(com.adguard.android.service.protectionstate.b item, a1.a$a item2) {
        item.n(item2);
    }

    public static final void d(com.adguard.android.service.protectionstate.b item, i0.c$a item2) {
        item.o(item2);
    }

    public static final void e(com.adguard.android.service.protectionstate.b item, i0.c$b item2) {
        item.p(item2);
    }

    public static final void f(com.adguard.android.service.protectionstate.b item, N0.i item2) {
        item.q(item2);
    }

    public static final void g(com.adguard.android.service.protectionstate.b item, h3.b item2) {
        item.r(item2);
    }

    public static final void h(com.adguard.android.service.protectionstate.b item, com.adguard.android.service.protectionstate.c item2) {
        item.i = item2;
    }

    public static final void i(com.adguard.android.service.protectionstate.b item, a1.a$a item2) {
        item.h = item2;
    }

    public static final com.adguard.android.service.protectionstate.c j(com.adguard.android.service.protectionstate.b item, N0.i item2) {
        return item.s(item2);
    }

    public final void k() {
        U0.a item = this.c;
        boolean flag = item.e1();
        if (flag) {
            i0.c item2 = this.d;
            boolean flag2 = item2.u1();
            C0.d item3 = this.b;
            C0.c item4 = item3.E0();
            if (item4 == null) {
                C0.d item5 = this.b;
                boolean flag3 = item5.s();
                com.adguard.android.service.protectionstate.c item6 = this.i;
                com.adguard.android.service.protectionstate.c$h item7 = com.adguard.android.service.protectionstate.c$h.e;
                boolean flag4 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                if (!flag4) {
                    com.adguard.android.service.protectionstate.c$g item8 = com.adguard.android.service.protectionstate.c$g.e;
                    boolean flag5 = kotlin.jvm.internal.p.a((Object) item6, (Object) item8);
                    if (!flag5) {
                        com.adguard.android.service.protectionstate.c$f item9 = com.adguard.android.service.protectionstate.c$f.e;
                        boolean flag6 = kotlin.jvm.internal.p.a((Object) item6, (Object) item9);
                        if (!flag6) {
                            com.adguard.android.service.protectionstate.c$c item10 = com.adguard.android.service.protectionstate.c$c.e;
                            boolean flag7 = kotlin.jvm.internal.p.a((Object) item6, (Object) item10);
                            if (!flag7) {
                                boolean flag8 = item6 instanceof com.adguard.android.service.protectionstate.c$e;
                                if (!flag8) {
                                    com.adguard.android.service.protectionstate.c$d item11 = com.adguard.android.service.protectionstate.c$d.e;
                                    boolean flag9 = kotlin.jvm.internal.p.a((Object) item6, (Object) item11);
                                    if (!flag9) {
                                        com.adguard.android.service.protectionstate.c$i item12 = com.adguard.android.service.protectionstate.c$i.e;
                                        boolean flag10 = kotlin.jvm.internal.p.a((Object) item6, (Object) item12);
                                        if (!flag10) {
                                            return;
                                        }
                                        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item13 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                        android.content.Context context = this.a;
                                        com.adguard.android.service.protectionstate.c item14 = this.i;
                                        item13.t(context, item14);
                                        return;
                                    }
                                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item15 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                    android.content.Context context2 = this.a;
                                    com.adguard.android.service.protectionstate.c item16 = this.i;
                                    a1.a$a item17 = this.h;
                                    item15.s(context2, item16, item17, (String) null, flag3, flag2);
                                    return;
                                }
                                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item18 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                android.content.Context context3 = this.a;
                                com.adguard.android.service.protectionstate.c item19 = this.i;
                                a1.a$a item20 = this.h;
                                item18.s(context3, item19, item20, (String) null, flag3, flag2);
                                return;
                            }
                            com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item21 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                            android.content.Context context4 = this.a;
                            com.adguard.android.service.protectionstate.c item22 = this.i;
                            a1.a$a item23 = this.h;
                            item21.s(context4, item22, item23, (String) null, flag3, flag2);
                            return;
                        }
                        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item24 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                        android.content.Context context5 = this.a;
                        com.adguard.android.service.protectionstate.c item25 = this.i;
                        a1.a$a item26 = this.h;
                        item24.s(context5, item25, item26, (String) null, flag3, flag2);
                        return;
                    }
                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item27 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    android.content.Context context6 = this.a;
                    com.adguard.android.service.protectionstate.c item28 = this.i;
                    a1.a$a item29 = this.h;
                    item27.s(context6, item28, item29, (String) null, flag3, flag2);
                    return;
                }
                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item30 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                android.content.Context context7 = this.a;
                com.adguard.android.service.protectionstate.c item31 = this.i;
                a1.a$a item32 = this.h;
                item30.s(context7, item31, item32, (String) null, flag3, flag2);
                return;
            }
            String text = item4.f();
            if (text == null) {
                C0.d item33 = this.b;
                boolean flag11 = item33.s();
                com.adguard.android.service.protectionstate.c item34 = this.i;
                com.adguard.android.service.protectionstate.c$h item35 = com.adguard.android.service.protectionstate.c$h.e;
                boolean flag12 = kotlin.jvm.internal.p.a((Object) item34, (Object) item35);
                if (!flag12) {
                    com.adguard.android.service.protectionstate.c$g item36 = com.adguard.android.service.protectionstate.c$g.e;
                    boolean flag13 = kotlin.jvm.internal.p.a((Object) item34, (Object) item36);
                    if (!flag13) {
                        com.adguard.android.service.protectionstate.c$f item37 = com.adguard.android.service.protectionstate.c$f.e;
                        boolean flag14 = kotlin.jvm.internal.p.a((Object) item34, (Object) item37);
                        if (!flag14) {
                            com.adguard.android.service.protectionstate.c$c item38 = com.adguard.android.service.protectionstate.c$c.e;
                            boolean flag15 = kotlin.jvm.internal.p.a((Object) item34, (Object) item38);
                            if (!flag15) {
                                boolean flag16 = item34 instanceof com.adguard.android.service.protectionstate.c$e;
                                if (!flag16) {
                                    com.adguard.android.service.protectionstate.c$d item39 = com.adguard.android.service.protectionstate.c$d.e;
                                    boolean flag17 = kotlin.jvm.internal.p.a((Object) item34, (Object) item39);
                                    if (!flag17) {
                                        com.adguard.android.service.protectionstate.c$i item40 = com.adguard.android.service.protectionstate.c$i.e;
                                        boolean flag18 = kotlin.jvm.internal.p.a((Object) item34, (Object) item40);
                                        if (!flag18) {
                                            return;
                                        }
                                        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item41 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                        android.content.Context context8 = this.a;
                                        com.adguard.android.service.protectionstate.c item42 = this.i;
                                        item41.t(context8, item42);
                                        return;
                                    }
                                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item43 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                    android.content.Context context9 = this.a;
                                    com.adguard.android.service.protectionstate.c item44 = this.i;
                                    a1.a$a item45 = this.h;
                                    item43.s(context9, item44, item45, (String) null, flag11, flag2);
                                    return;
                                }
                                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item46 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                android.content.Context context10 = this.a;
                                com.adguard.android.service.protectionstate.c item47 = this.i;
                                a1.a$a item48 = this.h;
                                item46.s(context10, item47, item48, (String) null, flag11, flag2);
                                return;
                            }
                            com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item49 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                            android.content.Context context11 = this.a;
                            com.adguard.android.service.protectionstate.c item50 = this.i;
                            a1.a$a item51 = this.h;
                            item49.s(context11, item50, item51, (String) null, flag11, flag2);
                            return;
                        }
                        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item52 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                        android.content.Context context12 = this.a;
                        com.adguard.android.service.protectionstate.c item53 = this.i;
                        a1.a$a item54 = this.h;
                        item52.s(context12, item53, item54, (String) null, flag11, flag2);
                        return;
                    }
                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item55 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    android.content.Context context13 = this.a;
                    com.adguard.android.service.protectionstate.c item56 = this.i;
                    a1.a$a item57 = this.h;
                    item55.s(context13, item56, item57, (String) null, flag11, flag2);
                    return;
                }
                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item58 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                android.content.Context context14 = this.a;
                com.adguard.android.service.protectionstate.c item59 = this.i;
                a1.a$a item60 = this.h;
                item58.s(context14, item59, item60, (String) null, flag11, flag2);
                return;
            }
            boolean flag19 = (flag2 ^ true);
            if (!flag19) {
                C0.d item61 = this.b;
                boolean flag20 = item61.s();
                com.adguard.android.service.protectionstate.c item62 = this.i;
                com.adguard.android.service.protectionstate.c$h item63 = com.adguard.android.service.protectionstate.c$h.e;
                boolean flag21 = kotlin.jvm.internal.p.a((Object) item62, (Object) item63);
                if (!flag21) {
                    com.adguard.android.service.protectionstate.c$g item64 = com.adguard.android.service.protectionstate.c$g.e;
                    boolean flag22 = kotlin.jvm.internal.p.a((Object) item62, (Object) item64);
                    if (!flag22) {
                        com.adguard.android.service.protectionstate.c$f item65 = com.adguard.android.service.protectionstate.c$f.e;
                        boolean flag23 = kotlin.jvm.internal.p.a((Object) item62, (Object) item65);
                        if (!flag23) {
                            com.adguard.android.service.protectionstate.c$c item66 = com.adguard.android.service.protectionstate.c$c.e;
                            boolean flag24 = kotlin.jvm.internal.p.a((Object) item62, (Object) item66);
                            if (!flag24) {
                                boolean flag25 = item62 instanceof com.adguard.android.service.protectionstate.c$e;
                                if (!flag25) {
                                    com.adguard.android.service.protectionstate.c$d item67 = com.adguard.android.service.protectionstate.c$d.e;
                                    boolean flag26 = kotlin.jvm.internal.p.a((Object) item62, (Object) item67);
                                    if (!flag26) {
                                        com.adguard.android.service.protectionstate.c$i item68 = com.adguard.android.service.protectionstate.c$i.e;
                                        boolean flag27 = kotlin.jvm.internal.p.a((Object) item62, (Object) item68);
                                        if (!flag27) {
                                            return;
                                        }
                                        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item69 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                        android.content.Context context15 = this.a;
                                        com.adguard.android.service.protectionstate.c item70 = this.i;
                                        item69.t(context15, item70);
                                        return;
                                    }
                                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item71 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                    android.content.Context context16 = this.a;
                                    com.adguard.android.service.protectionstate.c item72 = this.i;
                                    a1.a$a item73 = this.h;
                                    item71.s(context16, item72, item73, (String) null, flag20, flag2);
                                    return;
                                }
                                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item74 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                android.content.Context context17 = this.a;
                                com.adguard.android.service.protectionstate.c item75 = this.i;
                                a1.a$a item76 = this.h;
                                item74.s(context17, item75, item76, (String) null, flag20, flag2);
                                return;
                            }
                            com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item77 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                            android.content.Context context18 = this.a;
                            com.adguard.android.service.protectionstate.c item78 = this.i;
                            a1.a$a item79 = this.h;
                            item77.s(context18, item78, item79, (String) null, flag20, flag2);
                            return;
                        }
                        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item80 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                        android.content.Context context19 = this.a;
                        com.adguard.android.service.protectionstate.c item81 = this.i;
                        a1.a$a item82 = this.h;
                        item80.s(context19, item81, item82, (String) null, flag20, flag2);
                        return;
                    }
                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item83 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    android.content.Context context20 = this.a;
                    com.adguard.android.service.protectionstate.c item84 = this.i;
                    a1.a$a item85 = this.h;
                    item83.s(context20, item84, item85, (String) null, flag20, flag2);
                    return;
                }
                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item86 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                android.content.Context context21 = this.a;
                com.adguard.android.service.protectionstate.c item87 = this.i;
                a1.a$a item88 = this.h;
                item86.s(context21, item87, item88, (String) null, flag20, flag2);
                return;
            }
            C0.d item89 = this.b;
            boolean flag28 = item89.s();
            com.adguard.android.service.protectionstate.c item90 = this.i;
            com.adguard.android.service.protectionstate.c$h item91 = com.adguard.android.service.protectionstate.c$h.e;
            boolean flag29 = kotlin.jvm.internal.p.a((Object) item90, (Object) item91);
            if (!flag29) {
                com.adguard.android.service.protectionstate.c$g item92 = com.adguard.android.service.protectionstate.c$g.e;
                boolean flag30 = kotlin.jvm.internal.p.a((Object) item90, (Object) item92);
                if (!flag30) {
                    com.adguard.android.service.protectionstate.c$f item93 = com.adguard.android.service.protectionstate.c$f.e;
                    boolean flag31 = kotlin.jvm.internal.p.a((Object) item90, (Object) item93);
                    if (!flag31) {
                        com.adguard.android.service.protectionstate.c$c item94 = com.adguard.android.service.protectionstate.c$c.e;
                        boolean flag32 = kotlin.jvm.internal.p.a((Object) item90, (Object) item94);
                        if (!flag32) {
                            boolean flag33 = item90 instanceof com.adguard.android.service.protectionstate.c$e;
                            if (!flag33) {
                                com.adguard.android.service.protectionstate.c$d item95 = com.adguard.android.service.protectionstate.c$d.e;
                                boolean flag34 = kotlin.jvm.internal.p.a((Object) item90, (Object) item95);
                                if (!flag34) {
                                    com.adguard.android.service.protectionstate.c$i item96 = com.adguard.android.service.protectionstate.c$i.e;
                                    boolean flag35 = kotlin.jvm.internal.p.a((Object) item90, (Object) item96);
                                    if (!flag35) {
                                        return;
                                    }
                                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item97 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                    android.content.Context context22 = this.a;
                                    com.adguard.android.service.protectionstate.c item98 = this.i;
                                    item97.t(context22, item98);
                                    return;
                                }
                                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item99 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                                android.content.Context context23 = this.a;
                                com.adguard.android.service.protectionstate.c item100 = this.i;
                                a1.a$a item101 = this.h;
                                item99.s(context23, item100, item101, text, flag28, flag2);
                                return;
                            }
                            com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item102 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                            android.content.Context context24 = this.a;
                            com.adguard.android.service.protectionstate.c item103 = this.i;
                            a1.a$a item104 = this.h;
                            item102.s(context24, item103, item104, text, flag28, flag2);
                            return;
                        }
                        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item105 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                        android.content.Context context25 = this.a;
                        com.adguard.android.service.protectionstate.c item106 = this.i;
                        a1.a$a item107 = this.h;
                        item105.s(context25, item106, item107, text, flag28, flag2);
                        return;
                    }
                    com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item108 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    android.content.Context context26 = this.a;
                    com.adguard.android.service.protectionstate.c item109 = this.i;
                    a1.a$a item110 = this.h;
                    item108.s(context26, item109, item110, text, flag28, flag2);
                    return;
                }
                com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item111 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                android.content.Context context27 = this.a;
                com.adguard.android.service.protectionstate.c item112 = this.i;
                a1.a$a item113 = this.h;
                item111.s(context27, item112, item113, text, flag28, flag2);
                return;
            }
            com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item114 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
            android.content.Context context28 = this.a;
            com.adguard.android.service.protectionstate.c item115 = this.i;
            a1.a$a item116 = this.h;
            item114.s(context28, item115, item116, text, flag28, flag2);
            return;
        }
        F2.n item117 = com.adguard.android.service.protectionstate.b.k;
        item117.info("The application is not configured, so we don\'t need to start the service");
    }

    public final com.adguard.android.service.protectionstate.a l() {
        return this.f;
    }

    public final p2.K m() {
        return this.e;
    }

    public final void n(a1.a$a item) {
        p2.K item2 = this.g;
        com.adguard.android.service.protectionstate.b$i item3 = new com.adguard.android.service.protectionstate.b$i(this, item);
        ((p2.O) item2).a((B6.a) item3);
    }

    public final void o(i0.c$a item) {
        p2.K item2 = this.g;
        com.adguard.android.service.protectionstate.b$j item3 = new com.adguard.android.service.protectionstate.b$j(this);
        ((p2.O) item2).a((B6.a) item3);
    }

    public final void p(i0.c$b item) {
        p2.K item2 = this.g;
        com.adguard.android.service.protectionstate.b$k item3 = new com.adguard.android.service.protectionstate.b$k(this);
        ((p2.O) item2).a((B6.a) item3);
    }

    public final void q(N0.i item) {
        p2.K item2 = this.g;
        com.adguard.android.service.protectionstate.b$l item3 = new com.adguard.android.service.protectionstate.b$l(item, this);
        ((p2.O) item2).a((B6.a) item3);
    }

    public final void r(h3.b item) {
        p2.K item2 = this.g;
        com.adguard.android.service.protectionstate.b$m item3 = new com.adguard.android.service.protectionstate.b$m(item, this);
        ((p2.O) item2).a((B6.a) item3);
    }

    public final com.adguard.android.service.protectionstate.c s(N0.i item) {
        N0.i$d item2 = item.f();
        int[] array = com.adguard.android.service.protectionstate.b$h.a;
        int value = ((Enum) item2).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.android.service.protectionstate.c$h item3 = com.adguard.android.service.protectionstate.c$h.e;
            return item3;
        }
        if (value2 == 2) {
            com.adguard.android.service.protectionstate.c$g item4 = com.adguard.android.service.protectionstate.c$g.e;
            return item4;
        }
        if (value2 == 3) {
            com.adguard.android.service.protectionstate.c$f item5 = com.adguard.android.service.protectionstate.c$f.e;
            return item5;
        }
        if (value2 == 4) {
            com.adguard.android.service.protectionstate.c$i item6 = com.adguard.android.service.protectionstate.c$i.e;
            return item6;
        }
        if (value2 != 5) {
            m6.l item7 = new m6.l();
            throw item7;
        }
        N0.i$c item8 = item.e();
        N0.i$b item9 = item.c();
        N0.i$b item10 = N0.i$b.VpnServiceRevoked;
        if (item9 != item10) {
            boolean flag = item8 instanceof N0.i$c$e;
            if (!flag) {
                com.adguard.android.service.protectionstate.c$c item11 = com.adguard.android.service.protectionstate.c$c.e;
                return item11;
            }
            N0.i$c$e item12 = (N0.i$c$e) item8;
            com.adguard.android.management.protection.PauseDuration pauseDuration = item12.a();
            com.adguard.android.service.protectionstate.c$e item13 = new com.adguard.android.service.protectionstate.c$e(pauseDuration);
            return item13;
        }
        com.adguard.android.service.protectionstate.c$d item14 = com.adguard.android.service.protectionstate.c$d.e;
        return item14;
    }
}
