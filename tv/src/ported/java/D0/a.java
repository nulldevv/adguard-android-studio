package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a implements O2.b {
    public static final D0.a$c f;
    public static final F2.n g;
    public final U0.a a;
    public final com.adguard.android.management.filtering.a b;
    public final h.e c;
    public final e1.d d;
    public final D0.a$a e;

    static {
        D0.a$c item = new D0.a$c((kotlin.jvm.internal.h) null);
        f = item;
        F2.q item2 = F2.q.a;
        Class type = D0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        g = item3;
    }

    public a(U0.a settingsManager, com.adguard.android.management.filtering.a filteringManager, h.e crLiteManager, e1.d updateManager, B0.c notificationManager, Q1.h notificationIntentFactory) {
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) crLiteManager, "crLiteManager");
        kotlin.jvm.internal.p.f((Object) updateManager, "updateManager");
        kotlin.jvm.internal.p.f((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.f((Object) notificationIntentFactory, "notificationIntentFactory");
        this.a = settingsManager;
        this.b = filteringManager;
        this.c = crLiteManager;
        this.d = updateManager;
        D0.a$a item = new D0.a$a(settingsManager, notificationManager, notificationIntentFactory);
        this.e = item;
    }

    public com.adguard.mobile.multikit.common.management.periodic_job.b a(O2.a item) {
        D0.b item2 = (D0.b) item;
        return this.d(item2);
    }

    public final long b() {
        h.e item = this.c;
        long value = item.a2();
        long value2 = System.currentTimeMillis();
        long value3 = (value - value2);
        F2.n item2 = D0.a.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Recommended periodic interval for CRLite DB update is ");
        stringBuilder.append(value3);
        String text = stringBuilder.toString();
        item2.debug(text);
        return value3;
    }

    public final long c() {
        com.adguard.android.management.filtering.a item = this.b;
        long value = item.g0();
        long value2 = System.currentTimeMillis();
        long value3 = (value - value2);
        long value4 = Math.max(900000L, value3);
        int value5 = Long.compare(value4, 1800000L);
        if (value5 >= 0) {
            F2.n item2 = D0.a.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Recommended periodic interval for Safebrowsing update is ");
            stringBuilder.append(value4);
            String text = stringBuilder.toString();
            item2.debug(text);
            return value4;
        }
        F2.n item3 = D0.a.g;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Recommended periodic interval for Safebrowsing update is ");
        stringBuilder2.append(1860000L);
        String text2 = stringBuilder2.toString();
        item3.debug(text2);
        return 1860000L;
    }

    public com.adguard.mobile.multikit.common.management.periodic_job.b d(D0.b id) {
        kotlin.jvm.internal.p.f((Object) id, "id");
        int[] array = D0.a$i.a;
        int value = ((Enum) id).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                e1.d item = this.d;
                D0.a$a item2 = this.e;
                long value3 = this.e();
                D0.a$b item3 = new D0.a$b(item, item2, value3);
                return item3;
            }
            case 2:
            {
                e1.d item4 = this.d;
                long value4 = this.e();
                D0.a$g item5 = new D0.a$g(item4, value4);
                return item5;
            }
            case 3:
            {
                e1.d item6 = this.d;
                long value5 = this.e();
                D0.a$e item7 = new D0.a$e(item6, value5);
                return item7;
            }
            case 4:
            {
                e1.d item8 = this.d;
                long value6 = this.e();
                D0.a$f item9 = new D0.a$f(item8, value6);
                return item9;
            }
            case 5:
            {
                e1.d item10 = this.d;
                long value7 = this.c();
                D0.a$h item11 = new D0.a$h(item10, value7);
                return item11;
            }
            case 6:
            {
                e1.d item12 = this.d;
                long value8 = this.b();
                D0.a$d item13 = new D0.a$d(item12, value8);
                return item13;
            }
            case 7:
            {
                return null;
            }
        }
        m6.l item14 = new m6.l();
        throw item14;
    }

    public final long e() {
        U0.a item = this.a;
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = item.W();
        int value = autoUpdatePeriod.getHours();
        int value2 = (value * 3600);
        long value3 = (long) value2;
        return (value3 * 1000L);
    }
}
