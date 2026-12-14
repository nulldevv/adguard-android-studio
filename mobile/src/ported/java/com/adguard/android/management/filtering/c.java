package com.adguard.android.management.filtering;

/** InitialSafeBrowsingUpdateAssistantImpl.kt */
public final class c implements D.i {
    public static final com.adguard.android.management.filtering.c$b g;
    public static final C3.n h;
    public final k1.d a;
    public final m3.e b;
    public final a1.a c;
    public final boolean d;
    public final m3.L e;
    public final java.util.ArrayList f;

    static {
        com.adguard.android.management.filtering.c$b item = new com.adguard.android.management.filtering.c$b((kotlin.jvm.internal.h) null);
        g = item;
        C3.q item2 = C3.q.a;
        Class type = D.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        h = item3;
    }

    public c(k1.d updateManager, m3.e bus, a1.a settingsManager, m3.N threading, boolean flag) {
        kotlin.jvm.internal.p.g((Object) updateManager, "updateManager");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = updateManager;
        this.b = bus;
        this.c = settingsManager;
        this.d = flag;
        m3.L item = threading.b("initial-sb-update");
        this.e = item;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f = arrayList;
        com.adguard.android.management.filtering.c$a item2 = new com.adguard.android.management.filtering.c$a((Object) this);
        Class type = F3.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        p3.a item3 = bus.b((Object) kClass, false, true, true, (kotlin.jvm.functions.Function1) item2);
        arrayList.add((Object) item3);
        C3.n item4 = com.adguard.android.management.filtering.c.h;
        item4.info("InitialSafeBrowsingUpdateAssistant is initialized");
    }

    public c(k1.d item, m3.e item2, a1.a item3, m3.N item4, boolean flag, int value, kotlin.jvm.internal.h item5) {
        this(item, item2, item3, item4, ((value & 16) != 0 ? false : flag));
    }

    public static final m3.e a(com.adguard.android.management.filtering.c item) {
        return item.b;
    }

    public static final C3.n b() {
        return com.adguard.android.management.filtering.c.h;
    }

    public static final a1.a c(com.adguard.android.management.filtering.c item) {
        return item.c;
    }

    public static final java.util.ArrayList d(com.adguard.android.management.filtering.c item) {
        return item.f;
    }

    public static final k1.d e(com.adguard.android.management.filtering.c item) {
        return item.a;
    }

    public static final void f(com.adguard.android.management.filtering.c item, M3.d item2, java.util.concurrent.CountDownLatch countDownLatch) {
        item.h(item2, countDownLatch);
    }

    public static final void g(com.adguard.android.management.filtering.c item, F3.g item2) {
        item.i(item2);
    }

    public final void h(M3.d item, java.util.concurrent.CountDownLatch countDownLatch) {
        boolean flag = item instanceof com.adguard.android.management.filtering.a$f;
        if (!flag) {
            if (0 != 0) {
                com.adguard.android.management.filtering.a$f$b item2 = com.adguard.android.management.filtering.a$f$b.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) null, (Object) item2);
                if (!flag2) {
                    boolean flag3 = null instanceof com.adguard.android.management.filtering.a$f$a;
                    if (!flag3) {
                        return;
                    }
                    C3.n item3 = com.adguard.android.management.filtering.c.h;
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
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
                    boolean flag5 = (flag4 ^ true);
                    if (flag5) {
                        m3.e item8 = this.b;
                        java.util.ArrayList arrayList = this.f;
                        m3.e$a.c(item8, (java.util.List) arrayList, false, 2, (Object) null);
                        countDownLatch.countDown();
                        return;
                    }
                    boolean flag6 = this.d;
                    if (flag6) {
                        countDownLatch.countDown();
                        return;
                    }
                    m3.e item9 = this.b;
                    java.util.ArrayList arrayList2 = this.f;
                    m3.e$a.c(item9, (java.util.List) arrayList2, false, 2, (Object) null);
                    countDownLatch.countDown();
                    return;
                }
                C3.n item10 = com.adguard.android.management.filtering.c.h;
                item10.debug("SafeBrowsing BD update is in progress");
                return;
            }
            C3.n item11 = com.adguard.android.management.filtering.c.h;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("An unexpected state \'");
            stringBuilder2.append((Object) item);
            stringBuilder2.append("\' was received");
            String text2 = stringBuilder2.toString();
            item11.debug(text2);
            countDownLatch.countDown();
            m3.e item12 = this.b;
            java.util.ArrayList arrayList3 = this.f;
            m3.e$a.c(item12, (java.util.List) arrayList3, false, 2, (Object) null);
            return;
        }
        com.adguard.android.management.filtering.a$f item13 = (com.adguard.android.management.filtering.a$f) item;
        if (item13 != null) {
            com.adguard.android.management.filtering.a$f$b item14 = com.adguard.android.management.filtering.a$f$b.a;
            boolean flag7 = kotlin.jvm.internal.p.b((Object) item13, (Object) item14);
            if (!flag7) {
                boolean flag8 = item13 instanceof com.adguard.android.management.filtering.a$f$a;
                if (!flag8) {
                    return;
                }
                C3.n item15 = com.adguard.android.management.filtering.c.h;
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
                boolean flag9 = kotlin.jvm.internal.p.b((Object) item18, (Object) item19);
                boolean flag10 = (flag9 ^ true);
                if (flag10) {
                    m3.e item20 = this.b;
                    java.util.ArrayList arrayList4 = this.f;
                    m3.e$a.c(item20, (java.util.List) arrayList4, false, 2, (Object) null);
                    countDownLatch.countDown();
                    return;
                }
                boolean flag11 = this.d;
                if (flag11) {
                    countDownLatch.countDown();
                    return;
                }
                m3.e item21 = this.b;
                java.util.ArrayList arrayList5 = this.f;
                m3.e$a.c(item21, (java.util.List) arrayList5, false, 2, (Object) null);
                countDownLatch.countDown();
                return;
            }
            C3.n item22 = com.adguard.android.management.filtering.c.h;
            item22.debug("SafeBrowsing BD update is in progress");
            return;
        }
        C3.n item23 = com.adguard.android.management.filtering.c.h;
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("An unexpected state \'");
        stringBuilder4.append((Object) item);
        stringBuilder4.append("\' was received");
        String text4 = stringBuilder4.toString();
        item23.debug(text4);
        countDownLatch.countDown();
        m3.e item24 = this.b;
        java.util.ArrayList arrayList6 = this.f;
        m3.e$a.c(item24, (java.util.List) arrayList6, false, 2, (Object) null);
    }

    public final void i(F3.g item) {
        m3.L item2 = this.e;
        com.adguard.android.management.filtering.c$c item3 = new com.adguard.android.management.filtering.c$c(item, this);
        ((m3.P) item2).d((t7.a) item3);
    }
}
