package o2;

/** CatalogSupply.kt */
public final class m$i extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public m$i(Object object) {
        super(1, object, o2.m.class, "onSettingRowInvalidated", "onSettingRowInvalidated(Lcom/adguard/android/ui/preferences/catalog/SettingRowInvalidated;)V", 0);
    }

    public final void b(o2.E0 p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        o2.m item = (o2.m) object;
        o2.m.g(item, p0);
    }

    public Object invoke(Object object) {
        o2.E0 item = (o2.E0) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
