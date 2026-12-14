package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$a$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.AutoUpdatePeriod e;
    public final a1.a i;

    public O0$a$a$a$a(com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod, a1.a item) {
        super(1);
        this.e = autoUpdatePeriod;
        this.i = item;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        m7.a item2 = com.adguard.android.storage.AutoUpdatePeriod.getEntries();
        java.util.List list = f7.q.Z0((Iterable) item2);
        item.f(list);
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = this.e;
        item.e((Object) autoUpdatePeriod);
        o2.O0$a$a$a$a$a item3 = o2.O0$a$a$a$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item3);
        a1.a item4 = this.i;
        o2.O0$a$a$a$a$b item5 = new o2.O0$a$a$a$a$b(item4);
        item.d((kotlin.jvm.functions.Function2) item5);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
