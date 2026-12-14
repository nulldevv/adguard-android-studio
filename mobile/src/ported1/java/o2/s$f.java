package o2;

/** FilteringSettingsCatalog.kt */
public final class s$f extends kotlin.jvm.internal.r implements t7.a {
    public final o2.s e;

    public s$f(o2.s item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        o2.s item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.s.e(item);
        boolean flag = item2.j();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
