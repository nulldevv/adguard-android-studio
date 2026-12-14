package o2;

/** SettingConfirmations.kt */
public final class x0$b extends kotlin.jvm.internal.r implements t7.a {
    public final o2.x0 e;
    public final int i;
    public final o2.z0 j;

    public x0$b(o2.x0 item, int value, o2.z0 item2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        o2.x0 item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.x0.c(item);
        int value = this.i;
        p1.d item3 = item2.L3(value);
        o2.x0 item4 = this.e;
        D1.h item5 = o2.x0.e(item4);
        String text = item5.i();
        o2.x0 item6 = this.e;
        m3.N item7 = o2.x0.i(item6);
        m3.L item8 = item7.a();
        o2.z0 item9 = this.j;
        o2.x0 item10 = this.e;
        int value2 = this.i;
        o2.x0$b$a item11 = new o2.x0$b$a(item3, item9, item10, text, value2);
        m3.M.a(item8, (t7.a) item11);
    }
}
