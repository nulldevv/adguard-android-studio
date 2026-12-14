package T0;

/** ProtectionManager.kt */
public final class g$h0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;
    public final com.adguard.android.management.protection.PauseDuration i;

    public g$h0(T0.g item, com.adguard.android.management.protection.PauseDuration pauseDuration) {
        super(1);
        this.e = item;
        this.i = pauseDuration;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.i item2 = T0.g.C(item);
        T0.i$d item3 = item2.f();
        T0.i$d item4 = T0.i$d.Paused;
        if (item3 == item4) {
            long value = android.os.SystemClock.elapsedRealtime();
            com.adguard.android.management.protection.PauseDuration pauseDuration = this.i;
            long value2 = pauseDuration.getMillis();
            long value3 = (value + value2);
            T0.g item5 = this.e;
            T0.i item6 = new T0.i(item4);
            com.adguard.android.management.protection.PauseDuration pauseDuration2 = this.i;
            T0.i$c$e item7 = new T0.i$c$e(value3, pauseDuration2);
            T0.i item8 = item6.i((T0.i$c) item7);
            T0.g.X(item5, item8);
            T0.g item9 = this.e;
            n0.b item10 = T0.g.u(item9);
            item10.u8();
            T0.g item11 = this.e;
            T0.c item12 = T0.g.x(item11);
            T0.g item13 = this.e;
            T0.g$h0$a item14 = new T0.g$h0$a((Object) item13);
            item12.h(value3, (t7.a) item14);
            return;
        }
        T0.g item15 = this.e;
        T0.g.a0(item15);
        long value4 = android.os.SystemClock.elapsedRealtime();
        com.adguard.android.management.protection.PauseDuration pauseDuration3 = this.i;
        long value5 = pauseDuration3.getMillis();
        long value6 = (value4 + value5);
        T0.g item16 = this.e;
        T0.i item17 = new T0.i(item4);
        com.adguard.android.management.protection.PauseDuration pauseDuration4 = this.i;
        T0.i$c$e item18 = new T0.i$c$e(value6, pauseDuration4);
        T0.i item19 = item17.i((T0.i$c) item18);
        T0.g.X(item16, item19);
        T0.g item20 = this.e;
        n0.b item21 = T0.g.u(item20);
        item21.u8();
        T0.g item22 = this.e;
        T0.c item23 = T0.g.x(item22);
        T0.g item24 = this.e;
        T0.g$h0$a item25 = new T0.g$h0$a((Object) item24);
        item23.h(value6, (t7.a) item25);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
