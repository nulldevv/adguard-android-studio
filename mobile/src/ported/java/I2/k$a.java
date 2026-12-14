package I2;

/** AppsManagementViewModel.kt */
public final class k$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public k$a(Object object) {
        super(1, object, I2.k.class, "onAppsListChangeHandledEvent", "onAppsListChangeHandledEvent(Lcom/adguard/android/management/filtering/FilteringManager$AppsListChangeHandledEvent;)V", 0);
    }

    public final void b(com.adguard.android.management.filtering.a$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.k item = (I2.k) object;
        I2.k.m(item, p0);
    }

    public Object invoke(Object object) {
        com.adguard.android.management.filtering.a$a item = (com.adguard.android.management.filtering.a$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
