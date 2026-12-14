package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$d0 extends kotlin.jvm.internal.r implements t7.a {
    public final o2.a0 e;

    public a0$d0(o2.a0 item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        o2.a0 item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.a0.j(item);
        boolean flag = item2.k1();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
