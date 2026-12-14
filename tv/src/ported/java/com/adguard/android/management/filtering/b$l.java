package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
public final class b$l extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.b e;

    public b$l(com.adguard.android.management.filtering.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        m6.n item = this.invokeTyped();
        return item;
    }

    public final m6.n invokeTyped() {
        com.adguard.android.management.filtering.b item = this.e;
        T2.a item2 = com.adguard.android.management.filtering.b.b2(item);
        d2.e item3 = new d2.e(item2);
        com.adguard.android.management.filtering.b item4 = this.e;
        com.adguard.corelibs.CoreLibs.UpdateResult updateResult = com.adguard.corelibs.CoreLibs.performSafeBrowsingUpdate((com.adguard.corelibs.HttpRequestHelper) item3);
        Exception exception = item3.b();
        com.adguard.android.management.filtering.a$e item5 = com.adguard.android.management.filtering.b.h2(item4, updateResult, exception);
        com.adguard.android.management.filtering.b item6 = this.e;
        com.adguard.android.management.filtering.b$d item7 = com.adguard.android.management.filtering.b.X1();
        F2.n item8 = item7.a();
        String text = com.adguard.android.management.filtering.b.d2(item6, item5);
        item8.debug(text);
        boolean flag = item5 instanceof com.adguard.android.management.filtering.a$e$b;
        if (!flag) {
            boolean flag2 = item5 instanceof com.adguard.android.management.filtering.a$e$c;
            if (!flag2) {
                boolean flag3 = item5 instanceof com.adguard.android.management.filtering.a$e$a;
                if (!flag3) {
                    com.adguard.android.management.filtering.a$f$a item9 = new com.adguard.android.management.filtering.a$f$a(item5);
                    Boolean item10 = Boolean.TRUE;
                    return m6.t.a((Object) item9, (Object) item10);
                }
                long value = System.currentTimeMillis();
                long value2 = (value + 3600000L);
                item6.g3(value2);
                com.adguard.android.management.filtering.a$f$a item11 = new com.adguard.android.management.filtering.a$f$a(item5);
                Boolean item12 = Boolean.TRUE;
                return m6.t.a((Object) item11, (Object) item12);
            }
            com.adguard.android.management.filtering.a$e$c item13 = (com.adguard.android.management.filtering.a$e$c) item5;
            long value3 = item13.a();
            long value4 = System.currentTimeMillis();
            long value5 = (value3 + value4);
            item6.g3(value5);
            com.adguard.android.management.filtering.a$f$a item14 = new com.adguard.android.management.filtering.a$f$a(item5);
            Boolean item15 = Boolean.TRUE;
            return m6.t.a((Object) item14, (Object) item15);
        }
        com.adguard.android.management.filtering.a$e$b item16 = (com.adguard.android.management.filtering.a$e$b) item5;
        long value6 = item16.a();
        long value7 = System.currentTimeMillis();
        long value8 = (value6 + value7);
        item6.g3(value8);
        com.adguard.android.management.filtering.a$f$a item17 = new com.adguard.android.management.filtering.a$f$a(item5);
        Boolean item18 = Boolean.TRUE;
        return m6.t.a((Object) item17, (Object) item18);
    }
}
