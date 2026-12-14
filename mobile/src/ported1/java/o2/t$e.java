package o2;

/** FiltersCatalog.kt */
public final class t$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a e;
    public final int i;

    public t$e(com.adguard.android.management.filtering.a item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.management.filtering.a item = this.e;
        int value = this.i;
        p1.d item2 = item.L3(value);
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        p1.b item3 = item2.c();
        if (item3 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item3.a();
        if (flag != true) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
