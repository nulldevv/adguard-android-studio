package o2;

/** FilteringSettingsCatalog.kt */
public final class s$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.s e;

    public s$a(o2.s item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        o2.s item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.s.e(item);
        item2.j2(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
