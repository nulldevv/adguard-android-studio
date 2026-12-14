package I2;

/** TrackingProtectionProtectAgainstDpiViewModel.kt */
public final class a0 extends androidx.lifecycle.ViewModel {
    public static final I2.a0$a g;
    public final K0.a a;
    public final com.adguard.android.management.filtering.a b;
    public final g5.l c;
    public final C5.b d;
    public final m3.L e;
    public Integer f;

    static {
        I2.a0$a item = new I2.a0$a((kotlin.jvm.internal.h) null);
        g = item;
    }

    public a0(K0.a plusManager, com.adguard.android.management.filtering.a filteringManager, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = plusManager;
        this.b = filteringManager;
        g5.l item = new g5.l();
        this.c = item;
        C5.b item2 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.d = item2;
        m3.L item3 = threading.b("protect-against-dpi-view-model");
        this.e = item3;
    }

    public static final com.adguard.android.management.filtering.a a(I2.a0 item) {
        return item.b;
    }

    public static final Integer b(I2.a0 item) {
        return item.f;
    }

    public static final void c(I2.a0 item) {
        item.h();
    }

    public static final void d(I2.a0 item, Integer integer) {
        item.f = integer;
    }

    private final void h() {
        K0.a item = this.a;
        K0.a$a$a item2 = K0.a$a$a.a;
        N0.k item3 = K0.a$b.a(item, (K0.a$a) item2, (K0.a$e) null, 2, (Object) null);
        boolean flag = M0.a.a(item3);
        com.adguard.android.management.filtering.a item4 = this.b;
        boolean flag2 = item4.I2();
        com.adguard.android.management.filtering.a item5 = this.b;
        boolean flag3 = item5.g1();
        com.adguard.android.management.filtering.a item6 = this.b;
        boolean flag4 = item6.b0();
        com.adguard.android.management.filtering.a item7 = this.b;
        int value = item7.p1();
        com.adguard.android.management.filtering.a item8 = this.b;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = item8.m1();
        com.adguard.android.management.filtering.a item9 = this.b;
        boolean flag5 = item9.S0();
        com.adguard.android.management.filtering.a item10 = this.b;
        int value2 = item10.Q0();
        com.adguard.android.management.filtering.a item11 = this.b;
        int value3 = item11.n1();
        com.adguard.android.management.filtering.a item12 = this.b;
        boolean flag6 = item12.x0();
        com.adguard.android.management.filtering.a item13 = this.b;
        boolean flag7 = item13.H2();
        if (!flag2) {
            X4.a item14 = X4.b.j(false);
            Integer integer = Integer.valueOf(1);
            Integer integer2 = Integer.valueOf(1500);
            android.util.Range range = new android.util.Range((Comparable) integer, (Comparable) integer2);
            I2.a0$b item15 = new I2.a0$b(flag, flag2, flag3, flag4, value, clientHelloSplitStrategy, flag5, value2, value3, flag6, flag7, item14, range);
            C5.b item16 = this.d;
            item16.e((Object) item15);
            g5.l item17 = this.c;
            C5.b item18 = this.d;
            ((androidx.lifecycle.MutableLiveData) item17).postValue((Object) item18);
            return;
        }
        if (!flag3) {
            X4.a item19 = X4.b.j(false);
            Integer integer3 = Integer.valueOf(1);
            Integer integer4 = Integer.valueOf(1500);
            android.util.Range range2 = new android.util.Range((Comparable) integer3, (Comparable) integer4);
            I2.a0$b item20 = new I2.a0$b(flag, flag2, flag3, flag4, value, clientHelloSplitStrategy, flag5, value2, value3, flag6, flag7, item19, range2);
            C5.b item21 = this.d;
            item21.e((Object) item20);
            g5.l item22 = this.c;
            C5.b item23 = this.d;
            ((androidx.lifecycle.MutableLiveData) item22).postValue((Object) item23);
            return;
        }
        X4.a item24 = X4.b.j(true);
        Integer integer5 = Integer.valueOf(1);
        Integer integer6 = Integer.valueOf(1500);
        android.util.Range range3 = new android.util.Range((Comparable) integer5, (Comparable) integer6);
        I2.a0$b item25 = new I2.a0$b(flag, flag2, flag3, flag4, value, clientHelloSplitStrategy, flag5, value2, value3, flag6, flag7, item24, range3);
        C5.b item26 = this.d;
        item26.e((Object) item25);
        g5.l item27 = this.c;
        C5.b item28 = this.d;
        ((androidx.lifecycle.MutableLiveData) item27).postValue((Object) item28);
    }

    public final void e() {
        m3.L item = this.e;
        I2.a0$c item2 = new I2.a0$c(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final g5.l f() {
        return this.c;
    }

    public final void g() {
        m3.L item = this.e;
        I2.a0$d item2 = new I2.a0$d(this);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void i(boolean flag) {
        m3.L item = this.e;
        I2.a0$e item2 = new I2.a0$e(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void j(boolean flag) {
        m3.L item = this.e;
        I2.a0$f item2 = new I2.a0$f(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void k(boolean flag) {
        m3.L item = this.e;
        I2.a0$g item2 = new I2.a0$g(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void l(boolean flag) {
        m3.L item = this.e;
        I2.a0$h item2 = new I2.a0$h(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void m(boolean flag) {
        m3.L item = this.e;
        I2.a0$i item2 = new I2.a0$i(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void n(Integer integer) {
        m3.L item = this.e;
        I2.a0$j item2 = new I2.a0$j(this, integer);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void o(boolean flag) {
        m3.L item = this.e;
        I2.a0$k item2 = new I2.a0$k(this, flag);
        ((m3.P) item).d((t7.a) item2);
    }

    public final void p(Integer integer) {
        m3.L item = this.e;
        I2.a0$l item2 = new I2.a0$l(this, integer);
        ((m3.P) item).d((t7.a) item2);
    }
}
