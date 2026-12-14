package o2;

/** GeneralSettingsCatalog.kt */
public final class z$n$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.z e;
    public final boolean i;
    public final o2.z0 j;

    public z$n$a(o2.z item, boolean flag, o2.z0 item2) {
        super(0);
        this.e = item;
        this.i = flag;
        this.j = item2;
    }

    public final o2.N0 a() {
        o2.z item = this.e;
        a1.a item2 = o2.z.g(item);
        com.adguard.android.storage.Theme theme = item2.e();
        o2.z item3 = this.e;
        a1.a item4 = o2.z.g(item3);
        boolean flag = item4.J3();
        o2.z item5 = this.e;
        a1.a item6 = o2.z.g(item5);
        boolean flag2 = this.i;
        item6.M4(flag2);
        o2.z item7 = this.e;
        m3.N item8 = o2.z.h(item7);
        m3.L item9 = item8.a();
        o2.z0 item10 = this.j;
        o2.z item11 = this.e;
        boolean flag3 = this.i;
        o2.z$n$a$a item12 = new o2.z$n$a$a(item10, item11, theme, flag, flag3);
        m3.M.a(item9, (t7.a) item12);
        o2.N0$a item13 = o2.N0$a.a;
        return item13;
    }

    public Object invoke() {
        o2.N0 item = this.a();
        return item;
    }
}
