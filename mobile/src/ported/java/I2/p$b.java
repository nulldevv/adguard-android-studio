package I2;

/** CatalogViewModel.kt */
public final class p$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public p$b(Object object) {
        super(1, object, I2.p.class, "onSupplyUpdated", "onSupplyUpdated(Lcom/adguard/android/ui/preferences/catalog/CatalogSupplyUpdated;)V", 0);
    }

    public final void b(o2.n p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.p item = (I2.p) object;
        item.e(p0);
    }

    public Object invoke(Object object) {
        o2.n item = (o2.n) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
