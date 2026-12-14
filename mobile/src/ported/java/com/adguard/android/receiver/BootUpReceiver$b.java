package com.adguard.android.receiver;

/** BootUpReceiver.kt */
public final class BootUpReceiver$b extends kotlin.jvm.internal.r implements t7.a {
    public final android.content.Intent e;
    public final android.content.Context i;
    public final com.adguard.android.receiver.BootUpReceiver j;

    public BootUpReceiver$b(android.content.Intent intent, android.content.Context context, com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        super(0);
        this.e = intent;
        this.i = context;
        this.j = bootUpReceiver;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = com.adguard.android.receiver.BootUpReceiver.b();
        android.content.Intent intent = this.e;
        String text = intent.getAction();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Receiver got an action ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        item.info(text2);
        android.content.Intent intent2 = this.e;
        String text3 = intent2.getAction();
        boolean flag = kotlin.jvm.internal.p.b((Object) "android.intent.action.BOOT_COMPLETED", (Object) text3);
        if (flag) {
            W3.f item2 = W3.f.a;
            android.content.Context context = this.i;
            W3.e item3 = G2.c.a(context);
            m3.s item4 = item2.g(item3);
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver = this.j;
            android.content.Context context2 = this.i;
            m3.e item5 = com.adguard.android.receiver.BootUpReceiver.a(bootUpReceiver);
            boolean flag2 = com.adguard.android.receiver.BootUpReceiver.f(bootUpReceiver, context2, item5);
            if (flag2) {
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver2 = this.j;
                Y0.c item6 = com.adguard.android.receiver.BootUpReceiver.d(bootUpReceiver2);
                boolean flag3 = item6.d0();
                if (flag3) {
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver3 = this.j;
                    a1.a item7 = com.adguard.android.receiver.BootUpReceiver.e(bootUpReceiver3);
                    boolean flag4 = item7.e3();
                    if (flag4) {
                        if (item4 == null) {
                            C3.n item8 = com.adguard.android.receiver.BootUpReceiver.b();
                            item8.info("Start Core manager on boot");
                            com.adguard.android.receiver.BootUpReceiver bootUpReceiver4 = this.j;
                            android.content.Context context3 = this.i;
                            com.adguard.android.receiver.BootUpReceiver$b$d item9 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver4);
                            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver4, context3, (t7.a) item9);
                            return;
                        }
                        item4.c();
                        C3.n item10 = com.adguard.android.receiver.BootUpReceiver.b();
                        item10.info("Start Core manager on boot");
                        com.adguard.android.receiver.BootUpReceiver bootUpReceiver5 = this.j;
                        android.content.Context context4 = this.i;
                        com.adguard.android.receiver.BootUpReceiver$b$d item11 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver5);
                        com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver5, context4, (t7.a) item11);
                        return;
                    }
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver6 = this.j;
                    android.content.Context context5 = this.i;
                    com.adguard.android.receiver.BootUpReceiver$b$c item12 = com.adguard.android.receiver.BootUpReceiver$b$c.e;
                    com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver6, context5, (t7.a) item12);
                    return;
                }
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver7 = this.j;
                android.content.Context context6 = this.i;
                com.adguard.android.receiver.BootUpReceiver$b$b item13 = com.adguard.android.receiver.BootUpReceiver$b$b.e;
                com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver7, context6, (t7.a) item13);
                return;
            }
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver8 = this.j;
            android.content.Context context7 = this.i;
            com.adguard.android.receiver.BootUpReceiver$b$a item14 = com.adguard.android.receiver.BootUpReceiver$b$a.e;
            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver8, context7, (t7.a) item14);
            return;
        }
        android.content.Intent intent3 = this.e;
        String text4 = intent3.getAction();
        boolean flag5 = kotlin.jvm.internal.p.b((Object) "android.intent.action.QUICKBOOT_POWERON", (Object) text4);
        if (flag5) {
            W3.f item15 = W3.f.a;
            android.content.Context context8 = this.i;
            W3.e item16 = G2.c.a(context8);
            m3.s item17 = item15.g(item16);
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver9 = this.j;
            android.content.Context context9 = this.i;
            m3.e item18 = com.adguard.android.receiver.BootUpReceiver.a(bootUpReceiver9);
            boolean flag6 = com.adguard.android.receiver.BootUpReceiver.f(bootUpReceiver9, context9, item18);
            if (flag6) {
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver10 = this.j;
                Y0.c item19 = com.adguard.android.receiver.BootUpReceiver.d(bootUpReceiver10);
                boolean flag7 = item19.d0();
                if (flag7) {
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver11 = this.j;
                    a1.a item20 = com.adguard.android.receiver.BootUpReceiver.e(bootUpReceiver11);
                    boolean flag8 = item20.e3();
                    if (flag8) {
                        if (item17 == null) {
                            C3.n item21 = com.adguard.android.receiver.BootUpReceiver.b();
                            item21.info("Start Core manager on boot");
                            com.adguard.android.receiver.BootUpReceiver bootUpReceiver12 = this.j;
                            android.content.Context context10 = this.i;
                            com.adguard.android.receiver.BootUpReceiver$b$d item22 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver12);
                            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver12, context10, (t7.a) item22);
                            return;
                        }
                        item17.c();
                        C3.n item23 = com.adguard.android.receiver.BootUpReceiver.b();
                        item23.info("Start Core manager on boot");
                        com.adguard.android.receiver.BootUpReceiver bootUpReceiver13 = this.j;
                        android.content.Context context11 = this.i;
                        com.adguard.android.receiver.BootUpReceiver$b$d item24 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver13);
                        com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver13, context11, (t7.a) item24);
                        return;
                    }
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver14 = this.j;
                    android.content.Context context12 = this.i;
                    com.adguard.android.receiver.BootUpReceiver$b$c item25 = com.adguard.android.receiver.BootUpReceiver$b$c.e;
                    com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver14, context12, (t7.a) item25);
                    return;
                }
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver15 = this.j;
                android.content.Context context13 = this.i;
                com.adguard.android.receiver.BootUpReceiver$b$b item26 = com.adguard.android.receiver.BootUpReceiver$b$b.e;
                com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver15, context13, (t7.a) item26);
                return;
            }
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver16 = this.j;
            android.content.Context context14 = this.i;
            com.adguard.android.receiver.BootUpReceiver$b$a item27 = com.adguard.android.receiver.BootUpReceiver$b$a.e;
            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver16, context14, (t7.a) item27);
            return;
        }
        android.content.Intent intent4 = this.e;
        String text5 = intent4.getAction();
        boolean flag9 = kotlin.jvm.internal.p.b((Object) "com.htc.intent.action.QUICKBOOT_POWERON", (Object) text5);
        if (flag9) {
            W3.f item28 = W3.f.a;
            android.content.Context context15 = this.i;
            W3.e item29 = G2.c.a(context15);
            m3.s item30 = item28.g(item29);
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver17 = this.j;
            android.content.Context context16 = this.i;
            m3.e item31 = com.adguard.android.receiver.BootUpReceiver.a(bootUpReceiver17);
            boolean flag10 = com.adguard.android.receiver.BootUpReceiver.f(bootUpReceiver17, context16, item31);
            if (flag10) {
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver18 = this.j;
                Y0.c item32 = com.adguard.android.receiver.BootUpReceiver.d(bootUpReceiver18);
                boolean flag11 = item32.d0();
                if (flag11) {
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver19 = this.j;
                    a1.a item33 = com.adguard.android.receiver.BootUpReceiver.e(bootUpReceiver19);
                    boolean flag12 = item33.e3();
                    if (flag12) {
                        if (item30 == null) {
                            C3.n item34 = com.adguard.android.receiver.BootUpReceiver.b();
                            item34.info("Start Core manager on boot");
                            com.adguard.android.receiver.BootUpReceiver bootUpReceiver20 = this.j;
                            android.content.Context context17 = this.i;
                            com.adguard.android.receiver.BootUpReceiver$b$d item35 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver20);
                            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver20, context17, (t7.a) item35);
                            return;
                        }
                        item30.c();
                        C3.n item36 = com.adguard.android.receiver.BootUpReceiver.b();
                        item36.info("Start Core manager on boot");
                        com.adguard.android.receiver.BootUpReceiver bootUpReceiver21 = this.j;
                        android.content.Context context18 = this.i;
                        com.adguard.android.receiver.BootUpReceiver$b$d item37 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver21);
                        com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver21, context18, (t7.a) item37);
                        return;
                    }
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver22 = this.j;
                    android.content.Context context19 = this.i;
                    com.adguard.android.receiver.BootUpReceiver$b$c item38 = com.adguard.android.receiver.BootUpReceiver$b$c.e;
                    com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver22, context19, (t7.a) item38);
                    return;
                }
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver23 = this.j;
                android.content.Context context20 = this.i;
                com.adguard.android.receiver.BootUpReceiver$b$b item39 = com.adguard.android.receiver.BootUpReceiver$b$b.e;
                com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver23, context20, (t7.a) item39);
                return;
            }
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver24 = this.j;
            android.content.Context context21 = this.i;
            com.adguard.android.receiver.BootUpReceiver$b$a item40 = com.adguard.android.receiver.BootUpReceiver$b$a.e;
            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver24, context21, (t7.a) item40);
            return;
        }
        android.content.Intent intent5 = this.e;
        String text6 = intent5.getAction();
        boolean flag13 = kotlin.jvm.internal.p.b((Object) "android.intent.action.MY_PACKAGE_REPLACED", (Object) text6);
        if (flag13) {
            W3.f item41 = W3.f.a;
            android.content.Context context22 = this.i;
            W3.e item42 = G2.c.a(context22);
            m3.s item43 = item41.g(item42);
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver25 = this.j;
            android.content.Context context23 = this.i;
            m3.e item44 = com.adguard.android.receiver.BootUpReceiver.a(bootUpReceiver25);
            boolean flag14 = com.adguard.android.receiver.BootUpReceiver.f(bootUpReceiver25, context23, item44);
            if (flag14) {
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver26 = this.j;
                Y0.c item45 = com.adguard.android.receiver.BootUpReceiver.d(bootUpReceiver26);
                boolean flag15 = item45.d0();
                if (flag15) {
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver27 = this.j;
                    a1.a item46 = com.adguard.android.receiver.BootUpReceiver.e(bootUpReceiver27);
                    boolean flag16 = item46.e3();
                    if (flag16) {
                        if (item43 == null) {
                            C3.n item47 = com.adguard.android.receiver.BootUpReceiver.b();
                            item47.info("Start Core manager on boot");
                            com.adguard.android.receiver.BootUpReceiver bootUpReceiver28 = this.j;
                            android.content.Context context24 = this.i;
                            com.adguard.android.receiver.BootUpReceiver$b$d item48 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver28);
                            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver28, context24, (t7.a) item48);
                            return;
                        }
                        item43.c();
                        C3.n item49 = com.adguard.android.receiver.BootUpReceiver.b();
                        item49.info("Start Core manager on boot");
                        com.adguard.android.receiver.BootUpReceiver bootUpReceiver29 = this.j;
                        android.content.Context context25 = this.i;
                        com.adguard.android.receiver.BootUpReceiver$b$d item50 = new com.adguard.android.receiver.BootUpReceiver$b$d(bootUpReceiver29);
                        com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver29, context25, (t7.a) item50);
                        return;
                    }
                    com.adguard.android.receiver.BootUpReceiver bootUpReceiver30 = this.j;
                    android.content.Context context26 = this.i;
                    com.adguard.android.receiver.BootUpReceiver$b$c item51 = com.adguard.android.receiver.BootUpReceiver$b$c.e;
                    com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver30, context26, (t7.a) item51);
                    return;
                }
                com.adguard.android.receiver.BootUpReceiver bootUpReceiver31 = this.j;
                android.content.Context context27 = this.i;
                com.adguard.android.receiver.BootUpReceiver$b$b item52 = com.adguard.android.receiver.BootUpReceiver$b$b.e;
                com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver31, context27, (t7.a) item52);
                return;
            }
            com.adguard.android.receiver.BootUpReceiver bootUpReceiver32 = this.j;
            android.content.Context context28 = this.i;
            com.adguard.android.receiver.BootUpReceiver$b$a item53 = com.adguard.android.receiver.BootUpReceiver$b$a.e;
            com.adguard.android.receiver.BootUpReceiver.g(bootUpReceiver32, context28, (t7.a) item53);
            return;
        }
    }
}
