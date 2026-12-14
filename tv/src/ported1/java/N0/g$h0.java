package N0;

/** ProtectionManager.kt */
public final class g$h0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;
    public final com.adguard.android.management.protection.PauseDuration i;

    public g$h0(N0.g item, com.adguard.android.management.protection.PauseDuration pauseDuration) {
        super(1);
        this.e = item;
        this.i = pauseDuration;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i item2 = N0.g.C(item);
        N0.i$d item3 = item2.f();
        N0.i$d item4 = N0.i$d.Paused;
        if (item3 == item4) {
            long value = android.os.SystemClock.elapsedRealtime();
            com.adguard.android.management.protection.PauseDuration pauseDuration = this.i;
            long value2 = pauseDuration.getMillis();
            long value3 = (value + value2);
            N0.g item5 = this.e;
            N0.i item6 = new N0.i(item4);
            com.adguard.android.management.protection.PauseDuration pauseDuration2 = this.i;
            N0.i$c$e item7 = new N0.i$c$e(value3, pauseDuration2);
            N0.i item8 = item6.i((N0.i$c) item7);
            N0.g.X(item5, item8);
            N0.g item9 = this.e;
            i0.c item10 = N0.g.u(item9);
            item10.t1();
            N0.g item11 = this.e;
            N0.c item12 = N0.g.x(item11);
            N0.g item13 = this.e;
            N0.g$h0$a item14 = new N0.g$h0$a((Object) item13);
            item12.h(value3, (B6.a) item14);
            return;
        }
        N0.g item15 = this.e;
        N0.g.a0(item15);
        long value4 = android.os.SystemClock.elapsedRealtime();
        com.adguard.android.management.protection.PauseDuration pauseDuration3 = this.i;
        long value5 = pauseDuration3.getMillis();
        long value6 = (value4 + value5);
        N0.g item16 = this.e;
        N0.i item17 = new N0.i(item4);
        com.adguard.android.management.protection.PauseDuration pauseDuration4 = this.i;
        N0.i$c$e item18 = new N0.i$c$e(value6, pauseDuration4);
        N0.i item19 = item17.i((N0.i$c) item18);
        N0.g.X(item16, item19);
        N0.g item20 = this.e;
        i0.c item21 = N0.g.u(item20);
        item21.t1();
        N0.g item22 = this.e;
        N0.c item23 = N0.g.x(item22);
        N0.g item24 = this.e;
        N0.g$h0$a item25 = new N0.g$h0$a((Object) item24);
        item23.h(value6, (B6.a) item25);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
