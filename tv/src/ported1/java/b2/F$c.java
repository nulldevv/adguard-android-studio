package b2;

/** TvTrackingProtectionViewModel.kt */
public final class F$c extends kotlin.jvm.internal.r implements B6.a {
    public final b2.F e;
    public final boolean i;

    public F$c(b2.F item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.F item = this.e;
        com.adguard.android.management.filtering.a item2 = b2.F.a(item);
        boolean flag = this.i;
        item2.Q1(flag);
        b2.F item3 = this.e;
        com.adguard.android.management.filtering.a item4 = b2.F.a(item3);
        h1.d item5 = item4.u0(3);
        if (item5 == null) {
            return;
        }
        b2.F item6 = this.e;
        boolean flag2 = this.i;
        com.adguard.android.management.filtering.a item7 = b2.F.a(item6);
        item7.j1(item5, flag2);
    }
}
