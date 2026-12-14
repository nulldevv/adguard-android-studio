package com.adguard.android.management.filtering;

/** InitialSafeBrowsingUpdateAssistantImpl.kt */
public final class c implements B.d {
    public static final com.adguard.android.management.filtering.c$b g;
    public static final F2.n h;
    public final e1.d a;
    public final p2.e b;
    public final U0.a c;
    public final boolean d;
    public final p2.K e;
    public final java.util.ArrayList f;

    static {
        com.adguard.android.management.filtering.c$b item = new com.adguard.android.management.filtering.c$b((kotlin.jvm.internal.h) null);
        g = item;
        F2.q item2 = F2.q.a;
        Class type = B.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        h = item3;
    }

    public c(e1.d updateManager, p2.e bus, U0.a settingsManager, p2.M threading, boolean flag) {
        kotlin.jvm.internal.p.f((Object) updateManager, "updateManager");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = updateManager;
        this.b = bus;
        this.c = settingsManager;
        this.d = flag;
        p2.K item = threading.b("initial-sb-update");
        this.e = item;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f = arrayList;
        com.adguard.android.management.filtering.c$a item2 = new com.adguard.android.management.filtering.c$a((Object) this);
        Class type = I2.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        s2.a item3 = bus.c((Object) kClass, false, true, true, (kotlin.jvm.functions.Function1) item2);
        arrayList.add((Object) item3);
        F2.n item4 = com.adguard.android.management.filtering.c.h;
        item4.info("InitialSafeBrowsingUpdateAssistant is initialized");
    }

    public c(e1.d item, p2.e item2, U0.a item3, p2.M item4, boolean flag, int value, kotlin.jvm.internal.h item5) {
        this(item, item2, item3, item4, ((value & 16) != 0 ? false : flag));
    }

    public static final p2.e a(com.adguard.android.management.filtering.c item) {
        return item.b;
    }

    public static final F2.n b() {
        return com.adguard.android.management.filtering.c.h;
    }

    public static final U0.a c(com.adguard.android.management.filtering.c item) {
        return item.c;
    }

    public static final java.util.ArrayList d(com.adguard.android.management.filtering.c item) {
        return item.f;
    }

    public static final e1.d e(com.adguard.android.management.filtering.c item) {
        return item.a;
    }

    public static final void f(com.adguard.android.management.filtering.c item, P2.d item2, java.util.concurrent.CountDownLatch countDownLatch) {
        item.h(item2, countDownLatch);
    }

    public static final void g(com.adguard.android.management.filtering.c item, I2.g item2) {
        item.i(item2);
    }

    public final void h(P2.d item, java.util.concurrent.CountDownLatch countDownLatch) {
        boolean flag = item instanceof com.adguard.android.management.filtering.a$f;
        if (!flag) {
            if (0 != 0) {
                com.adguard.android.management.filtering.a$f$b item2 = com.adguard.android.management.filtering.a$f$b.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) null, (Object) item2);
                if (!flag2) {
                    boolean flag3 = null instanceof com.adguard.android.management.filtering.a$f$a;
                    if (!flag3) {
                        return;
                    }
                    F2.n item3 = com.adguard.android.management.filtering.c.h;
                    com.adguard.android.management.filtering.a$f$a item4 = (com.adguard.android.management.filtering.a$f$a) null;
                    com.adguard.android.management.filtering.a$e item5 = item4.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("SafeBrowsing BD update finished with state: \'");
                    stringBuilder.append((Object) item5);
                    stringBuilder.append("\'");
                    String text = stringBuilder.toString();
                    item3.debug(text);
                    com.adguard.android.management.filtering.a$e item6 = item4.a();
                    com.adguard.android.management.filtering.a$e$a item7 = com.adguard.android.management.filtering.a$e$a.a;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                    boolean flag5 = (flag4 ^ true);
                    if (flag5) {
                        p2.e item8 = this.b;
                        java.util.ArrayList arrayList = this.f;
                        p2.e$a.b(item8, (java.util.List) arrayList, false, 2, (Object) null);
                        countDownLatch.countDown();
                        return;
                    }
                    boolean flag6 = this.d;
                    if (flag6) {
                        countDownLatch.countDown();
                        return;
                    }
                    p2.e item9 = this.b;
                    java.util.ArrayList arrayList2 = this.f;
                    p2.e$a.b(item9, (java.util.List) arrayList2, false, 2, (Object) null);
                    countDownLatch.countDown();
                    return;
                }
                F2.n item10 = com.adguard.android.management.filtering.c.h;
                item10.debug("SafeBrowsing BD update is in progress");
                return;
            }
            F2.n item11 = com.adguard.android.management.filtering.c.h;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("An unexpected state \'");
            stringBuilder2.append((Object) item);
            stringBuilder2.append("\' was received");
            String text2 = stringBuilder2.toString();
            item11.debug(text2);
            countDownLatch.countDown();
            p2.e item12 = this.b;
            java.util.ArrayList arrayList3 = this.f;
            p2.e$a.b(item12, (java.util.List) arrayList3, false, 2, (Object) null);
            return;
        }
        com.adguard.android.management.filtering.a$f item13 = (com.adguard.android.management.filtering.a$f) item;
        if (item13 != null) {
            com.adguard.android.management.filtering.a$f$b item14 = com.adguard.android.management.filtering.a$f$b.a;
            boolean flag7 = kotlin.jvm.internal.p.a((Object) item13, (Object) item14);
            if (!flag7) {
                boolean flag8 = item13 instanceof com.adguard.android.management.filtering.a$f$a;
                if (!flag8) {
                    return;
                }
                F2.n item15 = com.adguard.android.management.filtering.c.h;
                com.adguard.android.management.filtering.a$f$a item16 = (com.adguard.android.management.filtering.a$f$a) item13;
                com.adguard.android.management.filtering.a$e item17 = item16.a();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("SafeBrowsing BD update finished with state: \'");
                stringBuilder3.append((Object) item17);
                stringBuilder3.append("\'");
                String text3 = stringBuilder3.toString();
                item15.debug(text3);
                com.adguard.android.management.filtering.a$e item18 = item16.a();
                com.adguard.android.management.filtering.a$e$a item19 = com.adguard.android.management.filtering.a$e$a.a;
                boolean flag9 = kotlin.jvm.internal.p.a((Object) item18, (Object) item19);
                boolean flag10 = (flag9 ^ true);
                if (flag10) {
                    p2.e item20 = this.b;
                    java.util.ArrayList arrayList4 = this.f;
                    p2.e$a.b(item20, (java.util.List) arrayList4, false, 2, (Object) null);
                    countDownLatch.countDown();
                    return;
                }
                boolean flag11 = this.d;
                if (flag11) {
                    countDownLatch.countDown();
                    return;
                }
                p2.e item21 = this.b;
                java.util.ArrayList arrayList5 = this.f;
                p2.e$a.b(item21, (java.util.List) arrayList5, false, 2, (Object) null);
                countDownLatch.countDown();
                return;
            }
            F2.n item22 = com.adguard.android.management.filtering.c.h;
            item22.debug("SafeBrowsing BD update is in progress");
            return;
        }
        F2.n item23 = com.adguard.android.management.filtering.c.h;
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("An unexpected state \'");
        stringBuilder4.append((Object) item);
        stringBuilder4.append("\' was received");
        String text4 = stringBuilder4.toString();
        item23.debug(text4);
        countDownLatch.countDown();
        p2.e item24 = this.b;
        java.util.ArrayList arrayList6 = this.f;
        p2.e$a.b(item24, (java.util.List) arrayList6, false, 2, (Object) null);
    }

    public final void i(I2.g item) {
        p2.K item2 = this.e;
        com.adguard.android.management.filtering.c$c item3 = new com.adguard.android.management.filtering.c$c(item, this);
        ((p2.O) item2).a((B6.a) item3);
    }
}
