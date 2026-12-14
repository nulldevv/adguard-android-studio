package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$e0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.a0 e;

    public a0$e0(o2.a0 item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        o2.a0 item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.a0.j(item);
        item2.P8(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
