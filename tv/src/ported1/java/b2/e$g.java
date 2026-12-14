package b2;

/** TvAppsManagementViewModel.kt */
public final class e$g extends kotlin.jvm.internal.r implements B6.a {
    public final b2.e e;
    public final int i;
    public final boolean j;

    public e$g(b2.e item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.e item = this.e;
        com.adguard.android.management.filtering.a item2 = b2.e.b(item);
        int value = this.i;
        boolean flag = this.j;
        p2.r item3 = item2.L0(value, flag);
        item3.c();
        b2.e item4 = this.e;
        b2.e.d(item4);
    }
}
