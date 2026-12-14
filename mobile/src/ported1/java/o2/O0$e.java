package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$e extends kotlin.jvm.internal.r implements t7.a {
    public final o2.O0 e;

    public O0$e(o2.O0 item) {
        super(0);
        this.e = item;
    }

    public final o2.F0 a() {
        o2.O0 item = this.e;
        a1.a item2 = o2.O0.c(item);
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = item2.q2();
        int value = o2.P0.a(autoUpdatePeriod);
        o2.F0$g item3 = new o2.F0$g(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        return item3;
    }

    public Object invoke() {
        o2.F0 item = this.a();
        return item;
    }
}
