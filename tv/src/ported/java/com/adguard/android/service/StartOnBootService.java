package com.adguard.android.service;

/** StartOnBootService.kt */
public final class StartOnBootService extends android.app.Service {
    public static final com.adguard.android.service.StartOnBootService$a m;
    public final m6.g e;
    public final m6.g i;
    public final m6.g j;
    public final m6.g k;
    public boolean l;

    static {
        com.adguard.android.service.StartOnBootService$a item = new com.adguard.android.service.StartOnBootService$a((kotlin.jvm.internal.h) null);
        m = item;
    }

    public StartOnBootService() {
        super();
        y2.d item = y2.d.a;
        com.adguard.android.service.StartOnBootService$g item2 = new com.adguard.android.service.StartOnBootService$g((String) null);
        m6.g item3 = m6.h.a((B6.a) item2);
        this.e = item3;
        com.adguard.android.service.StartOnBootService$h item4 = new com.adguard.android.service.StartOnBootService$h((String) null);
        m6.g item5 = m6.h.a((B6.a) item4);
        this.i = item5;
        com.adguard.android.service.StartOnBootService$i item6 = new com.adguard.android.service.StartOnBootService$i((String) null);
        m6.g item7 = m6.h.a((B6.a) item6);
        this.j = item7;
        com.adguard.android.service.StartOnBootService$f item8 = new com.adguard.android.service.StartOnBootService$f(this);
        m6.g item9 = m6.h.a((B6.a) item8);
        this.k = item9;
    }

    public static final p2.e a(com.adguard.android.service.StartOnBootService startOnBootService) {
        return startOnBootService.g();
    }

    public static final B0.c b(com.adguard.android.service.StartOnBootService startOnBootService) {
        return startOnBootService.h();
    }

    public static final boolean c(com.adguard.android.service.StartOnBootService startOnBootService) {
        return startOnBootService.l;
    }

    public static final p2.M d(com.adguard.android.service.StartOnBootService startOnBootService) {
        return startOnBootService.j();
    }

    public static final kotlin.jvm.functions.Function2 e(com.adguard.android.service.StartOnBootService startOnBootService) {
        return startOnBootService.k();
    }

    public static final void f(com.adguard.android.service.StartOnBootService startOnBootService, boolean flag) {
        startOnBootService.l = flag;
    }

    public final p2.e g() {
        m6.g item = this.i;
        Object object = item.getValue();
        return (p2.e) object;
    }

    public final B0.c h() {
        m6.g item = this.e;
        Object object = item.getValue();
        return (B0.c) object;
    }

    public final p2.K i() {
        m6.g item = this.k;
        Object object = item.getValue();
        return (p2.K) object;
    }

    public final p2.M j() {
        m6.g item = this.j;
        Object object = item.getValue();
        return (p2.M) object;
    }

    public final kotlin.jvm.functions.Function2 k() {
        com.adguard.android.service.StartOnBootService$c item = com.adguard.android.service.StartOnBootService$c.e;
        return item;
    }

    public final void l() {
        p2.K item = this.i();
        com.adguard.android.service.StartOnBootService$d item2 = new com.adguard.android.service.StartOnBootService$d(this);
        ((p2.O) item).a((B6.a) item2);
    }

    public final void m() {
        p2.K item = this.i();
        com.adguard.android.service.StartOnBootService$e item2 = new com.adguard.android.service.StartOnBootService$e(this);
        ((p2.O) item).a((B6.a) item2);
    }

    public android.os.IBinder onBind(android.content.Intent intent) {
        return null;
    }

    public int onStartCommand(android.content.Intent intent, int value, int value2) {
        Z2.f item = Z2.f.a;
        Z2.e item2 = V1.a.a((android.content.Context) this);
        item.g(item2);
        com.adguard.android.service.StartOnBootService$a item3 = com.adguard.android.service.StartOnBootService.m;
        F2.a item4 = com.adguard.android.service.StartOnBootService$a.n(item3);
        if (intent == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("StartOnBootService got an action ");
            stringBuilder.append((String) null);
            String text = stringBuilder.toString();
            item4.info(text);
            if (intent == null) {
                String text2 = com.adguard.android.service.StartOnBootService$a.l(item3);
                boolean flag = kotlin.jvm.internal.p.a((Object) null, (Object) text2);
                if (!flag) {
                    String text3 = com.adguard.android.service.StartOnBootService$a.m(item3);
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) null, (Object) text3);
                    if (!flag2) {
                        F2.a item5 = com.adguard.android.service.StartOnBootService$a.n(item3);
                        if (intent == null) {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Received intent ");
                            stringBuilder2.append((Object) intent);
                            stringBuilder2.append(" with unknown action: ");
                            stringBuilder2.append((String) null);
                            String text4 = stringBuilder2.toString();
                            item5.info(text4);
                            this.m();
                            return 2;
                        }
                        String text5 = intent.getAction();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Received intent ");
                        stringBuilder3.append((Object) intent);
                        stringBuilder3.append(" with unknown action: ");
                        stringBuilder3.append(text5);
                        String text6 = stringBuilder3.toString();
                        item5.info(text6);
                        this.m();
                        return 2;
                    }
                    this.m();
                    return 2;
                }
                this.l();
                return 2;
            }
            String text7 = intent.getAction();
            String text8 = com.adguard.android.service.StartOnBootService$a.l(item3);
            boolean flag3 = kotlin.jvm.internal.p.a((Object) text7, (Object) text8);
            if (!flag3) {
                String text9 = com.adguard.android.service.StartOnBootService$a.m(item3);
                boolean flag4 = kotlin.jvm.internal.p.a((Object) text7, (Object) text9);
                if (!flag4) {
                    F2.a item6 = com.adguard.android.service.StartOnBootService$a.n(item3);
                    if (intent == null) {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("Received intent ");
                        stringBuilder4.append((Object) intent);
                        stringBuilder4.append(" with unknown action: ");
                        stringBuilder4.append((String) null);
                        String text10 = stringBuilder4.toString();
                        item6.info(text10);
                        this.m();
                        return 2;
                    }
                    String text11 = intent.getAction();
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("Received intent ");
                    stringBuilder5.append((Object) intent);
                    stringBuilder5.append(" with unknown action: ");
                    stringBuilder5.append(text11);
                    String text12 = stringBuilder5.toString();
                    item6.info(text12);
                    this.m();
                    return 2;
                }
                this.m();
                return 2;
            }
            this.l();
            return 2;
        }
        String text13 = intent.getAction();
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("StartOnBootService got an action ");
        stringBuilder6.append(text13);
        String text14 = stringBuilder6.toString();
        item4.info(text14);
        if (intent == null) {
            String text15 = com.adguard.android.service.StartOnBootService$a.l(item3);
            boolean flag5 = kotlin.jvm.internal.p.a((Object) null, (Object) text15);
            if (!flag5) {
                String text16 = com.adguard.android.service.StartOnBootService$a.m(item3);
                boolean flag6 = kotlin.jvm.internal.p.a((Object) null, (Object) text16);
                if (!flag6) {
                    F2.a item7 = com.adguard.android.service.StartOnBootService$a.n(item3);
                    if (intent == null) {
                        StringBuilder stringBuilder7 = new StringBuilder();
                        stringBuilder7.append("Received intent ");
                        stringBuilder7.append((Object) intent);
                        stringBuilder7.append(" with unknown action: ");
                        stringBuilder7.append((String) null);
                        String text17 = stringBuilder7.toString();
                        item7.info(text17);
                        this.m();
                        return 2;
                    }
                    String text18 = intent.getAction();
                    StringBuilder stringBuilder8 = new StringBuilder();
                    stringBuilder8.append("Received intent ");
                    stringBuilder8.append((Object) intent);
                    stringBuilder8.append(" with unknown action: ");
                    stringBuilder8.append(text18);
                    String text19 = stringBuilder8.toString();
                    item7.info(text19);
                    this.m();
                    return 2;
                }
                this.m();
                return 2;
            }
            this.l();
            return 2;
        }
        String text20 = intent.getAction();
        String text21 = com.adguard.android.service.StartOnBootService$a.l(item3);
        boolean flag7 = kotlin.jvm.internal.p.a((Object) text20, (Object) text21);
        if (!flag7) {
            String text22 = com.adguard.android.service.StartOnBootService$a.m(item3);
            boolean flag8 = kotlin.jvm.internal.p.a((Object) text20, (Object) text22);
            if (!flag8) {
                F2.a item8 = com.adguard.android.service.StartOnBootService$a.n(item3);
                if (intent == null) {
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append("Received intent ");
                    stringBuilder9.append((Object) intent);
                    stringBuilder9.append(" with unknown action: ");
                    stringBuilder9.append((String) null);
                    String text23 = stringBuilder9.toString();
                    item8.info(text23);
                    this.m();
                    return 2;
                }
                String text24 = intent.getAction();
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append("Received intent ");
                stringBuilder10.append((Object) intent);
                stringBuilder10.append(" with unknown action: ");
                stringBuilder10.append(text24);
                String text25 = stringBuilder10.toString();
                item8.info(text25);
                this.m();
                return 2;
            }
            this.m();
            return 2;
        }
        this.l();
        return 2;
    }
}
